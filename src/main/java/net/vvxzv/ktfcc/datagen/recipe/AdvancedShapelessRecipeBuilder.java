package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.dries007.tfc.common.recipes.AdvancedShapelessRecipe;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.Optional;

public class AdvancedShapelessRecipeBuilder extends ShapelessRecipeBuilder {
    private final ItemStackProvider result;
    private Optional<Ingredient> primaryIngredient = Optional.empty();
    private Optional<ItemStackProvider> remainder = Optional.empty();

    public AdvancedShapelessRecipeBuilder(ItemStackProvider result) {
        super(result.stack().getItem(), result.stack().getCount());
        this.result = result;
    }

    public AdvancedShapelessRecipeBuilder primaryIngredient(Ingredient primaryIngredient, ItemStackProvider remainder) {
        this.remainder = Optional.of(remainder);
        return this.primaryIngredient(primaryIngredient);
    }

    public AdvancedShapelessRecipeBuilder primaryIngredient(Ingredient primaryIngredient) {
        this.primaryIngredient = Optional.of(primaryIngredient);
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        AdvancedShapelessRecipe recipe = new AdvancedShapelessRecipe(this.ingredients, this.result, this.remainder, this.primaryIngredient);
        return AdvancedShapelessRecipe.CODEC.codec().encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.ADVANCED_SHAPELESS_CRAFTING.get();
    }
}
