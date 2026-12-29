package net.vvxzv.ktfcc.datagen.tfcdata;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

public class TFCClimateDataProvider extends TFCDataProvider {
    public TFCClimateDataProvider(PackOutput pOutput) {
        super(pOutput, TFCDataTypes.CLIMATE);
    }

    @Override
    protected void buildData(Consumer<FinishedTFCData> pWriter) {
        climate("ktfcc:tea_tree/biluochun", 45, 100, 0, -5, 30, 0).build(pWriter);
        climate("ktfcc:tea_tree/oolong", 45, 100, 0, -5, 30, 0).build(pWriter);
        climate("ktfcc:mugwort", 25, 75, 0, 0, 30, 0).build(pWriter);
    }

    public TFCClimateDataBuilder climate(String plantId, int minHydration, int maxHydration, int hydrationWiggleRange, int minTemperature, int maxTemperature, int temperatureWiggleRange) {
        return new TFCClimateDataBuilder(ResourceLocation.parse(plantId), minHydration, maxHydration, hydrationWiggleRange, minTemperature, maxTemperature, temperatureWiggleRange);
    }
}
