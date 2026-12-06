import java.io.Serializable;

/**
 * Backend-independent light-interception result for a leaf, fruit,
 * or soil tile.
 *
 * This is a transient calculation result. It is not an output-table DTO
 * and does not own persistent plant or field state.
 */
public final class LightInterceptionResult implements Serializable {

	private static final long serialVersionUID = 1L;

	/** Incident PAR on the target surface (umol m-2 s-1). */
	public double incPARm2;

	/** Incident far-red radiation on the target surface (umol m-2 s-1). */
	public double incFarRedm2;

	/** Incident 600-700 nm Red radiation on the target surface (umol m-2 s-1). */
	public double incRedm2;

	/** Total PAR absorbed by the target (umol s-1). */
	public double absPAR;

	/** Total 600-700 nm Red radiation absorbed by the target (umol s-1). */
	public double absRed;

	/** Total far-red radiation absorbed by the target (umol s-1). */
	public double absFarRed;

	/** Total absorbed PAR plus broadband non-PAR proxy (model radiation-equivalent umol s-1). */
	public double abs;

	/** Total absorbed radiation-equivalent quantity per target area (umol m-2 s-1). */
	public double absm2;

	/** Absorbed PAR per target area (umol m-2 s-1). */
	public double absPARm2;

	/** Relative incident or absorbed PAR / above-canopy PAR (fPAR * global radiation). */
	public double fpar;

	/** Absorbed PAR plus broadband non-PAR proxy / global radiation. */
	public double fabs;

	/**
	 * Returns a result whose numerical fields are all explicitly zero.
	 */
	public static LightInterceptionResult zero() {
		return new LightInterceptionResult();
	}
}
