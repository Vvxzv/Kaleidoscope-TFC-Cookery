package net.vvxzv.ktfcc.datagen.tfcdata;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.vvxzv.ktfcc.datagen.JsonHelper;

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
        jsonobject.add("ingredient", JsonHelper.toJson(this.ingredient));
        this.serializeData(jsonobject);
        return jsonobject;
    }

    @Override
    public ResourceLocation getId() {
        return this.id;
    }
}
