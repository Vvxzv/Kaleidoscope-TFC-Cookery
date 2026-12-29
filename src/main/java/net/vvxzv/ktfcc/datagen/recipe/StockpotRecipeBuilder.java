package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.crafting.recipe.StockpotVisuals;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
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

public class StockpotRecipeBuilder extends RecipeBuilder {
    private final List<Ingredient> ingredients = new ArrayList<>();
    private ResourceLocation soupBase = null;
    private final ItemStack result;
    private int time = 0;
    private Ingredient carrier = Ingredient.of(Items.BOWL);
    private boolean emptyCarrier = false;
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
        this.emptyCarrier = true;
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
    public void serializeRecipeData(JsonObject json) {
        JsonArray ingredientsJson = new JsonArray();
        this.ingredients.stream().filter((i) -> i != Ingredient.EMPTY).forEach((i) -> ingredientsJson.add(i.toJson()));
        json.add("ingredients", ingredientsJson);

        if(this.soupBase != null) {
            json.addProperty("soup_base", this.soupBase.toString());
        }

        JsonObject itemJson = new JsonObject();
        itemJson.addProperty("item", Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(this.result.getItem())).toString());
        if (this.result.getCount() > 1) {
            itemJson.addProperty("count", this.result.getCount());
        }
        json.add("result", itemJson);

        if(this.time > 0) {
            json.addProperty("time", this.time);
        }

        if (this.emptyCarrier) {
            json.addProperty("empty_carrier", true);
        } else if (!this.carrier.isEmpty()) {
            json.add("carrier", this.carrier.toJson());
        }

        if(this.cookingTexture != StockpotVisuals.DEFAULT_COOKING_TEXTURE) {
            json.addProperty("cooking_texture", this.cookingTexture.toString());
        }

        if(this.finishedTexture != StockpotVisuals.DEFAULT_COOKING_TEXTURE) {
            json.addProperty("finished_texture", this.finishedTexture.toString());
        }

        if(this.cookingBubbleColor != StockpotVisuals.DEFAULT_COOKING_BUBBLE_COLOR) {
            json.addProperty("cooking_bubble_color", this.cookingBubbleColor);
        }

        if(this.finishedBubbleColor != StockpotVisuals.DEFAULT_FINISHED_BUBBLE_COLOR) {
            json.addProperty("finished_bubble_color", this.finishedBubbleColor);
        }

    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.STOCKPOT_SERIALIZER.get();
    }
}
