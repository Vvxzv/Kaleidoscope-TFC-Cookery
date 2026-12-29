package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.crafting.output.RandomOutput;
import com.github.ysbbbbbb.kaleidoscopecookery.crafting.recipe.MillstoneRecipe;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;

public class MillstoneRecipeBuilder extends RecipeBuilder {
    private final List<RandomOutput> results = new ArrayList<>();
    private final Ingredient ingredient;

    public MillstoneRecipeBuilder(Ingredient input) {
        this.ingredient = input;
    }

    public MillstoneRecipeBuilder addResult(ItemLike item) {
        return this.addResult(item, 1);
    }

    public MillstoneRecipeBuilder addResult(ItemLike item, int count) {
        return this.addResult(item, count, 1);
    }

    public MillstoneRecipeBuilder addResult(ItemLike item, float chance) {
        return this.addResult(item, 1, chance);
    }

    public MillstoneRecipeBuilder addResult(ItemLike item, int count, float chance) {
        this.results.add(new RandomOutput(new ItemStack(item, count), chance));
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        MillstoneRecipe recipe = new MillstoneRecipe(this.ingredient, this.results);
        return MillstoneRecipe.CODEC.encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.MILLSTONE_SERIALIZER.get();
    }
}
