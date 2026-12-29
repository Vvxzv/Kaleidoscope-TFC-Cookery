package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonObject;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.vvxzv.ktfcc.datagen.JsonHelper;

public class WeldingRecipeBuilder extends RecipeBuilder {
    private final Ingredient firstInput;
    private final Ingredient secondInput;
    private int tier = -1;
    private final ItemStackProvider outputItem;
    private boolean combineForgingBonus = false;

    public WeldingRecipeBuilder(Ingredient firstInput, Ingredient secondInput, ItemStackProvider outputItem) {
        this.firstInput = firstInput;
        this.secondInput = secondInput;
        this.outputItem = outputItem;
    }

    public WeldingRecipeBuilder tier(int tier) {
        this.tier = tier;
        return this;
    }

    public WeldingRecipeBuilder bonus() {
        this.combineForgingBonus = true;
        return this;
    }

    @Override
    public void serializeRecipeData(JsonObject pJson) {
        pJson.add("first_input", this.firstInput.toJson());
        pJson.add("second_input", this.secondInput.toJson());
        pJson.add("result", JsonHelper.toJson(this.outputItem));
        if(this.tier > -1) {
            pJson.addProperty("tier", this.tier);
        }
        if(this.combineForgingBonus) {
            pJson.addProperty("combine_forging_bonus", true);
        }
    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.WELDING.get();
    }
}
