package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.vvxzv.ktfcc.datagen.JsonHelper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KnappingRecipeBuilder extends RecipeBuilder {
    private String knappingType = "tfc:clay";
    private List<String> patterns = new ArrayList<>();
    private final ItemStack result;
    private Ingredient ingredient = Ingredient.EMPTY;

    public KnappingRecipeBuilder(ItemLike result, int count) {
        this.result = new ItemStack(result, count);
    }

    public KnappingRecipeBuilder type(String knappingType) {
        return this.type(ResourceLocation.parse(knappingType));
    }

    public KnappingRecipeBuilder type(ResourceLocation knappingType) {
        this.knappingType = knappingType.toString();
        return this;
    }
    public KnappingRecipeBuilder patterns(String... pattern) {
        this.patterns.addAll(Arrays.asList(pattern));
        return this;
    }

    public KnappingRecipeBuilder ingredient(Ingredient ingredient) {
        this.ingredient = ingredient;
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        JsonObject object = new JsonObject();
        object.addProperty("knapping_type", this.knappingType);

        JsonArray array = new JsonArray();
        for (String s: this.patterns) {
            array.add(s);
        }
        object.add("pattern", array);
        if(!this.ingredient.isEmpty()) {
            object.add("ingredient", JsonHelper.toJson(this.ingredient));
        }

        object.add("result", JsonHelper.toJson(this.result));
        return object;
    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.KNAPPING.get();
    }
}
