package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.crafting.recipe.SteamerRecipe;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

public class SteamerRecipeBuilder extends RecipeBuilder {
    private Ingredient ingredient;
    private final ItemStack result;
    private int cookTick = 1200;

    public SteamerRecipeBuilder(ItemLike result, int count) {
        this.result = new ItemStack(result, count);
    }

    public SteamerRecipeBuilder ingredient(ItemLike item) {
        return this.ingredient(Ingredient.of(item));
    }

    public SteamerRecipeBuilder ingredient(TagKey<Item> tag) {
        return this.ingredient(Ingredient.of(tag));
    }

    public SteamerRecipeBuilder ingredient(Ingredient ingredient) {
        this.ingredient = ingredient;
        return this;
    }

    public SteamerRecipeBuilder cookTick(int cookTick) {
        this.cookTick = cookTick;
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        SteamerRecipe recipe = new SteamerRecipe(this.ingredient, this.result, this.cookTick);
        return SteamerRecipe.CODEC.encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.STEAMER_SERIALIZER.get();
    }
}
