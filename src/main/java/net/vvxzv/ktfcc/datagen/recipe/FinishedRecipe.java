package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;

public interface FinishedRecipe {
    JsonObject serializeRecipeData();

    default JsonObject serializeRecipe() {
        JsonObject jsonobject = this.serializeRecipeData();
        return this.addRecipeType(jsonobject);
    }

    default JsonObject addRecipeType(JsonObject object) {
        object.addProperty("type", BuiltInRegistries.RECIPE_SERIALIZER.getKey(this.getType()).toString());
        return object;
    }

    ResourceLocation getId();

    RecipeSerializer<?> getType();
}
