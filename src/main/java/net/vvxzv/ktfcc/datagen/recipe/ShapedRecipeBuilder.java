package net.vvxzv.ktfcc.datagen.recipe;

import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.vvxzv.ktfcc.datagen.JsonHelper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class ShapedRecipeBuilder extends RecipeBuilder {
    private final ItemStack result;
    protected final Map<Character, Ingredient> key = Maps.newLinkedHashMap();
    protected final List<String> patterns = new ArrayList<>();

    public ShapedRecipeBuilder(ItemLike pResult, int pCount) {
        this(new ItemStack(pResult, pCount));
    }

    public ShapedRecipeBuilder(ItemStack result) {
        this.result = result;
    }

    public ShapedRecipeBuilder patterns(String... patterns) {
        this.patterns.addAll(Arrays.asList(patterns));
        return this;
    }

    public ShapedRecipeBuilder define(Character pSymbol, TagKey<Item> pTag) {
        return this.define(pSymbol, Ingredient.of(pTag));
    }

    public ShapedRecipeBuilder define(Character pSymbol, ItemLike pItem) {
        return this.define(pSymbol, Ingredient.of(pItem));
    }

    public ShapedRecipeBuilder define(Character pSymbol, Ingredient pIngredient) {
        if (this.key.containsKey(pSymbol)) {
            throw new IllegalArgumentException("Symbol '" + pSymbol + "' is already defined!");
        } else if (pSymbol == ' ') {
            throw new IllegalArgumentException("Symbol ' ' (whitespace) is reserved and cannot be defined");
        } else {
            this.key.put(pSymbol, pIngredient);
            return this;
        }
    }

    @Override
    public JsonObject serializeRecipeData() {
        JsonObject pJson = new JsonObject();
        if(this.patterns.size() > 3) {
            throw new IllegalArgumentException("Patterns size cannot exceed 3.");
        }

        int length = this.patterns.getFirst().length();
        JsonArray jsonarray = new JsonArray();
        for(String s : this.patterns) {
            if(s.length() != length) {
                throw new IllegalArgumentException("Patterns string length mismatch.");
            }
            jsonarray.add(s);
        }
        pJson.add("pattern", jsonarray);

        JsonObject jsonobject = new JsonObject();
        for(Map.Entry<Character, Ingredient> entry : this.key.entrySet()) {
            jsonobject.add(String.valueOf(entry.getKey()), JsonHelper.toJson(entry.getValue()));
        }
        pJson.add("key", jsonobject);

        pJson.add("result", JsonHelper.toJson(this.result));

        return pJson;
    }

    @Override
    public RecipeSerializer<?> getType() {
        return RecipeSerializer.SHAPED_RECIPE;
    }
}
