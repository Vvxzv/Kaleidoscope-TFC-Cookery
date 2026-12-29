package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.crafting.recipe.StockpotRecipe;
import com.github.ysbbbbbb.kaleidoscopecookery.crafting.recipe.StockpotVisuals;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;

public class StockpotRecipeBuilder extends RecipeBuilder {
    private final List<Ingredient> ingredients = new ArrayList<>();
    private ResourceLocation soupBase = ResourceLocation.parse("minecraft:water");
    private final ItemStack result;
    private int time = 0;
    private Ingredient carrier = Ingredient.of(Items.BOWL);
    private ResourceLocation cookingTexture = StockpotVisuals.DEFAULT_COOKING_TEXTURE;
    private ResourceLocation finishedTexture = StockpotVisuals.DEFAULT_FINISHED_TEXTURE;
    private int cookingBubbleColor = StockpotVisuals.DEFAULT_COOKING_BUBBLE_COLOR;
    private int finishedBubbleColor = StockpotVisuals.DEFAULT_FINISHED_BUBBLE_COLOR;

    public StockpotRecipeBuilder(ItemLike result, int count) {
        this.result = new ItemStack(result, count);
    }

    public StockpotRecipeBuilder addIngredient(ItemLike pItem) {
        return this.addIngredients(pItem, 1);
    }

    public StockpotRecipeBuilder addIngredient(TagKey<Item> pTag) {
        return this.addIngredients(pTag, 1);
    }

    public StockpotRecipeBuilder addIngredient(Ingredient ingredient) {
        return this.addIngredients(ingredient, 1);
    }

    public StockpotRecipeBuilder addIngredients(ItemLike pItem, int pQuantity) {
        for (int i = 0; i < pQuantity; i++) {
            this.ingredients.add(Ingredient.of(pItem));
        }
        return this;
    }

    public StockpotRecipeBuilder addIngredients(TagKey<Item> pTag, int pQuantity) {
        for (int i = 0; i < pQuantity; i++) {
            this.ingredients.add(Ingredient.of(pTag));
        }
        return this;
    }

    public StockpotRecipeBuilder addIngredients(Ingredient ingredient, int pQuantity) {
        for (int i = 0; i < pQuantity; i++) {
            this.ingredients.add(ingredient);
        }
        return this;
    }

    public StockpotRecipeBuilder soupBase(String soupBase) {
        return this.soupBase(ResourceLocation.parse(soupBase));
    }

    public StockpotRecipeBuilder soupBase(ResourceLocation soupBase) {
        this.soupBase = soupBase;
        return this;
    }

    public StockpotRecipeBuilder time(int time) {
        this.time = time;
        return this;
    }

    public StockpotRecipeBuilder carrier(ItemLike item) {
        return this.carrier(Ingredient.of(item));
    }

    public StockpotRecipeBuilder carrier(TagKey<Item> tag) {
        return this.carrier(Ingredient.of(tag));
    }

    public StockpotRecipeBuilder carrier(Ingredient ingredient) {
        this.carrier = ingredient;
        return this;
    }

    public StockpotRecipeBuilder emptyCarrier() {
        this.carrier = Ingredient.EMPTY;
        return this;
    }

    public StockpotRecipeBuilder cookingTexture(String cookingTexture) {
        return this.cookingTexture(ResourceLocation.parse(cookingTexture));
    }

    public StockpotRecipeBuilder cookingTexture(ResourceLocation cookingTexture) {
        this.cookingTexture = cookingTexture;
        return this;
    }

    public StockpotRecipeBuilder finishedTexture(String cookingTexture) {
        return this.cookingTexture(ResourceLocation.parse(cookingTexture));
    }

    public StockpotRecipeBuilder finishedTexture(ResourceLocation finishedTexture) {
        this.finishedTexture = finishedTexture;
        return this;
    }

    public StockpotRecipeBuilder cookingBubbleColor(int cookingBubbleColor) {
        this.cookingBubbleColor = cookingBubbleColor;
        return this;
    }

    public StockpotRecipeBuilder finishedBubbleColor(int finishedBubbleColor) {
        this.finishedBubbleColor = finishedBubbleColor;
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        StockpotVisuals visuals = new StockpotVisuals(this.cookingTexture, this.finishedTexture, this.cookingBubbleColor, this.finishedBubbleColor);
        StockpotRecipe recipe = new StockpotRecipe(this.ingredients, this.soupBase, this.result, this.time, this.carrier, visuals, false);
        return StockpotRecipe.CODEC.encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.STOCKPOT_SERIALIZER.get();
    }
}
