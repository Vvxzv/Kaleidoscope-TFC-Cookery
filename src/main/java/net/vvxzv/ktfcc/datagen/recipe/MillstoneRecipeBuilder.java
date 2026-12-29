package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

public class MillstoneRecipeBuilder extends RecipeBuilder {
    private final ItemLike result;
    private final int count;
    private final Ingredient ingredient;

    public MillstoneRecipeBuilder(ItemLike result, int count, Ingredient ingredient) {
        this.result = result;
        this.count = count;
        this.ingredient = ingredient;
    }

    @Override
    public void serializeRecipeData(JsonObject pJson) {
        pJson.add("ingredient", this.ingredient.toJson());
        JsonObject itemJson = new JsonObject();
        itemJson.addProperty("item", BuiltInRegistries.ITEM.getKey(this.result.asItem()).toString());
        if (this.count > 1) {
            itemJson.addProperty("count", this.count);
        }

        pJson.add("result", itemJson);

    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.MILLSTONE_SERIALIZER.get();
    }
}
