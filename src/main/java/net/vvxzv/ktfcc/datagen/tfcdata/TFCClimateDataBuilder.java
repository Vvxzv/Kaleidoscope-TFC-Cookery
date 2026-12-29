package net.vvxzv.ktfcc.datagen.tfcdata;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.function.Consumer;

public class TFCClimateDataBuilder extends TFCDataBuilder {
    private final int minHydration;
    private final int maxHydration;
    private final int hydrationWiggleRange;
    private final int minTemperature;
    private final int maxTemperature;
    private final int temperatureWiggleRange;

    public TFCClimateDataBuilder(ResourceLocation id, int minHydration, int maxHydration, int hydrationWiggleRange, int minTemperature, int maxTemperature, int temperatureWiggleRange) {
        super(id, Ingredient.EMPTY);
        this.minHydration = minHydration;
        this.maxHydration = maxHydration;
        this.hydrationWiggleRange = hydrationWiggleRange;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        this.temperatureWiggleRange = temperatureWiggleRange;
    }

    public void build(Consumer<FinishedTFCData> pWriter) {
        pWriter.accept(this);
    }

    @Override
    public void serializeData(JsonObject pJson) {
        pJson.addProperty("min_hydration", this.minHydration);
        pJson.addProperty("max_hydration", this.maxHydration);
        pJson.addProperty("hydration_wiggle_range", this.hydrationWiggleRange);
        pJson.addProperty("min_temperature", this.minTemperature);
        pJson.addProperty("max_temperature", this.maxTemperature);
        pJson.addProperty("temperature_wiggle_range", this.temperatureWiggleRange);
    }
}
