package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.crafting.recipe.PotRecipe;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.List;

public class PotRecipeBuilder extends RecipeBuilder {
    private int time = 200;
    private int stirFryCount = 3;
    private Ingredient carrier = Ingredient.EMPTY;
    private final List<Ingredient> ingredients = new ArrayList<>();
    private final ItemStack result;

    public PotRecipeBuilder(ItemLike result, int count) {
        this.result = new ItemStack(result, count);
    }

    public PotRecipeBuilder addIngredient(ItemLike pItem) {
        return this.addIngredients(pItem, 1);
    }

    public PotRecipeBuilder addIngredient(TagKey<Item> pTag) {
        return this.addIngredients(pTag, 1);
    }

    public PotRecipeBuilder addIngredient(Ingredient ingredient) {
        return this.addIngredients(ingredient, 1);
    }

    public PotRecipeBuilder addIngredients(ItemLike pItem, int pQuantity) {
        for (int i = 0; i < pQuantity; i++) {
            this.ingredients.add(Ingredient.of(pItem));
        }
        return this;
    }

    public PotRecipeBuilder addIngredients(TagKey<Item> pTag, int pQuantity) {
        for (int i = 0; i < pQuantity; i++) {
            this.ingredients.add(Ingredient.of(pTag));
        }
        return this;
    }

    public PotRecipeBuilder addIngredients(Ingredient ingredient, int pQuantity) {
        for (int i = 0; i < pQuantity; i++) {
            this.ingredients.add(ingredient);
        }
        return this;
    }

    public PotRecipeBuilder time(int time) {
        this.time = time;
        return this;
    }

    public PotRecipeBuilder bowlCarrier() {
        return this.carrier(Items.BOWL);
    }

    public PotRecipeBuilder carrier(ItemLike item) {
        return this.carrier(Ingredient.of(item));
    }

    public PotRecipeBuilder carrier(TagKey<Item> tag) {
        return this.carrier(Ingredient.of(tag));
    }

    public PotRecipeBuilder carrier(Ingredient ingredient) {
        this.carrier = ingredient;
        return this;
    }

    public PotRecipeBuilder stirFryCount(int count) {
        this.stirFryCount = count;
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        PotRecipe recipe = new PotRecipe(this.time, this.stirFryCount, this.carrier, this.ingredients, this.result);
        return PotRecipe.CODEC.encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.POT_SERIALIZER.get();
    }
}
