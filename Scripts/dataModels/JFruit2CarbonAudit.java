import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.commons.configuration2.PropertiesConfiguration;
import org.inra.psh.jfruit2.config.ParametersFactory;
import org.inra.psh.jfruit2.data.Input;
import org.inra.psh.jfruit2.main.JLaunch;
import org.inra.psh.jfruit2.model.Growth;
import org.inra.psh.jfruit2.model.Model;

/** Native JFruit2 stage-integrated carbon evidence and isolated candidate state.
 *
 * The bundled 1.3.6 R1 Growth model integrates a single fixed RK step whose
 * duration is Input.delta/60 hours. Its Sugar2 pools use 0.421 g C/g sugar.
 * Instrumentation observes native derivative evaluations, without replacing
 * their equations, changing forcing, or deriving a flux from a stock residual.
 */
public final class JFruit2CarbonAudit {
    private JFruit2CarbonAudit() { }
    public static final double NATIVE_SUGAR_CARBON_FRACTION = 0.421;

    /** An expected native physiological-domain rejection, never a stock repair. */
    public static final class NativeFruitDomainException extends ArithmeticException {
        private static final long serialVersionUID=1L;
        public final double candidateSugar;
        public NativeFruitDomainException(double candidateSugar,ArithmeticException cause) {
            super("Native JFruit2 domain rejected sugar="+candidateSugar);
            this.candidateSugar=candidateSugar;
            initCause(cause);
        }
    }

    public static final class Audit implements Serializable {
        private static final long serialVersionUID = 1L;
        public final boolean supported, completed;
        public final double importMgC, activeImportMgC, directMassFlowMgC, passiveImportMgC;
        public final double maintenanceMgC, growthRespirationMgC;
        public final double physicalStockMgC, stockBeforeMgC, durationHours;
        public final double closureResidualMgC, closureToleranceMgC;
        public final int derivativeEvaluations;
        /** Range of native phloem water flow `up` (g h-1) over the weighted
         * integration stages. An endpoint sign alone cannot establish direction. */
        public final double minStagePhloemWaterFlow, maxStagePhloemWaterFlow;
        /** True only when the hour started with inward phloem water flow and
         * every weighted stage kept it, with a nonnegative direct sugar mass flow. */
        public final boolean inwardPhloemFlowAllStages;
        private Audit(boolean supported, boolean completed, double imported,
                double active, double massFlow, double passive,
                double maintenance, double growth, double before, double after,
                double duration, int evaluations) {
            this(supported,completed,imported,active,massFlow,passive,maintenance,growth,before,after,
                duration,evaluations,Double.NaN,Double.NaN,false);
        }
        private Audit(boolean supported, boolean completed, double imported,
                double active, double massFlow, double passive,
                double maintenance, double growth, double before, double after,
                double duration, int evaluations,
                double minimumWaterFlow, double maximumWaterFlow, boolean inwardAllStages) {
            minStagePhloemWaterFlow=minimumWaterFlow; maxStagePhloemWaterFlow=maximumWaterFlow;
            inwardPhloemFlowAllStages=completed && inwardAllStages;
            this.supported=supported; this.completed=completed;
            importMgC=imported; activeImportMgC=active; directMassFlowMgC=massFlow; passiveImportMgC=passive;
            maintenanceMgC=maintenance; growthRespirationMgC=growth;
            stockBeforeMgC=before; physicalStockMgC=after; durationHours=duration;
            derivativeEvaluations=evaluations;
            closureResidualMgC=after-before-imported+maintenance+growth;
            double scale=Math.max(Math.max(Math.abs(before),Math.abs(after)),
                Math.abs(imported)+Math.abs(maintenance)+Math.abs(growth));
            closureToleranceMgC=Math.max(1e-9,256.0*Math.ulp(scale));
        }
    }

    /** Process-wide evidence counters for the common-pool fruit exchange.
     * Actual native integrations are counted separately from candidate
     * restores, identical-sugar reuse and algebraic callbacks. Not thread-safe,
     * like the allocation callbacks themselves. */
    public static final class Counters {
        private Counters() { }
        public static long nativeSteps, restores, identicalSugarReuses,
            predictorEvaluations, fixedFluxEvaluations;
        public static void reset() {
            nativeSteps=restores=identicalSugarReuses=predictorEvaluations=fixedFluxEvaluations=0L;
        }
    }

    /** Native sugar concentration scale of Growth.cP/cV (g sugar cm-3 sap)
     * for a phloem molarity in mol L-1; the same units as Growth.km. */
    public static double nativeSugarScale(double molPerL,ParametersFactory parameters) {
        double lambda=parameters.getSugar2Param().getLambdaS();
        return molPerL/1000.0*(lambda*org.inra.psh.jfruit2.main.Constants.Growth.M_suc
            +(1.0-lambda)*org.inra.psh.jfruit2.main.Constants.Growth.M_sor);
    }

    /** Stage-weighted hourly estimate of a linearly interpolated native input.
     * Euler (method 1) samples the start frame only; midpoint (2) and RK4 (4)
     * weights both integrate a linear input to the mean of its endpoints. */
    public static double hourlyForcing(double start,double end,int odeMethod) {
        return odeMethod==1 ? start : 0.5*(start+end);
    }

    /** Active uptake A_prev*f(x_trial)/f(x_ref), f(x)=x/(Km+x); mg C h-1.
     * x and Km share native units (g sugar cm-3). Signed persistence is used
     * when the inlet is a poor proxy or the reference denominator is unusable. */
    public static double predictedActive(double previous,double xReference,double xTrial,
            double km,boolean inletIsVascularConcentration) {
        if(!inletIsVascularConcentration || !(km>0.0) || !(previous>0.0)
                || !(xReference>1e-12) || !(xTrial>0.0)
                || Double.isInfinite(xReference) || Double.isInfinite(xTrial)) return previous;
        double reference=xReference/(km+xReference), trial=xTrial/(km+xTrial);
        if(!(reference>1e-12) || Double.isNaN(trial)) return previous;
        double result=previous*trial/reference;
        return Double.isNaN(result) || Double.isInfinite(result) ? previous : result;
    }

    /** Direct mass flow M_prev*x_trial/x_ref only for a wholly inward reference
     * hour; outward, mixed, near-zero or uncertain flow keeps the signed value. */
    public static double predictedMassFlow(double previous,double xReference,double xTrial,
            boolean inwardAllStages,boolean inletIsVascularConcentration) {
        if(!inwardAllStages || !inletIsVascularConcentration || !(previous>0.0)
                || !(xReference>1e-12) || !(xTrial>0.0)
                || Double.isInfinite(xReference) || Double.isInfinite(xTrial)) return previous;
        double result=previous*xTrial/xReference;
        return Double.isNaN(result) || Double.isInfinite(result) ? previous : result;
    }

    /** Relative discrepancy |u-v|/max(u,v) of two positive finite effective
     * native inputs (mol L-1). Anything else is an unbounded disagreement. */
    public static double forcingMismatch(double u,double v) {
        if(!(u>0.0) || !(v>0.0) || Double.isInfinite(u) || Double.isInfinite(v))
            return Double.POSITIVE_INFINITY;
        return Math.abs(u-v)/Math.max(u,v);
    }

    public static boolean supports(ParametersFactory parameters) {
        if(parameters==null || parameters.getJfruit2Param()==null || parameters.getGrowthParam()==null) return false;
        int method=parameters.getGrowthParam().getOdeMethod();
        return parameters.getJfruit2Param().getActive()==5
            && !parameters.getGrowthParam().getStone()
            && (method==1 || method==2 || method==4);
    }

    /** Install only at fresh model construction, before any native step. */
    public static Growth instrumentedGrowth(Input input,ParametersFactory parameters) {
        if(!supports(parameters)) throw new IllegalArgumentException("Unsupported JFruit2 carbon audit configuration");
        return new AuditedGrowth(input,parameters);
    }

    public static void installFreshModel(JLaunch launcher,Input input,ParametersFactory parameters) {
        if(input==null || input.isValid())
            throw new IllegalArgumentException("Carbon instrumentation must precede native input priming");
        if(launcher.getFms().size()!=1 || !(launcher.getFms().get(0) instanceof Growth))
            throw new IllegalArgumentException("Expected one fresh native Growth model");
        Growth replacement=instrumentedGrowth(input,parameters);
        replacement.init(); launcher.getFms().set(0,replacement);
    }

    public static final class Trial {
        public final JLaunch launcher;
        public final Input input;
        private Trial(JLaunch launcher,Input input) { this.launcher=launcher; this.input=input; }
    }

    private static final class Frozen implements Serializable {
        private static final long serialVersionUID=1L;
        final JLaunch launch;
        final Input input;
        final String properties;
        Frozen(JLaunch launch,Input input,String properties) { this.launch=launch; this.input=input; this.properties=properties; }
    }

    /** Strip a wrapper launcher's possible synthetic outer-organ reference. */
    private static final class DetachedLaunch extends JLaunch {
        private static final long serialVersionUID=1L;
        DetachedLaunch(JLaunch source,Input detachedInput) {
            super(source.getParamFct());
            input=detachedInput;
            fms=new ArrayList<Model>(source.getFms());
            values=(double[])source.getValues().clone();
            result=source.getResult();
        }
    }

    /** Freeze a detached launcher; no GroIMP graph or organ is serialized. */
    public static byte[] freeze(JLaunch launcher) {
        return freeze(launcher,null);
    }

    public static byte[] freeze(JLaunch launcher,Input input) {
        if(launcher==null) throw new IllegalArgumentException("Missing JFruit2 launcher");
        try {
            if(launcher.getFms().size()!=1 || !(launcher.getFms().get(0) instanceof AuditedGrowth))
                throw new IllegalStateException("Only an instrumented standalone Growth graph may be frozen");
            Input modelInput=((AuditedGrowth)launcher.getFms().get(0)).auditInput;
            if(input==null) input=modelInput;
            if(input!=modelInput) throw new IllegalStateException("Launcher and audit Input identities differ");
            JLaunch detached=new DetachedLaunch(launcher,input);
            PropertiesConfiguration configuration=new PropertiesConfiguration();
            if(launcher.getParamFct().getConfiguration()==null)
                throw new IllegalStateException("Missing JFruit2 parameter configuration");
            for(Iterator keys=launcher.getParamFct().getConfiguration().getKeys();keys.hasNext();) {
                String key=(String)keys.next();
                configuration.setProperty(key,launcher.getParamFct().getConfiguration().getProperty(key));
            }
            StringWriter writer=new StringWriter(); configuration.write(writer);
            ByteArrayOutputStream bytes=new ByteArrayOutputStream();
            ObjectOutputStream output=new ObjectOutputStream(bytes);
            output.writeObject(new Frozen(detached,input,writer.toString())); output.close();
            return bytes.toByteArray();
        } catch(Exception error) { throw new IllegalStateException("Cannot freeze native JFruit2 state",error); }
    }

    /** Each restore is an independent candidate with the same hour-start state. */
    public static JLaunch restore(byte[] bytes) {
        return restoreTrial(bytes).launcher;
    }

    public static Trial restoreTrial(byte[] bytes) {
        if(bytes==null) throw new IllegalArgumentException("Missing frozen JFruit2 state");
        try {
            ObjectInputStream input=new ObjectInputStream(new ByteArrayInputStream(bytes)) {
                protected Class resolveClass(ObjectStreamClass descriptor) throws IOException,ClassNotFoundException {
                    try { return Class.forName(descriptor.getName(),false,JFruit2CarbonAudit.class.getClassLoader()); }
                    catch(ClassNotFoundException ignored) { return super.resolveClass(descriptor); }
                }
            };
            Frozen frozen=(Frozen)input.readObject(); input.close();
            Counters.restores++;
            PropertiesConfiguration configuration=new PropertiesConfiguration();
            configuration.read(new StringReader(frozen.properties));
            frozen.launch.getParamFct().setConfiguration(configuration);
            return new Trial(frozen.launch,frozen.input);
        } catch(Exception error) { throw new IllegalStateException("Cannot restore native JFruit2 candidate",error); }
    }

    public static Audit read(JLaunch launcher) {
        if(launcher!=null) for(Model model : launcher.getFms()) {
            if(model instanceof AuditedGrowth) return ((AuditedGrowth)model).audit();
        }
        return new Audit(false,false,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0);
    }

    /** Native output order is fixed by Growth.getOutput in the bundled jar. */
    private static double stock(double[] output) {
        if(output.length!=33) throw new IllegalStateException("Unexpected Growth+Sugar2 native output shape");
        double value=0.0;
        for(int index=27;index<33;index++) {
            if(!Double.isFinite(output[index]) || output[index]<0.0)
                throw new IllegalStateException("Invalid native Sugar2 carbon pool");
            value+=output[index]*1000.0;
        }
        return value;
    }

    public static final class AuditedGrowth extends Growth {
        private static final long serialVersionUID=1L;
        private final Input auditInput;
        private final int method;
        private transient boolean collecting;
        private transient int calls;
        private transient double startTime,duration,imported,activeImported,massFlowImported,passiveImported,maintenance,growth;
        private transient double minimumWaterFlow,maximumWaterFlow;
        private transient boolean inwardAllStages;
        private Audit last;
        private AuditedGrowth(Input input,ParametersFactory parameters) {
            super(input,parameters); auditInput=input; method=parameters.getGrowthParam().getOdeMethod();
        }
        public void init() { super.init(); last=null; }
        public Audit audit() {
            double current=stock(getOutput());
            if(last!=null) return last;
            return new Audit(true,false,0.0,0.0,0.0,0.0,0.0,0.0,current,current,0.0,0);
        }
        public void compute() {
            double before=stock(getOutput());
            duration=auditInput.getDelta()/60.0;
            if(!Double.isFinite(duration) || duration<=0.0) throw new IllegalStateException("Invalid JFruit2 audit duration");
            startTime=(auditInput.getAgeM()-auditInput.getDelta())/60.0;
            imported=activeImported=massFlowImported=passiveImported=maintenance=growth=0.0; calls=0; collecting=true; last=null;
            minimumWaterFlow=Double.POSITIVE_INFINITY; maximumWaterFlow=Double.NEGATIVE_INFINITY;
            // Growth selects the source-side sugar from the flow sign left by its
            // previous evaluation, so the first stage also needs an inward start.
            inwardAllStages=getOutput()[16]>0.0;
            try {
                super.compute();
                int expected=method==1 ? 1 : method+1;
                if(calls!=expected) throw new IllegalStateException("Unexpected native RK derivative count: "+calls+" expected "+expected);
                double after=stock(getOutput());
                Audit completed=new Audit(true,true,imported,activeImported,massFlowImported,passiveImported,maintenance,growth,before,after,duration,calls,
                    minimumWaterFlow,maximumWaterFlow,inwardAllStages);
                if(!Double.isFinite(completed.closureResidualMgC) || Math.abs(completed.closureResidualMgC)>completed.closureToleranceMgC)
                    throw new IllegalStateException("Native JFruit2 stage-integrated carbon does not close: "+completed.closureResidualMgC);
                last=completed;
            } finally { collecting=false; }
        }
        public void computeDerivatives(double time,double[] values,double[] derivatives) {
            super.computeDerivatives(time,values,derivatives);
            if(!collecting) return;
            int stage=calls++;
            double offset,weight;
            if(method==1) { offset=0.0; weight=stage==0 ? 1.0 : 0.0; }
            else if(method==2) {
                offset=stage==0 ? 0.0 : (stage==1 ? 0.5 : 1.0);
                weight=stage==1 ? 1.0 : 0.0;
            } else {
                offset=stage==0 ? 0.0 : (stage==1 || stage==2 ? 0.5 : 1.0);
                weight=stage==0 || stage==3 ? 1.0/6.0 : (stage==1 || stage==2 ? 1.0/3.0 : 0.0);
            }
            double expected=startTime+offset*duration;
            if(Math.abs(time-expected)>64.0*Math.ulp(Math.max(1.0,Math.abs(expected))))
                throw new IllegalStateException("Unexpected native RK stage time");
            if(weight==0.0) return; // Endpoint refresh is not an integration stage.
            double[] output=getOutput();
            double factor=weight*duration*1000.0*NATIVE_SUGAR_CARBON_FRACTION;
            double supply=output[10]+output[17]+output[18];
            if(!Double.isFinite(output[10]) || !Double.isFinite(output[17]) || !Double.isFinite(output[18]) || !Double.isFinite(supply) || !Double.isFinite(output[19]) || !Double.isFinite(output[20]))
                throw new IllegalStateException("Nonfinite native carbon flux");
            // output[16] is native phloem water flow `up`; direction evidence
            // must hold at every weighted stage, not only at an endpoint.
            double waterFlow=output[16];
            if(Double.isNaN(waterFlow)) inwardAllStages=false;
            else {
                minimumWaterFlow=Math.min(minimumWaterFlow,waterFlow);
                maximumWaterFlow=Math.max(maximumWaterFlow,waterFlow);
            }
            if(!(waterFlow>0.0) || !(output[17]>=0.0)) inwardAllStages=false;
            imported+=factor*supply;
            activeImported+=factor*output[10]; massFlowImported+=factor*output[17]; passiveImported+=factor*output[18];
            maintenance+=factor*output[19]; growth+=factor*output[20];
        }
    }
}
