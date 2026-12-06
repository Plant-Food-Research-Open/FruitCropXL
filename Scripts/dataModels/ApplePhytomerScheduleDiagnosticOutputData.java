import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonRootName;
import io.github.fruitcropxl.output.annotation.Tags;
import io.github.fruitcropxl.output.annotation.Unit;
import java.io.Serializable;

@JsonRootName("apple-phytomer-schedule-diagnostic")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApplePhytomerScheduleDiagnosticOutputData implements Serializable {
	private static final long serialVersionUID = 1L;

	@JsonProperty(value = "step", index = 0)
	@Tags("Timing")
	public int step;

	@JsonProperty(value = "timestamp", index = 1)
	@Tags("Timing")
	public String timestamp;

	@JsonProperty(value = "year", index = 2)
	@Tags("Timing")
	public int year;

	@JsonProperty(value = "dayOfYear", index = 3)
	@Tags("Timing")
	public int dayOfYear;

	@JsonProperty(value = "hourOfDay", index = 4)
	@Tags("Timing")
	public int hourOfDay;

	@JsonProperty(value = "plantNumber", index = 5)
	@Tags("Identifiers")
	public int plantNumber;

	@JsonProperty(value = "fieldInstanceId", index = 6)
	@Tags("Identifiers")
	public int fieldInstanceId;

	@JsonProperty(value = "apexId", index = 7)
	@Tags("Architecture")
	public long apexId;

	@JsonProperty(value = "parentAxisApexId", index = 8)
	@Tags("Architecture")
	public long parentAxisApexId;

	@JsonProperty(value = "shootType", index = 9)
	@Tags("Architecture")
	public String shootType;

	@JsonProperty(value = "Ta", index = 10)
	@Unit("degree C")
	@Tags("Environment")
	public double Ta;

	@JsonProperty(value = "WE_response", index = 11)
	@Unit("-")
	@Tags("Timing")
	public double WE_response;

	@JsonProperty(value = "deltaAge", index = 12)
	@JsonPropertyDescription("Hourly active-age increment: WE_response multiplied by DT.")
	@Unit("thermal d")
	@Tags("Timing")
	public double deltaAge;

	@JsonProperty(value = "apex_age", index = 13)
	@Unit("thermal d")
	@Tags("Timing")
	public double apexAge;

	@JsonProperty(value = "apex_birth_age", index = 14)
	@Unit("thermal d")
	@Tags("Timing")
	public double apexBirthAge;

	@JsonProperty(value = "origin_bud_age_before_burst", index = 15)
	@JsonPropertyDescription("Originating mixed bud age immediately before its bud-break update.")
	@Unit("thermal d")
	@Tags("Timing")
	public double originBudAgeBeforeBurst;

	@JsonProperty(value = "origin_bud_age_at_burst", index = 16)
	@JsonPropertyDescription("Originating mixed bud age when shouldBreak authorized bud break.")
	@Unit("thermal d")
	@Tags("Timing")
	public double originBudAgeAtBurst;

	@JsonProperty(value = "shootGrowthDelay", index = 17)
	@Unit("thermal d")
	@Tags("Timing")
	public double shootGrowthDelay;

	@JsonProperty(value = "rank", index = 18)
	@Tags("Architecture")
	public int rank;

	@JsonProperty(value = "nodeCadence", index = 19)
	@Unit("thermal d phytomer-1")
	@Tags("Timing")
	public double nodeCadence;

	@JsonProperty(value = "rank_times_nodeCadence", index = 20)
	@Unit("thermal d")
	@Tags("Timing")
	public double rankTimesNodeCadence;

	@JsonProperty(value = "due", index = 21)
	@Tags("Development state")
	public boolean due;

	@JsonProperty(value = "phytomer_emitted", index = 22)
	@JsonPropertyDescription("True when shouldProducePhytomer reserved this rank for the current develop rewrite.")
	@Tags("Development state")
	public boolean phytomerEmitted;

	@JsonProperty(value = "decision", index = 23)
	@Tags("Development state")
	public String decision;

	@JsonProperty(value = "developmentMode", index = 24)
	@Tags("Development state")
	public String developmentMode;

	@JsonProperty(value = "bourseDevelopmentAge", index = 25)
	@Unit("thermal d")
	@Tags("Timing")
	public double bourseDevelopmentAge;

	@JsonProperty(value = "plastochron", index = 26)
	@JsonPropertyDescription("Neoformed phytomer-primordium initiation interval.")
	@Unit("thermal d primordium-1")
	@Tags("Timing")
	public double plastochron;

	@JsonProperty(value = "phyllochron", index = 27)
	@JsonPropertyDescription("Visible phytomer/leaf appearance interval.")
	@Unit("thermal d phytomer-1")
	@Tags("Timing")
	public double phyllochron;

	@JsonProperty(value = "boursePreformedPhytomerCount", index = 28)
	@Unit("primordia")
	@Tags("Development state")
	public int boursePreformedPhytomerCount;

	@JsonProperty(value = "initiatedPhytomerCount", index = 29)
	@Unit("primordia")
	@Tags("Development state")
	public int initiatedPhytomerCount;

	@JsonProperty(value = "appearedPhytomerCount", index = 30)
	@Unit("phytomers")
	@Tags("Development state")
	public int appearedPhytomerCount;

	@JsonProperty(value = "plannedNodeCount", index = 31)
	@Unit("phytomers")
	@Tags("Development state")
	public int plannedNodeCount;

	@JsonProperty(value = "nextInitiationThreshold", index = 32)
	@Unit("thermal d")
	@Tags("Timing")
	public double nextInitiationThreshold;

	@JsonProperty(value = "nextAppearanceThreshold", index = 33)
	@Unit("thermal d")
	@Tags("Timing")
	public double nextAppearanceThreshold;

	@JsonProperty(value = "primordiumExistsForCurrentRank", index = 34)
	@Tags("Development state")
	public boolean primordiumExistsForCurrentRank;

	@JsonProperty(value = "initiationDue", index = 35)
	@Tags("Development state")
	public boolean initiationDue;

	@JsonProperty(value = "appearanceDue", index = 36)
	@Tags("Development state")
	public boolean appearanceDue;

	@JsonProperty(value = "developmentClass", index = 37)
	@Tags("Development state")
	public String developmentClass;
}
