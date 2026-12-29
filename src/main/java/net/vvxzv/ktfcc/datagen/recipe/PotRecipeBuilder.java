package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PotRecipeBuilder extends RecipeBuilder {
    private int time = 0;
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
    public void serializeRecipeData(JsonObject json) {
        if(this.time > 0) {
            json.addProperty("time", this.time);
        }
        if(this.stirFryCount != 3) {
            json.addProperty("stir_fry_count", this.stirFryCount);
        }

        if (!this.carrier.isEmpty()) {
            json.add("carrier", this.carrier.toJson());
        }

        JsonArray ingredientsJson = new JsonArray();
        this.ingredients.stream().filter((i) -> i != Ingredient.EMPTY).forEach((i) -> ingredientsJson.add(i.toJson()));
        json.add("ingredients", ingredientsJson);

        JsonObject itemJson = new JsonObject();
        itemJson.addProperty("item", Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(this.result.getItem())).toString());
        if (this.result.getCount() > 1) {
            itemJson.addProperty("count", this.result.getCount());
        }
        json.add("result", itemJson);
    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.POT_SERIALIZER.get();
    }
}
