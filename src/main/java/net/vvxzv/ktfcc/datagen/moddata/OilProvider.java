package net.vvxzv.ktfcc.datagen.moddata;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

public class OilProvider extends ModDataProvider {
    public OilProvider(PackOutput pOutput) {
        super(pOutput, DataType.OIL);
    }

    @Override
    protected void buildData(Consumer<FinishedData> pWriter) {
        oil("tfc:olive_oil", 50).build(pWriter);
        oil("firmalife:soybean_oil", 50).build(pWriter);
        oil("tfc:canola_oil", 20).build(pWriter);
        oil("tfc:tallow", 10).build(pWriter);
    }

    public OilBuilder oil(String oilFluidId, int consume) {
        return this.oil(ResourceLocation.parse(oilFluidId), consume);
    }

    public OilBuilder oil(ResourceLocation oilFluidId, int consume) {
        return new OilBuilder(oilFluidId, consume);
    }
}
