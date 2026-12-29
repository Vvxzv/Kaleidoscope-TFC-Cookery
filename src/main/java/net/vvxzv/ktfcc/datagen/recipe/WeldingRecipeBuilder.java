package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.dries007.tfc.common.recipes.WeldingRecipe;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class WeldingRecipeBuilder extends RecipeBuilder {
    private final Ingredient firstInput;
    private final Ingredient secondInput;
    private int tier = -1;
    private final ItemStackProvider outputItem;
    private WeldingRecipe.Behavior behavior = WeldingRecipe.Behavior.IGNORE;

    public WeldingRecipeBuilder(Ingredient firstInput, Ingredient secondInput, ItemStackProvider outputItem) {
        this.firstInput = firstInput;
        this.secondInput = secondInput;
        this.outputItem = outputItem;
    }

    public WeldingRecipeBuilder tier(int tier) {
        this.tier = tier;
        return this;
    }

    public WeldingRecipeBuilder copyBest() {
        this.behavior = WeldingRecipe.Behavior.COPY_BEST;
        return this;
    }

    public WeldingRecipeBuilder copyWorst() {
        this.behavior = WeldingRecipe.Behavior.COPY_WORST;
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        WeldingRecipe recipe = new WeldingRecipe(this.firstInput, this.secondInput, this.tier, this.outputItem, this.behavior);
        return WeldingRecipe.CODEC.codec().encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.WELDING.get();
    }
}
