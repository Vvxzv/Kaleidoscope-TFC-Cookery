package net.vvxzv.ktfcc.datagen.tfcdata;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import org.jetbrains.annotations.Nullable;

public class TFCHeatDataBuilder extends TFCDataBuilder {
    private final float heat_capacity;
    @Nullable
    private final Float forging_temperature;
    @Nullable
    private final Float welding_temperature;

    public TFCHeatDataBuilder(ResourceLocation id, Ingredient ingredient, float heat_capacity, @Nullable Float forging_temperature,  @Nullable Float welding_temperature) {
        super(id, ingredient);
        this.heat_capacity = heat_capacity;
        this.forging_temperature = forging_temperature;
        this.welding_temperature = welding_temperature;
    }

    @Override
    public void serializeData(JsonObject pJson) {
        pJson.addProperty("heat_capacity", this.heat_capacity);
        if(this.forging_temperature != null) {
            pJson.addProperty("forging_temperature", this.forging_temperature);
        }
        if(this.welding_temperature != null) {
            pJson.addProperty("welding_temperature", this.welding_temperature);
        }
    }
}
