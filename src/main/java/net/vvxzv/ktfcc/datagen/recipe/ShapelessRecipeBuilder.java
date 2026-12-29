package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.core.NonNullList;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.vvxzv.ktfcc.datagen.JsonHelper;

public class ShapelessRecipeBuilder extends RecipeBuilder {
    private final ItemStack result;
    protected final NonNullList<Ingredient> ingredients = NonNullList.create();

    public ShapelessRecipeBuilder(ItemLike result, int count) {
        this(new ItemStack(result, count));
    }

    public ShapelessRecipeBuilder(ItemStack result) {
        this.result = result;
    }

    public ShapelessRecipeBuilder addIngredient(ItemLike pItem) {
        return this.addIngredients(pItem, 1);
    }

    public ShapelessRecipeBuilder addIngredient(TagKey<Item> pTag) {
        return this.addIngredients(pTag, 1);
    }

    public ShapelessRecipeBuilder addIngredient(Ingredient ingredient) {
        return this.addIngredients(ingredient, 1);
    }

    public ShapelessRecipeBuilder addIngredients(ItemLike pItem, int pQuantity) {
        for (int i = 0; i < pQuantity; i++) {
            this.ingredients.add(Ingredient.of(pItem));
        }
        return this;
    }

    public ShapelessRecipeBuilder addIngredients(TagKey<Item> pTag, int pQuantity) {
        for (int i = 0; i < pQuantity; i++) {
            this.ingredients.add(Ingredient.of(pTag));
        }
        return this;
    }

    public ShapelessRecipeBuilder addIngredients(Ingredient ingredient, int pQuantity) {
        for (int i = 0; i < pQuantity; i++) {
            this.ingredients.add(ingredient);
        }
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        JsonObject pJson = new JsonObject();

        JsonArray jsonarray = new JsonArray();
        for(Ingredient ingredient : this.ingredients) {
            jsonarray.add(JsonHelper.toJson(ingredient));
        }
        pJson.add("ingredients", jsonarray);

        pJson.add("result", JsonHelper.toJson(this.result));

        return pJson;
    }

    @Override
    public RecipeSerializer<?> getType() {
        return RecipeSerializer.SHAPELESS_RECIPE;
    }
}
