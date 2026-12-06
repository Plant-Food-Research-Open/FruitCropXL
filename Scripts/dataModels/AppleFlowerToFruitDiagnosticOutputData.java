import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonRootName;
import io.github.fruitcropxl.output.annotation.Tags;
import io.github.fruitcropxl.output.annotation.Unit;
import java.io.Serializable;
@JsonRootName("apple-flower-to-fruit-diagnostic")
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AppleFlowerToFruitDiagnosticOutputData implements Serializable {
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

	@JsonProperty(value = "flowerId", index = 9)
	@JsonPropertyDescription("Graph identifier of the source flower.")
	@Tags("Architecture")
	public long flowerId;

	@JsonProperty(value = "fruitId", index = 10)
	@JsonPropertyDescription("Graph identifier of the initialized fruit.")
	@Tags("Architecture")
	public long fruitId;

	@JsonProperty(value = "parentInternodeId", index = 11)
	@JsonPropertyDescription("Graph identifier of the parent internode.")
	@Tags("Architecture")
	public long parentInternodeId;

	@JsonProperty(value = "flowerBiomass", index = 12)
	@JsonPropertyDescription("Flower dry biomass immediately before fruit conversion.")
	@Unit("mg")
	@Tags("Carbon")
	public double flowerBiomass;

	@JsonProperty(value = "flowerFreshWeight", index = 13)
	@JsonPropertyDescription("Flower fresh weight immediately before fruit conversion.")
	@Unit("mg")
	@Tags("Development state")
	public double flowerFreshWeight;

	@JsonProperty(value = "flowerWaterContent", index = 14)
	@JsonPropertyDescription("Flower water-content fraction immediately before fruit conversion.")
	@Unit("-")
	@Tags("Water")
	public double flowerWaterContent;

	@JsonProperty(value = "fruitBiomassAfterInit", index = 15)
	@JsonPropertyDescription("Fruit dry biomass immediately after initialization.")
	@Unit("mg")
	@Tags("Carbon")
	public double fruitBiomassAfterInit;

	@JsonProperty(value = "fruitFreshWeightAfterInit", index = 16)
	@JsonPropertyDescription("Fruit fresh weight immediately after initialization.")
	@Unit("mg")
	@Tags("Development state")
	public double fruitFreshWeightAfterInit;

	@JsonProperty(value = "flowerAge", index = 17)
	@JsonPropertyDescription("Flower age in the active thermal-time scale.")
	@Tags("Timing")
	public double flowerAge;

	@JsonProperty(value = "flowerAgeD", index = 18)
	@JsonPropertyDescription("Flower age in days.")
	@Unit("d")
	@Tags("Timing")
	public double flowerAgeD;

	@JsonProperty(value = "ageDAtFlowering", index = 19)
	@JsonPropertyDescription("Flower day-age recorded at flowering.")
	@Unit("d")
	@Tags("Timing")
	public double ageDAtFlowering;

	@JsonProperty(value = "daysAfterBloom", index = 20)
	@JsonPropertyDescription("Elapsed days since the recorded flowering age.")
	@Unit("d")
	@Tags("Timing")
	public double daysAfterBloom;

	@JsonProperty(value = "fruitingDaysAfterBloom", index = 21)
	@JsonPropertyDescription("Configured days after bloom required for fruit conversion.")
	@Unit("d")
	@Tags("Development state")
	public double fruitingDaysAfterBloom;

	@JsonProperty(value = "FRUIT_DRY_WEIGHT", index = 22)
	@JsonPropertyDescription("Configured initial fruit dry weight.")
	@Unit("mg")
	@Tags("Development state")
	public double FRUIT_DRY_WEIGHT;

	@JsonProperty(value = "FRUIT_FRESH_WEIGHT", index = 23)
	@JsonPropertyDescription("Configured initial fruit fresh weight.")
	@Unit("mg")
	@Tags("Development state")
	public double FRUIT_FRESH_WEIGHT;

	@JsonProperty(value = "FRUIT_AGE_AFTER_FULLBLOOM", index = 24)
	@JsonPropertyDescription("Configured initial fruit age after full bloom.")
	@Unit("d")
	@Tags("Development state")
	public int FRUIT_AGE_AFTER_FULLBLOOM;

	@JsonProperty(value = "hasFlowered", index = 25)
	@JsonPropertyDescription("Whether the source flower had reached flowering.")
	@Tags("Development state")
	public boolean hasFlowered;

	@JsonProperty(value = "dropped", index = 26)
	@JsonPropertyDescription("Whether the source flower was marked as dropped.")
	@Tags("Development state")
	public boolean dropped;

	@JsonProperty(value = "recordType", index = 27)
	@JsonPropertyDescription("Row type: conversion (biological Flower to Fruit rewrite) or serviceActivation (fromInputAtDAFB prescribed state).")
	@Tags("Development state")
	public String recordType;

	@JsonProperty(value = "initializationMode", index = 28)
	@JsonPropertyDescription("Effective fruitInitialization.mode: legacy, fromFlower or fromInputAtDAFB.")
	@Tags("Development state")
	public String initializationMode;

	@JsonProperty(value = "initialStateSource", index = 29)
	@JsonPropertyDescription("Source of the fruit state after this row: legacyInput, flower, flowerPending or input.")
	@Tags("Development state")
	public String initialStateSource;

	@JsonProperty(value = "orchardFullBloomDate", index = 30)
	@JsonPropertyDescription("Orchard full-bloom reference date (ISO 8601).")
	@Tags("Timing")
	public String orchardFullBloomDate;

	@JsonProperty(value = "orchardDAFB", index = 31)
	@JsonPropertyDescription("Orchard days after full bloom at this row.")
	@Unit("d")
	@Tags("Timing")
	public double orchardDAFB;

	@JsonProperty(value = "flowerCreationDate", index = 32)
	@JsonPropertyDescription("Source flower creation date (ISO 8601); empty on serviceActivation rows.")
	@Tags("Timing")
	public String flowerCreationDate;

	@JsonProperty(value = "flowerFloweringDate", index = 33)
	@JsonPropertyDescription("Individual flowering date of the source flower (ISO 8601); empty on serviceActivation rows.")
	@Tags("Timing")
	public String flowerFloweringDate;

	@JsonProperty(value = "biologicalConversionDate", index = 34)
	@JsonPropertyDescription("Date of the biological Flower to Fruit conversion (ISO 8601).")
	@Tags("Timing")
	public String biologicalConversionDate;

	@JsonProperty(value = "conversionOrchardDAFB", index = 35)
	@JsonPropertyDescription("Orchard days after full bloom at the biological conversion.")
	@Unit("d")
	@Tags("Timing")
	public double conversionOrchardDAFB;

	@JsonProperty(value = "serviceActivationDate", index = 36)
	@JsonPropertyDescription("Date the fruit-growth service became active (ISO 8601); empty while pending.")
	@Tags("Timing")
	public String serviceActivationDate;

	@JsonProperty(value = "serviceActivationOrchardDAFB", index = 37)
	@JsonPropertyDescription("Orchard days after full bloom at fruit-service activation; NaN while pending.")
	@Unit("d")
	@Tags("Timing")
	public double serviceActivationOrchardDAFB;

	@JsonProperty(value = "fruitServiceAgeDAtInit", index = 38)
	@JsonPropertyDescription("Fruit-service clock (ageD) immediately after this initialization.")
	@Unit("d")
	@Tags("Timing")
	public double fruitServiceAgeDAtInit;

	@JsonProperty(value = "fruitDemandActive", index = 39)
	@JsonPropertyDescription("Whether the fruit has physiological carbon demand after this row (false while pending).")
	@Tags("Development state")
	public boolean fruitDemandActive;

	@JsonProperty(value = "stateBiomassBeforeInit", index = 40)
	@JsonPropertyDescription("Dry mass of the state replaced by this initialization (flower at conversion; pending fruit at activation).")
	@Unit("mg")
	@Tags("Carbon")
	public double stateBiomassBeforeInit;

	@JsonProperty(value = "stateCarbonBeforeInit", index = 41)
	@JsonPropertyDescription("Carbon of the state replaced by this initialization.")
	@Unit("mg C")
	@Tags("Carbon")
	public double stateCarbonBeforeInit;

	@JsonProperty(value = "fruitCarbonAfterInit", index = 42)
	@JsonPropertyDescription("Fruit carbon immediately after initialization in the service convention.")
	@Unit("mg C")
	@Tags("Carbon")
	public double fruitCarbonAfterInit;

	@JsonProperty(value = "fruitWaterMassAfterInit", index = 43)
	@JsonPropertyDescription("Fruit water mass immediately after initialization.")
	@Unit("mg")
	@Tags("Water")
	public double fruitWaterMassAfterInit;

	@JsonProperty(value = "dryMassDiscontinuity", index = 44)
	@JsonPropertyDescription("fruitBiomassAfterInit minus stateBiomassBeforeInit.")
	@Unit("mg")
	@Tags("Carbon")
	public double dryMassDiscontinuity;

	@JsonProperty(value = "carbonDiscontinuity", index = 45)
	@JsonPropertyDescription("fruitCarbonAfterInit minus stateCarbonBeforeInit (carbon-fraction convention or prescribed boundary).")
	@Unit("mg C")
	@Tags("Carbon")
	public double carbonDiscontinuity;

	@JsonProperty(value = "stateAdjustmentType", index = 46)
	@JsonPropertyDescription("flowerTransfer (dry mass conserved), initialConditionAdjustment (prescribed observed state) or legacySeeding (backend seeded from initial conditions).")
	@Tags("Development state")
	public String stateAdjustmentType;

	@JsonProperty(value = "initialConditionAdjustmentDryMass", index = 47)
	@JsonPropertyDescription("Prescribed initial-condition dry-mass adjustment (not assimilation or modelled uptake); 0 for flowerTransfer.")
	@Unit("mg")
	@Tags("Carbon")
	public double initialConditionAdjustmentDryMass;

	@JsonProperty(value = "initialConditionAdjustmentCarbon", index = 48)
	@JsonPropertyDescription("Carbon equivalent of the prescribed adjustment in the fruit-service convention; outside the physiological carbon balance.")
	@Unit("mg C")
	@Tags("Carbon")
	public double initialConditionAdjustmentCarbon;

	@JsonProperty(value = "carbonConventionChange", index = 49)
	@JsonPropertyDescription("flowerTransfer only: fruit-service carbon minus flower carbon for the same dry mass (carbon-fraction convention).")
	@Unit("mg C")
	@Tags("Carbon")
	public double carbonConventionChange;

	@JsonProperty(value = "fruitingTimeMode", index = 50)
	@JsonPropertyDescription("Flower-to-Fruit clock: calendarDays or thermalDays.")
	@Tags("Development state")
	public String fruitingTimeMode;

	@JsonProperty(value = "thermalDaysAfterBloom", index = 51)
	@JsonPropertyDescription("Flower Wang-Engel thermal time since its own bloom at conversion (NaN on service-activation rows).")
	@Unit("thermal d")
	@Tags("Timing")
	public double thermalDaysAfterBloom;

	@JsonProperty(value = "fruitingThermalDaysAfterBloom", index = 52)
	@JsonPropertyDescription("Configured flower-local thermal conversion threshold (thermalDays mode; NaN otherwise).")
	@Unit("thermal d")
	@Tags("Development state")
	public double fruitingThermalDaysAfterBloom;

	@JsonProperty(value = "activationTimeMode", index = 53)
	@JsonPropertyDescription("fromInputAtDAFB activation clock: calendarDAFB or thermalAfterFullBloom.")
	@Tags("Development state")
	public String activationTimeMode;

	@JsonProperty(value = "orchardThermalAfterFullBloom", index = 54)
	@JsonPropertyDescription("Orchard Wang-Engel thermal time since orchard full bloom 00:00 at this record; NaN when the run starts after full bloom.")
	@Unit("thermal d")
	@Tags("Timing")
	public double orchardThermalAfterFullBloom;

	@JsonProperty(value = "inputStartThermalAfterFullBloom", index = 55)
	@JsonPropertyDescription("Configured orchard thermal activation threshold (thermalAfterFullBloom; NaN otherwise).")
	@Unit("thermal d")
	@Tags("Development state")
	public double inputStartThermalAfterFullBloom;
}
