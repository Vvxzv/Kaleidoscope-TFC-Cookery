package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.vvxzv.ktfcc.datagen.JsonHelper;

public class AdvancedShapelessRecipeBuilder extends ShapelessRecipeBuilder {
    private final ItemStackProvider result;
    private Ingredient primaryIngredient = null;

    public AdvancedShapelessRecipeBuilder(ItemStackProvider result) {
        super(result.stack().get().getItem(), result.stack().get().getCount());
        this.result = result;
    }

    public AdvancedShapelessRecipeBuilder primaryIngredient(ItemLike item) {
        return this.primaryIngredient(Ingredient.of(item));
    }

    public AdvancedShapelessRecipeBuilder primaryIngredient(TagKey<Item> tag) {
        return this.primaryIngredient(Ingredient.of(tag));
    }

    public AdvancedShapelessRecipeBuilder primaryIngredient(Ingredient ingredient) {
        this.primaryIngredient = ingredient;
        return this;
    }

    @Override
    public void serializeRecipeData(JsonObject pJson) {
        JsonArray jsonarray = new JsonArray();
        for(Ingredient ingredient : this.ingredients) {
            jsonarray.add(ingredient.toJson());
        }
        pJson.add("ingredients", jsonarray);

        pJson.add("result", JsonHelper.toJson(this.result));
        if(this.primaryIngredient != null) {
            pJson.add("primary_ingredient", this.primaryIngredient.toJson());
        }

    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.ADVANCED_SHAPELESS_CRAFTING.get();
    }
}
