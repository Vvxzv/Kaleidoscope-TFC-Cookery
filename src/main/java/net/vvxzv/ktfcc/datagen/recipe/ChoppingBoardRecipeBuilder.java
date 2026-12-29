package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.crafting.recipe.ChoppingBoardRecipe;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;

public class ChoppingBoardRecipeBuilder extends RecipeBuilder {
    private final List<ItemStack> results = new ArrayList<>();
    private final ResourceLocation modelId;
    private final Ingredient ingredient;
    private int cutCount = 4;

    public ChoppingBoardRecipeBuilder(Ingredient ingredient, ResourceLocation modelId) {
        this.ingredient = ingredient;
        this.modelId = modelId;
    }

    public ChoppingBoardRecipeBuilder addResult(ItemLike item) {
        return this.addResult(item, 1);
    }

    public ChoppingBoardRecipeBuilder addResult(ItemLike item, int count) {
        this.results.add(new ItemStack(item, count));
        return this;
    }

    public ChoppingBoardRecipeBuilder cutCount(int count) {
        this.cutCount = count;
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        ChoppingBoardRecipe recipe = new ChoppingBoardRecipe(this.ingredient, this.results, this.cutCount, this.modelId);
        return ChoppingBoardRecipe.CODEC.encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.CHOPPING_BOARD_SERIALIZER.get();
    }
}
