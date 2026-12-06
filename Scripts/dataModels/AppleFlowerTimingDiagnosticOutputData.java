import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonRootName;
import io.github.fruitcropxl.output.annotation.Tags;
import io.github.fruitcropxl.output.annotation.Unit;
import java.io.Serializable;
@JsonRootName("apple-flower-timing-diagnostic")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AppleFlowerTimingDiagnosticOutputData implements Serializable {
	private static final long serialVersionUID = 1L;

	@JsonProperty(value = "timestamp", index = 0)
	@JsonPropertyDescription("Simulation time stamp in ISO 8601 format.")
	@Tags("Timing")
	public String timestamp;

	@JsonProperty(value = "step", index = 1)
	@JsonPropertyDescription("Simulation step represented by the diagnostic row.")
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
	@JsonPropertyDescription("Plant identifier associated with the diagnostic row.")
	@Tags("Identifiers")
	public int plantNumber;

	@JsonProperty(value = "fieldInstanceId", index = 8)
	@JsonPropertyDescription("Field-instance identifier associated with the diagnostic row.")
	@Tags("Identifiers")
	public int fieldInstanceId;

	@JsonProperty(value = "recordType", index = 9)
	@JsonPropertyDescription("Flower-timing event type.")
	@Tags("Development state")
	public String recordType;

	@JsonProperty(value = "sourceApexID", index = 10)
	@JsonPropertyDescription("Graph identifier of the source apex.")
	@Tags("Architecture")
	public long sourceApexID;

	@JsonProperty(value = "flowerId", index = 11)
	@JsonPropertyDescription("Graph identifier of the flower.")
	@Tags("Architecture")
	public long flowerId;

	@JsonProperty(value = "sourceRosetteTarget", index = 12)
	@JsonPropertyDescription("Target number of source-rosette leaves.")
	@Tags("Development state")
	public int sourceRosetteTarget;

	@JsonProperty(value = "sourceRosetteAppearanceRank", index = 13)
	@JsonPropertyDescription("Source-rosette rank at flower appearance.")
	@Tags("Development state")
	public int sourceRosetteAppearanceRank;

	@JsonProperty(value = "apexBirthAge", index = 14)
	@JsonPropertyDescription("Source-apex age at birth in the active thermal-time scale.")
	@Tags("Timing")
	public double apexBirthAge;

	@JsonProperty(value = "apexBirthAgeD", index = 15)
	@JsonPropertyDescription("Source-apex day-age marker at birth.")
	@Unit("d")
	@Tags("Timing")
	public double apexBirthAgeD;

	@JsonProperty(value = "apexBirthAgeGdd", index = 16)
	@JsonPropertyDescription("Source-apex growing-degree-day marker at birth.")
	@Unit("degree d")
	@Tags("Timing")
	public double apexBirthAgeGdd;

	@JsonProperty(value = "apexAppearanceAge", index = 17)
	@JsonPropertyDescription("Source-apex age at flower appearance in the active thermal-time scale.")
	@Tags("Timing")
	public double apexAppearanceAge;

	@JsonProperty(value = "apexAppearanceAgeD", index = 18)
	@JsonPropertyDescription("Source-apex day-age marker at flower appearance.")
	@Unit("d")
	@Tags("Timing")
	public double apexAppearanceAgeD;

	@JsonProperty(value = "apexAppearanceAgeGdd", index = 19)
	@JsonPropertyDescription("Source-apex growing-degree-day marker at flower appearance.")
	@Unit("degree d")
	@Tags("Timing")
	public double apexAppearanceAgeGdd;

	@JsonProperty(value = "apexThermalSinceBudBurstAtAppearance", index = 20)
	@JsonPropertyDescription("Source-apex thermal time since bud burst at flower appearance.")
	@Tags("Timing")
	public double apexThermalSinceBudBurstAtAppearance;

	@JsonProperty(value = "currentApexThermalSinceBudBurst", index = 21)
	@JsonPropertyDescription("Current source-apex thermal time since bud burst.")
	@Tags("Timing")
	public double currentApexThermalSinceBudBurst;

	@JsonProperty(value = "floweringTDFromBudBurst", index = 22)
	@JsonPropertyDescription("Configured flowering thermal-time delay from bud burst.")
	@Tags("Development state")
	public double floweringTDFromBudBurst;

	@JsonProperty(value = "flowerLocalAge", index = 23)
	@JsonPropertyDescription("Local flower age in the active thermal-time scale.")
	@Tags("Timing")
	public double flowerLocalAge;

	@JsonProperty(value = "flowerLocalAgeD", index = 24)
	@JsonPropertyDescription("Local flower age in days.")
	@Unit("d")
	@Tags("Timing")
	public double flowerLocalAgeD;

	@JsonProperty(value = "hasFlowered", index = 25)
	@JsonPropertyDescription("Whether the flower has reached flowering.")
	@Tags("Development state")
	public boolean hasFlowered;

	@JsonProperty(value = "ageDAtFlowering", index = 26)
	@JsonPropertyDescription("Flower day-age recorded at flowering.")
	@Unit("d")
	@Tags("Timing")
	public double ageDAtFlowering;

	@JsonProperty(value = "daysAfterBloom", index = 27)
	@JsonPropertyDescription("Elapsed days since the recorded flowering age.")
	@Unit("d")
	@Tags("Timing")
	public double daysAfterBloom;

	@JsonProperty(value = "fruitingDaysAfterBloom", index = 28)
	@JsonPropertyDescription("Configured days after bloom required for fruit conversion.")
	@Unit("d")
	@Tags("Development state")
	public double fruitingDaysAfterBloom;

	@JsonProperty(value = "orchardDAFB", index = 29)
	@JsonPropertyDescription("Orchard days after full bloom at this row (fruitInitialization full-bloom reference).")
	@Unit("d")
	@Tags("Timing")
	public double orchardDAFB;

	@JsonProperty(value = "growthClock", index = 30)
	@JsonPropertyDescription("Flower potential-growth clock (thermal time since source bud burst for mixed buds).")
	@Unit("thermal d")
	@Tags("Timing")
	public double growthClock;

	@JsonProperty(value = "growthClockOffset", index = 31)
	@JsonPropertyDescription("Offset from local flower age to the growth clock.")
	@Unit("thermal d")
	@Tags("Timing")
	public double growthClockOffset;

	@JsonProperty(value = "growthTm", index = 32)
	@JsonPropertyDescription("Beta-curve time of maximum potential growth rate on the growth clock.")
	@Unit("thermal d")
	@Tags("Development state")
	public double growthTm;

	@JsonProperty(value = "growthTe", index = 33)
	@JsonPropertyDescription("Beta-curve end of potential growth on the growth clock.")
	@Unit("thermal d")
	@Tags("Development state")
	public double growthTe;

	@JsonProperty(value = "potentialTerminalBiomass", index = 34)
	@JsonPropertyDescription("Sampled potential terminal flower/fruitlet dry mass reached at growthTe.")
	@Unit("mg")
	@Tags("Carbon")
	public double potentialTerminalBiomass;

	@JsonProperty(value = "potentialBiomass", index = 35)
	@JsonPropertyDescription("Temperature-only potential flower/fruitlet dry mass at this row.")
	@Unit("mg")
	@Tags("Carbon")
	public double potentialBiomass;

	@JsonProperty(value = "biomass", index = 36)
	@JsonPropertyDescription("Realised flower/fruitlet dry mass at this row.")
	@Unit("mg")
	@Tags("Carbon")
	public double biomass;

	@JsonProperty(value = "carbonStructure", index = 37)
	@JsonPropertyDescription("Flower structural carbon.")
	@Unit("mg C")
	@Tags("Carbon")
	public double carbonStructure;

	@JsonProperty(value = "carbonNonStructure", index = 38)
	@JsonPropertyDescription("Flower non-structural carbon.")
	@Unit("mg C")
	@Tags("Carbon")
	public double carbonNonStructure;

	@JsonProperty(value = "potentialGrowthDM", index = 39)
	@JsonPropertyDescription("Last hourly temperature-only potential dry-matter increment.")
	@Unit("mg h-1")
	@Tags("Carbon")
	public double potentialGrowthDM;

	@JsonProperty(value = "potentialCarbonDemand", index = 40)
	@JsonPropertyDescription("Last hourly potential growth carbon demand (water-limited, gross of construction cost).")
	@Unit("mg C h-1")
	@Tags("Carbon")
	public double potentialCarbonDemand;

	@JsonProperty(value = "acceptedPhloemGrowthC", index = 41)
	@JsonPropertyDescription("Last hourly accepted phloem growth carbon.")
	@Unit("mg C h-1")
	@Tags("Carbon")
	public double acceptedPhloemGrowthC;

	@JsonProperty(value = "selfAssimC", index = 42)
	@JsonPropertyDescription("Last hourly self-assimilated growth carbon.")
	@Unit("mg C h-1")
	@Tags("Carbon")
	public double selfAssimC;

	@JsonProperty(value = "growthRespC", index = 43)
	@JsonPropertyDescription("Last hourly construction respiration.")
	@Unit("mg C h-1")
	@Tags("Carbon")
	public double growthRespC;

	@JsonProperty(value = "maintRespC", index = 44)
	@JsonPropertyDescription("Last hourly maintenance respiration.")
	@Unit("mg C h-1")
	@Tags("Carbon")
	public double maintRespC;

	@JsonProperty(value = "cumAcceptedPhloemC", index = 45)
	@JsonPropertyDescription("Cumulative accepted phloem growth carbon since initiation (water/carbon-limited modes).")
	@Unit("mg C")
	@Tags("Carbon")
	public double cumAcceptedPhloemC;

	@JsonProperty(value = "cumSelfAssimC", index = 46)
	@JsonPropertyDescription("Cumulative self-assimilated growth carbon since initiation.")
	@Unit("mg C")
	@Tags("Carbon")
	public double cumSelfAssimC;

	@JsonProperty(value = "cumGrowthRespC", index = 47)
	@JsonPropertyDescription("Cumulative construction respiration since initiation.")
	@Unit("mg C")
	@Tags("Carbon")
	public double cumGrowthRespC;

	@JsonProperty(value = "cumMaintRespC", index = 48)
	@JsonPropertyDescription("Cumulative maintenance respiration since initiation.")
	@Unit("mg C")
	@Tags("Carbon")
	public double cumMaintRespC;

	@JsonProperty(value = "cumMaintSuppliedC", index = 49)
	@JsonPropertyDescription("Cumulative phloem carbon to NSC (maintenance and reserve supply net of loading).")
	@Unit("mg C")
	@Tags("Carbon")
	public double cumMaintSuppliedC;

	@JsonProperty(value = "carbonClosureResidual", index = 50)
	@JsonPropertyDescription("Flower carbon minus initial carbon and cumulative fluxes (water/carbon-limited modes).")
	@Unit("mg C")
	@Tags("Carbon")
	public double carbonClosureResidual;

	@JsonProperty(value = "convertedToFruit", index = 51)
	@JsonPropertyDescription("Whether the Flower-to-Fruit rewrite has been scheduled.")
	@Tags("Development state")
	public boolean convertedToFruit;

	@JsonProperty(value = "dropped", index = 52)
	@JsonPropertyDescription("Whether the flower was dropped by carbon-limited drop.")
	@Tags("Development state")
	public boolean dropped;

	@JsonProperty(value = "fruitingTimeMode", index = 53)
	@JsonPropertyDescription("Flower-to-Fruit clock: calendarDays (fruitingDaysAfterBloom) or thermalDays (fruitingThermalDaysAfterBloom).")
	@Tags("Development state")
	public String fruitingTimeMode;

	@JsonProperty(value = "ageTdAtFlowering", index = 54)
	@JsonPropertyDescription("Flower Wang-Engel thermal age (ageTd) at this flower's own bloom.")
	@Unit("thermal d")
	@Tags("Timing")
	public double ageTdAtFlowering;

	@JsonProperty(value = "thermalDaysAfterBloom", index = 55)
	@JsonPropertyDescription("Wang-Engel thermal time since this flower's own bloom.")
	@Unit("thermal d")
	@Tags("Timing")
	public double thermalDaysAfterBloom;

	@JsonProperty(value = "fruitingThermalDaysAfterBloom", index = 56)
	@JsonPropertyDescription("Configured flower-local thermal threshold for conversion (thermalDays mode; NaN otherwise).")
	@Unit("thermal d")
	@Tags("Development state")
	public double fruitingThermalDaysAfterBloom;

	@JsonProperty(value = "orchardThermalAfterFullBloom", index = 57)
	@JsonPropertyDescription("Orchard Wang-Engel thermal time accumulated since orchard full bloom 00:00; NaN when the run starts after full bloom.")
	@Unit("thermal d")
	@Tags("Timing")
	public double orchardThermalAfterFullBloom;

	@JsonProperty(value = "initialStockSource", index = 58)
	@JsonPropertyDescription("Source of the flower's creation stock on appearance rows (external_initial_bud_stock: material of the unmodelled bud); empty on other record types.")
	@Tags("Carbon")
	public String initialStockSource;

	@JsonProperty(value = "initialBudStockTransferDM_mg", index = 59)
	@JsonPropertyDescription("External initial bud-stock dry mass recognized once at this flower's creation (Flower.initialBiomass); per event, not a rate; 0 on non-appearance rows.")
	@Unit("mg DM")
	@Tags("Carbon")
	public double initialBudStockTransferDM_mg;

	@JsonProperty(value = "initialBudStockTransferC_mg", index = 60)
	@JsonPropertyDescription("External initial bud-stock carbon recognized once at this flower's creation (Flower.initialCarbonTotal); per event, not a rate, already counted once in the flower closure; 0 on non-appearance rows.")
	@Unit("mg C")
	@Tags("Carbon")
	public double initialBudStockTransferC_mg;
}
