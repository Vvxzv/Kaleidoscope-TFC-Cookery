package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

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
    public void serializeRecipeData(JsonObject pJson) {
        pJson.add("ingredient", this.ingredient.toJson());

        JsonArray resultArray = new JsonArray();
        for(ItemStack result : this.results) {
            JsonObject itemJson = new JsonObject();
            itemJson.addProperty("item", Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(result.getItem())).toString());
            if (result.getCount() > 1) {
                itemJson.addProperty("count", result.getCount());
            }
            resultArray.add(itemJson);
        }
        pJson.add("result", resultArray);

        if(this.cutCount != 4) {
            pJson.addProperty("cut_count", this.cutCount);
        }

        pJson.addProperty("model_id", this.modelId.toString());
    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.CHOPPING_BOARD_SERIALIZER.get();
    }
}
