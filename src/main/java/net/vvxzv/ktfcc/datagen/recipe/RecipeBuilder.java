package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

public abstract class RecipeBuilder implements FinishedRecipe {
    private ResourceLocation id = null;
    private String modid = null;

    public void id(Consumer<FinishedRecipe> pWriter, ResourceLocation id) {
        this.id = id;
        pWriter.accept(this);
    }

    public void id(Consumer<FinishedRecipe> pWriter, String id) {
        this.id = ResourceLocation.parse(id);
        pWriter.accept(this);
    }

    public RecipeBuilder requireMod(String modid) {
        this.modid = modid;
        return this;
    }

    @Override
    public JsonObject serializeRecipe() {
        JsonObject jsonObject = FinishedRecipe.super.serializeRecipe();
        if(this.modid != null) {
            JsonObject condition = new JsonObject();
            condition.addProperty("type", "neoforge:mod_loaded");
            condition.addProperty("modid", this.modid);

            JsonArray array = new JsonArray();
            array.add(condition);

            jsonObject.add("neoforge:conditions", array);
        }
        return jsonObject;
    }

    @Override
    public ResourceLocation getId() {
        if(this.id != null) {
            return this.id;
        }

        throw new IllegalStateException("Recipe id can not be null!");
    }
}