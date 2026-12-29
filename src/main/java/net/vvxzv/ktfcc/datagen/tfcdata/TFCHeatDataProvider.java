package net.vvxzv.ktfcc.datagen.tfcdata;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.Nullable;

import java.util.function.Consumer;

public class TFCHeatDataProvider extends TFCDataProvider {
    public TFCHeatDataProvider(PackOutput pOutput) {
        super(pOutput, TFCDataTypes.HEAT);
    }

    @Override
    protected void buildData(Consumer<FinishedTFCData> pWriter) {
        heat(pWriter, "ktfcc:unfired_enamel_basin");
        heat(pWriter, "ktfcc:unfired_cup");
        heat(pWriter, "kaleidoscope_cookery:raw_bamboo_tube_rice");
        heat(pWriter, "kaleidoscope_cookery:bamboo_tube_rice");
        heat(pWriter, "kaleidoscope_cookery:stuffed_dough_food");
        heat(pWriter, "kaleidoscope_cookery:samsa");
    }

    public void heat(Consumer<FinishedTFCData> pWriter, String itemId) {
        heat(pWriter, itemId, 1);
    }

    public void heat(Consumer<FinishedTFCData> pWriter, String itemId, float heat_capacity) {
        heat(pWriter, BuiltInRegistries.ITEM.get(ResourceLocation.parse(itemId)), heat_capacity);
    }

    public void heat(Consumer<FinishedTFCData> pWriter, ItemLike item, float heat_capacity) {
        heat(pWriter, BuiltInRegistries.ITEM.getKey(item.asItem()), Ingredient.of(item), heat_capacity);
    }

    public void heat(Consumer<FinishedTFCData> pWriter, ResourceLocation id, Ingredient ingredient, float heat_capacity) {
        heat(pWriter, id, ingredient, heat_capacity, null, null);
    }

    public void heat(Consumer<FinishedTFCData> pWriter, ResourceLocation id, Ingredient ingredient, float heat_capacity, @Nullable Float forging_temperature, @Nullable Float welding_temperature) {
        pWriter.accept(new TFCHeatDataBuilder(id, ingredient, heat_capacity, forging_temperature, welding_temperature));
    }
}
