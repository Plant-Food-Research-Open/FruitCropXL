import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonRootName;
import io.github.fruitcropxl.output.annotation.Tags;
import io.github.fruitcropxl.output.annotation.Unit;
import java.io.Serializable;
@JsonRootName("leaf-expansion-diagnostic")
@JsonInclude(JsonInclude.Include.NON_NULL)
/**
 * One sampled leaf-expansion diagnostic row. Deduplication contract: under TempLimited
 * growth the apple update applies GrowingOrgan.update() twice per step, so a
 * (step, leafId) pair may be written twice; the last row is the end-of-step state.
 */
public class LeafExpansionDiagnosticOutputData implements Serializable {
	private static final long serialVersionUID = 1L;

	@JsonProperty(value = "timestamp", index = 0)
	@JsonPropertyDescription("Simulation time stamp in ISO 8601 format.")
	@Tags("Timing")
	public String timestamp;

	@JsonProperty(value = "step", index = 1)
	@JsonPropertyDescription("Simulation step at which the leaf diagnostic was sampled. Under TempLimited (P) growth each leaf is updated twice per step, so a (step, leafId) pair can appear twice; keep the last row, which is the end-of-step state.")
	@Tags("Timing")
	public int step;

	@JsonProperty(value = "year", index = 2)
	@JsonPropertyDescription("Simulation year.")
	@Tags("Timing")
	public int year;

	@JsonProperty(value = "dayOfYear", index = 3)
	@JsonPropertyDescription("Simulation day of year.")
	@Tags("Timing")
	public int dayOfYear;

	@JsonProperty(value = "hourOfDay", index = 4)
	@JsonPropertyDescription("Simulation hour of day.")
	@Tags("Timing")
	public int hourOfDay;

	@JsonProperty(value = "scenario", index = 5)
	@JsonPropertyDescription("Internal scenario number for the simulation.")
	@Tags("Identifiers")
	public int scenario;

	@JsonProperty(value = "simuuid", index = 6)
	@JsonPropertyDescription("Unique simulation UUID assigned to the run.")
	@Tags("Identifiers")
	public String simuuid;

	@JsonProperty(value = "plantNumber", index = 7)
	@JsonPropertyDescription("Plant identifier associated with the leaf.")
	@Tags("Identifiers")
	public int plantNumber;

	@JsonProperty(value = "fieldInstanceId", index = 8)
	@JsonPropertyDescription("Field-instance identifier associated with the leaf.")
	@Tags("Identifiers")
	public int fieldInstanceId;

	@JsonProperty(value = "cordonNumber", index = 9)
	@JsonPropertyDescription("Cordon identifier recorded on the leaf.")
	@Tags("Architecture")
	public long cordonNumber;

	@JsonProperty(value = "nodeNumber", index = 10)
	@JsonPropertyDescription("Node number recorded on the leaf.")
	@Tags("Architecture")
	public long nodeNumber;

	@JsonProperty(value = "rank", index = 11)
	@JsonPropertyDescription("Leaf rank on its axis.")
	@Tags("Architecture")
	public long rank;

	@JsonProperty(value = "leafId", index = 12)
	@JsonPropertyDescription("Graph identifier of the leaf.")
	@Tags("Identifiers")
	public long leafId;

	@JsonProperty(value = "appleLeafDevelopmentClass", index = 13)
	@JsonPropertyDescription("Apple leaf-development class assigned by the active development module.")
	@Tags("Development state")
	public String appleLeafDevelopmentClass;

	@JsonProperty(value = "fastEarlyExpansionLeaf", index = 14)
	@JsonPropertyDescription("Whether the leaf uses the fast early-expansion timing pathway.")
	@Tags("Development state")
	public boolean fastEarlyExpansionLeaf;

	@JsonProperty(value = "rosetteExpansionScaleUsed", index = 15)
	@JsonPropertyDescription("Rosette timing scale applied to leaf expansion.")
	@Unit("-")
	@Tags("Development state")
	public double rosetteExpansionScaleUsed;

	@JsonProperty(value = "debugValid", index = 16)
	@JsonPropertyDescription("Whether the decomposition values were refreshed during this simulation step.")
	@Tags("Development state")
	public boolean debugValid;

	@JsonProperty(value = "dbg_validStep", index = 17)
	@JsonPropertyDescription("Simulation step when the expansion decomposition was last refreshed.")
	@Tags("Timing")
	public int dbg_validStep;

	@JsonProperty(value = "age", index = 18)
	@JsonPropertyDescription("Current leaf age in the active model thermal-time scale.")
	@Tags("Development state")
	public double age;

	@JsonProperty(value = "isGrowing", index = 19)
	@JsonPropertyDescription("Whether leaf age is below its expansion end time.")
	@Tags("Development state")
	public boolean isGrowing;

	@JsonProperty(value = "dbg_growthActive", index = 20)
	@JsonPropertyDescription("Stored expansion-window activity flag for the sampled step.")
	@Tags("Development state")
	public int dbg_growthActive;

	@JsonProperty(value = "length", index = 21)
	@JsonPropertyDescription("Current leaf length.")
	@Unit("m")
	@Tags("Architecture")
	public double length;

	@JsonProperty(value = "area", index = 22)
	@JsonPropertyDescription("Current leaf area.")
	@Unit("m2")
	@Tags("Architecture")
	public double area;

	@JsonProperty(value = "potentialFinalSize", index = 23)
	@JsonPropertyDescription("Potential final leaf area before realization constraints.")
	@Unit("m2")
	@Tags("Development state")
	public double potentialFinalSize;

	@JsonProperty(value = "realizedFinalSize", index = 24)
	@JsonPropertyDescription("Realized final leaf-area target after initialization constraints.")
	@Unit("m2")
	@Tags("Development state")
	public double realizedFinalSize;

	@JsonProperty(value = "profileFinalSizeLocked", index = 25)
	@JsonPropertyDescription("Whether a profile-derived final-size target is locked against replacement.")
	@Tags("Development state")
	public boolean profileFinalSizeLocked;

	@JsonProperty(value = "currentAreaToRealizedFinalRatio", index = 26)
	@JsonPropertyDescription("Current leaf area divided by the realized final-area target.")
	@Unit("-")
	@Tags("Development state")
	public double currentAreaToRealizedFinalRatio;

	@JsonProperty(value = "maxLength", index = 27)
	@JsonPropertyDescription("Configured maximum leaf length.")
	@Unit("m")
	@Tags("Development state")
	public double maxLength;

	@JsonProperty(value = "potLength", index = 28)
	@JsonPropertyDescription("Potential leaf length before water and carbon limitations.")
	@Unit("m")
	@Tags("Development state")
	public double potLength;

	@JsonProperty(value = "tm", index = 29)
	@JsonPropertyDescription("Leaf expansion timing parameter tm in the active thermal-time scale.")
	@Tags("Development state")
	public double tm;

	@JsonProperty(value = "te", index = 30)
	@JsonPropertyDescription("Leaf expansion end time in the active thermal-time scale.")
	@Tags("Development state")
	public double te;

	@JsonProperty(value = "parentID", index = 31)
	@JsonPropertyDescription("Stored graph identifier of the parent organ.")
	@Tags("Architecture")
	public long parentID;

	@JsonProperty(value = "plantBaseID", index = 32)
	@JsonPropertyDescription("Stored graph identifier of the owning PlantBase.")
	@Tags("Identifiers")
	public long plantBaseID;

	@JsonProperty(value = "earlyLeafFallbackUsedThisStep", index = 33)
	@JsonPropertyDescription("Whether the early-leaf light fallback was used during this step.")
	@Tags("Development state")
	public boolean earlyLeafFallbackUsedThisStep;

	@JsonProperty(value = "hasValidLeafLightForPhotosynthesis", index = 34)
	@JsonPropertyDescription("Whether the leaf has a finite positive light result suitable for photosynthesis.")
	@Tags("Development state")
	public boolean hasValidLeafLightForPhotosynthesis;

	@JsonProperty(value = "incPARm2", index = 35)
	@JsonPropertyDescription("Incident photosynthetically active radiation per leaf area.")
	@Unit("umol/m2/s")
	@Tags("Light")
	public double incPARm2;

	@JsonProperty(value = "absm2", index = 36)
	@JsonPropertyDescription("Total absorbed radiation per leaf area.")
	@Unit("umol/m2/s")
	@Tags("Light")
	public double absm2;

	@JsonProperty(value = "absPAR", index = 37)
	@JsonPropertyDescription("Total photosynthetically active radiation absorbed by the leaf.")
	@Unit("umol/s")
	@Tags("Light")
	public double absPAR;

	@JsonProperty(value = "PAnet", index = 38)
	@JsonPropertyDescription("Potential net leaf photosynthesis before hydraulic limitation.")
	@Unit("umol CO2/m2/s")
	@Tags("Carbon")
	public double PAnet;

	@JsonProperty(value = "Anet", index = 39)
	@JsonPropertyDescription("Realized net leaf photosynthesis.")
	@Unit("umol CO2/m2/s")
	@Tags("Carbon")
	public double Anet;

	@JsonProperty(value = "waterFluxPotential", index = 40)
	@JsonPropertyDescription("Potential leaf water flux used by the hydraulic calculation.")
	@Unit("mg/leaf/s")
	@Tags("Water")
	public double waterFluxPotential;

	@JsonProperty(value = "Lpot", index = 41)
	@JsonPropertyDescription("Potential elongation increment before stress multipliers.")
	@Unit("m")
	@Tags("Development state")
	public double Lpot;

	@JsonProperty(value = "fw", index = 42)
	@JsonPropertyDescription("Water-stress multiplier on leaf elongation.")
	@Unit("-")
	@Tags("Water")
	public double fw;

	@JsonProperty(value = "fc", index = 43)
	@JsonPropertyDescription("Carbon-stress multiplier on leaf elongation.")
	@Unit("-")
	@Tags("Carbon")
	public double fc;

	@JsonProperty(value = "dL_pot", index = 44)
	@JsonPropertyDescription("Leaf elongation increment at the potential stage.")
	@Unit("m")
	@Tags("Development state")
	public double dL_pot;

	@JsonProperty(value = "dL_w", index = 45)
	@JsonPropertyDescription("Leaf elongation increment after water limitation.")
	@Unit("m")
	@Tags("Water")
	public double dL_w;

	@JsonProperty(value = "dL_final", index = 46)
	@JsonPropertyDescription("Leaf elongation increment after water and carbon limitation.")
	@Unit("m")
	@Tags("Development state")
	public double dL_final;

	@JsonProperty(value = "dA_pot", index = 47)
	@JsonPropertyDescription("Leaf-area increment at the potential stage.")
	@Unit("m2")
	@Tags("Development state")
	public double dA_pot;

	@JsonProperty(value = "dA_w", index = 48)
	@JsonPropertyDescription("Leaf-area increment after water limitation.")
	@Unit("m2")
	@Tags("Water")
	public double dA_w;

	@JsonProperty(value = "dA_final", index = 49)
	@JsonPropertyDescription("Leaf-area increment after water and carbon limitation.")
	@Unit("m2")
	@Tags("Development state")
	public double dA_final;

	@JsonProperty(value = "waterPotential", index = 50)
	@JsonPropertyDescription("Committed leaf water potential.")
	@Unit("MPa")
	@Tags("Water")
	public double waterPotential;

	@JsonProperty(value = "sugarConcentration_phloem", index = 51)
	@JsonPropertyDescription("Phloem sugar concentration used for leaf sink unloading.")
	@Tags("Carbon")
	public double sugarConcentration_phloem;

	@JsonProperty(value = "structureDM_PRI_PT", index = 52)
	@JsonPropertyDescription("Potential primary structural carbon demand of the leaf.")
	@Unit("mg C")
	@Tags("Carbon")
	public double structureDM_PRI_PT;

	@JsonProperty(value = "structureDM", index = 53)
	@JsonPropertyDescription("Realized structural carbon allocation to the leaf.")
	@Unit("mg C")
	@Tags("Carbon")
	public double structureDM;

	@JsonProperty(value = "unloading", index = 54)
	@JsonPropertyDescription("Carbon unloaded from the phloem to the leaf during the step.")
	@Unit("mg C")
	@Tags("Carbon")
	public double unloading;

	@JsonProperty(value = "carbon_nonStructure", index = 55)
	@JsonPropertyDescription("Leaf non-structural carbon pool.")
	@Unit("mg C")
	@Tags("Carbon")
	public double carbon_nonStructure;

	@JsonProperty(value = "fNSC", index = 56)
	@JsonPropertyDescription("Fraction of leaf total carbon held as non-structural carbon.")
	@Unit("-")
	@Tags("Carbon")
	public double fNSC;

	@JsonProperty(value = "loading", index = 57)
	@JsonPropertyDescription("Carbon loaded from the leaf into the phloem during the step.")
	@Unit("mg C")
	@Tags("Carbon")
	public double loading;

	@JsonProperty(value = "carbonAssimilation", index = 58)
	@JsonPropertyDescription("Carbon assimilated by the leaf during the step.")
	@Unit("mg C")
	@Tags("Carbon")
	public double carbonAssimilation;

	@JsonProperty(value = "maintenanceDM", index = 59)
	@JsonPropertyDescription("Accepted phloem unloading that supports leaf maintenance.")
	@Unit("mg C/h")
	@Tags("Carbon")
	public double maintenanceDM;

	@JsonProperty(value = "leafSolubleCarbonMgC", index = 60)
	@JsonPropertyDescription("Leaf soluble/transportable carbon pool.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafSolubleCarbonMgC;

	@JsonProperty(value = "leafStarchCarbonMgC", index = 61)
	@JsonPropertyDescription("Leaf transitory starch carbon pool.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafStarchCarbonMgC;

	@JsonProperty(value = "leafTotalNSCMgC", index = 62)
	@JsonPropertyDescription("Sum of soluble and starch leaf carbon.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafTotalNSCMgC;

	@JsonProperty(value = "leafSolubleCToStructuralC", index = 63)
	@JsonPropertyDescription("Soluble carbon divided by structural leaf carbon.")
	@Unit("-")
	@Tags("Carbon")
	public double leafSolubleCToStructuralC;

	@JsonProperty(value = "leafStarchCToStructuralC", index = 64)
	@JsonPropertyDescription("Starch carbon divided by structural leaf carbon.")
	@Unit("-")
	@Tags("Carbon")
	public double leafStarchCToStructuralC;

	@JsonProperty(value = "leafBaselineStarchSynthesisMgC", index = 65)
	@JsonPropertyDescription("Daytime assimilation partitioned directly to starch this step.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafBaselineStarchSynthesisMgC;

	@JsonProperty(value = "leafOverflowStarchSynthesisMgC", index = 66)
	@JsonPropertyDescription("Excess soluble carbon converted internally to starch this step.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafOverflowStarchSynthesisMgC;

	@JsonProperty(value = "leafStarchDegradationMgC", index = 67)
	@JsonPropertyDescription("Demand-driven starch carbon mobilised this step.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafStarchDegradationMgC;

	@JsonProperty(value = "leafPotentialStarchDegradationMgC", index = 68)
	@JsonPropertyDescription("Maximum starch carbon that could be mobilised this step.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafPotentialStarchDegradationMgC;

	@JsonProperty(value = "leafPotentialLoadingMgC", index = 69)
	@JsonPropertyDescription("Soluble-carbon-constrained potential phloem loading before source regulation.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafPotentialLoadingMgC;

	@JsonProperty(value = "leafActualLoadingMgC", index = 70)
	@JsonPropertyDescription("Accepted phloem loading after source regulation.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafActualLoadingMgC;

	@JsonProperty(value = "leafSourceLoadingFactor", index = 71)
	@JsonPropertyDescription("Existing phloem-sugar source response applied to potential loading.")
	@Unit("-")
	@Tags("Carbon")
	public double leafSourceLoadingFactor;

	@JsonProperty(value = "leafLocalSolubleDemandMgC", index = 72)
	@JsonPropertyDescription("Maintenance demand not covered by accepted phloem unloading.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafLocalSolubleDemandMgC;

	@JsonProperty(value = "leafCarbonMobilizationCostMgC", index = 73)
	@JsonPropertyDescription("Carbon transport cost Q_TRANS times accepted loading.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafCarbonMobilizationCostMgC;

	@JsonProperty(value = "leafCarbonClosureResidualMgC", index = 74)
	@JsonPropertyDescription("Two-pool accepted-step carbon closure residual.")
	@Unit("mg C")
	@Tags("Solver diagnostics")
	public double leafCarbonClosureResidualMgC;

	@JsonProperty(value = "leafStarchFeedbackTarget", index = 75)
	@JsonPropertyDescription("Instantaneous starch-acclimation inhibition target.")
	@Unit("-")
	@Tags("Carbon")
	public double leafStarchFeedbackTarget;

	@JsonProperty(value = "leafStarchFeedbackState", index = 76)
	@JsonPropertyDescription("Slow accepted starch-acclimation inhibition state.")
	@Unit("-")
	@Tags("Carbon")
	public double leafStarchFeedbackState;

	@JsonProperty(value = "imposedPhloemSugar", index = 77)
	@JsonPropertyDescription("Test-only imposed common-pool phloem sugar mass fraction.")
	@Unit("g sugar/g phloem sap")
	@Tags("Solver diagnostics")
	public double imposedPhloemSugar;

	@JsonProperty(value = "leafCarbonCommitCount", index = 78)
	@JsonPropertyDescription("Cumulative number of accepted two-pool commits for this leaf.")
	@Unit("-")
	@Tags("Solver diagnostics")
	public int leafCarbonCommitCount;

	@JsonProperty(value = "leafCarbonCapacityOverflowMgC", index = 79)
	@JsonPropertyDescription("Carbon retained above the nominal total leaf reserve target; this is not a carbon loss.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafCarbonCapacityOverflowMgC;

	@JsonProperty(value = "leafSolubleCarbonMgCPerGDM", index = 80)
	@JsonPropertyDescription("Leaf soluble carbon per unit leaf dry mass.")
	@Unit("mg C/g DM")
	@Tags("Carbon")
	public double leafSolubleCarbonMgCPerGDM;

	@JsonProperty(value = "leafStarchCarbonMgCPerGDM", index = 81)
	@JsonPropertyDescription("Leaf starch carbon per unit leaf dry mass; carbon mass, not starch or glucose-equivalent mass.")
	@Unit("mg C/g DM")
	@Tags("Carbon")
	public double leafStarchCarbonMgCPerGDM;

	@JsonProperty(value = "leafMaintenanceDemandMgC", index = 82)
	@JsonPropertyDescription("Regulated explicit maintenance demand during the step in either leaf carbon mode; negative net assimilation already includes its share.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafMaintenanceDemandMgC;

	@JsonProperty(value = "leafMaintenanceFromSolubleMgC", index = 83)
	@JsonPropertyDescription("Maintenance carbon supplied from the local soluble pool.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafMaintenanceFromSolubleMgC;

	@JsonProperty(value = "leafMaintenanceFromStarchMgC", index = 84)
	@JsonPropertyDescription("Maintenance carbon supplied through nocturnal starch mobilisation.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafMaintenanceFromStarchMgC;

	@JsonProperty(value = "leafMaintenanceFromPhloemMgC", index = 85)
	@JsonPropertyDescription("Residual maintenance carbon supplied through phloem unloading.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafMaintenanceFromPhloemMgC;

	@JsonProperty(value = "isPhotoperiodLight", index = 86)
	@JsonPropertyDescription("Biological photoperiod state, independent of the radiation activity threshold.")
	@Unit("-")
	@Tags("Carbon")
	public boolean isPhotoperiodLight;

	@JsonProperty(value = "hoursUntilExpectedDawn", index = 87)
	@JsonPropertyDescription("Hours remaining to expected dawn in darkness; zero during photoperiod light.")
	@Unit("h")
	@Tags("Carbon")
	public double hoursUntilExpectedDawn;

	@JsonProperty(value = "leafRawPotentialLoadingMgC", index = 88)
	@JsonPropertyDescription("Uncapped soluble-carbon potential loading before source regulation.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafRawPotentialLoadingMgC;

	@JsonProperty(value = "leafMaximumLoadingCapacityMgC", index = 89)
	@JsonPropertyDescription("Size-scaled loading capacity for this step; zero when the optional ceiling is disabled.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafMaximumLoadingCapacityMgC;

	@JsonProperty(value = "leafLoadingCapacityLimited", index = 90)
	@JsonPropertyDescription("True when the optional size-scaled ceiling reduces raw potential loading.")
	@Unit("-")
	@Tags("Carbon")
	public boolean leafLoadingCapacityLimited;

	@JsonProperty(value = "leafPotentialLoadingPerStructuralCPerHour", index = 91)
	@JsonPropertyDescription("Raw potential loading divided by structural leaf carbon and step duration.")
	@Unit("h-1")
	@Tags("Carbon")
	public double leafPotentialLoadingPerStructuralCPerHour;

	@JsonProperty(value = "leafCarbonPreparationCount", index = 92)
	@JsonPropertyDescription("Cumulative number of accepted start-of-step two-pool preparations.")
	@Unit("-")
	@Tags("Solver diagnostics")
	public int leafCarbonPreparationCount;

	@JsonProperty(value = "globalRadiation", index = 93)
	@JsonPropertyDescription("Current incident global radiation used by the environment.")
	@Unit("umol photons/m2/s")
	@Tags("Environment")
	public double globalRadiation;

	@JsonProperty(value = "leafStructuralDryMass", index = 94)
	@JsonPropertyDescription("Structural leaf dry mass derived from structural C and leaf C_CONTENT.")
	@Unit("mg DM leaf-1")
	@Tags("Carbon")
	public double leafStructuralDryMass;

	@JsonProperty(value = "leafTotalDryMassEquivalent", index = 95)
	@JsonPropertyDescription("Legacy total leaf dry-mass equivalent; inherited biomass applies C_CONTENT to all C pools.")
	@Unit("mg DM leaf-1")
	@Tags("Carbon")
	public double leafTotalDryMassEquivalent;

	@JsonProperty(value = "leafNSCDryMassEquivalent", index = 96)
	@JsonPropertyDescription("NSC mass equivalent under the legacy C_CONTENT convention; not measured carbohydrate dry mass.")
	@Unit("mg DM leaf-1")
	@Tags("Carbon")
	public double leafNSCDryMassEquivalent;

	@JsonProperty(value = "leafStructuralLMA", index = 97)
	@JsonPropertyDescription("Current retained structural leaf dry mass per area.")
	@Unit("g DM m-2")
	@Tags("Carbon")
	public double leafStructuralLMA;

	@JsonProperty(value = "leafTotalLMA", index = 98)
	@JsonPropertyDescription("Legacy total leaf dry-mass equivalent per area.")
	@Unit("g DM m-2")
	@Tags("Carbon")
	public double leafTotalLMA;

	@JsonProperty(value = "leafStructuralSLA", index = 99)
	@JsonPropertyDescription("Leaf area per structural dry mass.")
	@Unit("m2 kg-1")
	@Tags("Carbon")
	public double leafStructuralSLA;

	@JsonProperty(value = "leafTotalSLA", index = 100)
	@JsonPropertyDescription("Leaf area per legacy total dry-mass equivalent.")
	@Unit("m2 kg-1")
	@Tags("Carbon")
	public double leafTotalSLA;

	@JsonProperty(value = "leafOptionalNSCImportMgC", index = 101)
	@JsonPropertyDescription("Accepted optional phloem carbon import into leaf NSC in this step.")
	@Unit("mg C step-1")
	@Tags("Carbon")
	public double leafOptionalNSCImportMgC;

	@JsonProperty(value = "leafRetainedStructuralCMgC", index = 102)
	@JsonPropertyDescription("Gross construction allocation minus growth respiration in this step.")
	@Unit("mg C step-1")
	@Tags("Carbon")
	public double leafRetainedStructuralCMgC;

	@JsonProperty(value = "leafOptionalNSCCapacityMgC", index = 103)
	@JsonPropertyDescription("Remaining nominal leaf reserve capacity under the existing maxRes rule; diagnostic only.")
	@Unit("mg C")
	@Tags("Carbon")
	public double leafOptionalNSCCapacityMgC;

	@JsonProperty(value = "leafAllocationCarbonClosureResidualMgC", index = 104)
	@JsonPropertyDescription("Leaf pool update minus expected pre-update C plus retained structural and NSC changes.")
	@Unit("mg C step-1")
	@Tags("Carbon")
	public double leafAllocationCarbonClosureResidualMgC;

	@JsonProperty(value = "ppfdHistoryCount", index = 105)
	@JsonPropertyDescription("Number of genuine valid daily PPFD observations in the rolling history.")
	@Unit("d")
	@Tags("Light")
	public int ppfdHistoryCount;

	@JsonProperty(value = "ppfdWorkingMean", index = 106)
	@JsonPropertyDescription("Available-day mean PPFD used by the calibrated PPFD10-LMA relationship, or the neutral prior when count is zero.")
	@Unit("mol/m2/d")
	@Tags("Light")
	public double ppfdWorkingMean;

	@JsonProperty(value = "ppfdHistorySource", index = 107)
	@JsonPropertyDescription("History provenance: fallback, predecessor, predecessor+own, or own.")
	@Tags("Light")
	public String ppfdHistorySource;

	@JsonProperty(value = "morphologicalLMATarget", index = 108)
	@JsonPropertyDescription("Current light-acclimated morphological LMA target, frozen after the existing lock condition.")
	@Unit("g DM/m2")
	@Tags("Carbon")
	public double morphologicalLMATarget;

	@JsonProperty(value = "constructionLMATarget", index = 109)
	@JsonPropertyDescription("Model-assumption-derived non-storage construction LMA target using the configured initial structural fraction.")
	@Unit("g DM/m2")
	@Tags("Carbon")
	public double constructionLMATarget;

	@JsonProperty(value = "grossConstructionDemandMgC", index = 110)
	@JsonPropertyDescription("Accepted gross structural construction allocation before growth respiration.")
	@Unit("mg C step-1")
	@Tags("Carbon")
	public double grossConstructionDemandMgC;

	@JsonProperty(value = "growthRespirationMgC", index = 111)
	@JsonPropertyDescription("Construction respiration from gross allocation under the shared GROWTHRQ contract.")
	@Unit("mg C step-1")
	@Tags("Carbon")
	public double growthRespirationMgC;

	@JsonProperty(value = "morphologicalLMALocked", index = 112)
	@JsonPropertyDescription("Whether the developmental LMA target has reached its existing lock condition.")
	@Unit("-")
	@Tags("Carbon")
	public boolean morphologicalLMALocked;

	@JsonProperty(value = "leafRealisedMaintenanceMgC", index = 113)
	@JsonPropertyDescription("Committed explicit maintenance funded by local substrates and accepted phloem import. Negative net assimilation already contains its share; only the excess is an additional external loss.")
	@Unit("mg C step-1")
	@Tags("Carbon")
	public double leafRealisedMaintenanceMgC;

	@JsonProperty(value = "leafUnmetMaintenanceMgC", index = 114)
	@JsonPropertyDescription("Regulated explicit maintenance demand minus realised maintenance. Unfunded demand is recorded without debiting or creating carbon.")
	@Unit("mg C step-1")
	@Tags("Carbon")
	public double leafUnmetMaintenanceMgC;
}
