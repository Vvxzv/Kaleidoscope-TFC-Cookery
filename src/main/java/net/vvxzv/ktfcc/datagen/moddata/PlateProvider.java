package net.vvxzv.ktfcc.datagen.moddata;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

public class PlateProvider extends ModDataProvider {
    public PlateProvider(PackOutput pOutput) {
        super(pOutput, DataType.PLATE);
    }

    @Override
    protected void buildData(Consumer<FinishedData> pWriter) {
        plate("kaleidoscope_cookery:apple_platter", "tfc:food/red_apple").build(pWriter);
        plate("kaleidoscope_cookery:baozi_plate", "kaleidoscope_cookery:baozi").build(pWriter);
        plate("kaleidoscope_cookery:chorus_fruit_platter", "minecraft:chorus_fruit").build(pWriter);
        plate("kaleidoscope_cookery:qingtuan_plate", "kaleidoscope_cookery:qingtuan").build(pWriter);
        plate("kaleidoscope_cookery:shengjian_mantou_plate", "kaleidoscope_cookery:shengjian_mantou").build(pWriter);
        plate("kaleidoscope_cookery:sticky_candy_plate", "kaleidoscope_cookery:sticky_candy").build(pWriter);
        plate("kaleidoscope_cookery:sticky_rice_cake_plate", "kaleidoscope_cookery:sticky_rice_cake").build(pWriter);
        plate("kaleidoscope_cookery:tomato_platter", "tfc:food/tomato").build(pWriter);
        plate("kaleidoscope_cookery:watermelon_platter", "tfc:food/melon_slice").build(pWriter);
        plate("kaleidoscope_cookery:zongzi_plate", "kaleidoscope_cookery:zongzi").build(pWriter);
    }

    public PlateBuilder plate(String plateItemId, String itemInPlateId) {
        return this.plate(ResourceLocation.parse(plateItemId), ResourceLocation.parse(itemInPlateId));
    }

    public PlateBuilder plate(ResourceLocation plateItemId, ResourceLocation itemInPlateId) {
        return new PlateBuilder(plateItemId, itemInPlateId);
    }
}
