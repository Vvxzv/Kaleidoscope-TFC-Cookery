package net.vvxzv.ktfcc.datagen.tfcdata;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;

public abstract class TFCDataBuilder implements FinishedTFCData {
    protected final ResourceLocation id;
    protected final Ingredient ingredient;

    public TFCDataBuilder(ResourceLocation id, Ingredient ingredient) {
        this.id = id;
        this.ingredient = ingredient;
    }

    @Override
    public JsonObject serialize() {
        JsonObject jsonobject = new JsonObject();
        if(!this.ingredient.isEmpty()) {
            jsonobject.add("ingredient", this.ingredient.toJson());
        }
        this.serializeData(jsonobject);
        return jsonobject;
    }

    @Override
    public ResourceLocation getId() {
        return this.id;
    }
}
