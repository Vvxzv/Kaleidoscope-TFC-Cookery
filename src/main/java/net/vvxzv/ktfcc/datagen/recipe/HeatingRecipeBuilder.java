package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonObject;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.dries007.tfc.common.recipes.outputs.ItemStackModifier;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.vvxzv.ktfcc.datagen.JsonHelper;
import org.jetbrains.annotations.Nullable;

public class HeatingRecipeBuilder extends RecipeBuilder {
    private final Ingredient ingredient;
    private ItemStackProvider outputItem = null;
    private FluidStack outputFluid = null;
    private final float temperature;
    private boolean useDurability;
    private double chance;

    public HeatingRecipeBuilder(Ingredient ingredient, float temperature) {
        this.ingredient = ingredient;
        this.temperature = temperature;
        this.useDurability = false;
        this.chance = 1;
    }

    public HeatingRecipeBuilder outputItem(ItemLike itemLike) {
        return this.outputItem(itemLike, 1);
    }

    public HeatingRecipeBuilder outputItem(ItemLike itemLike, int count) {
        return this.outputItem(ItemStackProvider.of(new ItemStack(itemLike, count)));
    }

    public HeatingRecipeBuilder outputItem(ItemLike itemLike, ItemStackModifier... modifiers) {
        return this.outputItem(ItemStackProvider.of(new ItemStack(itemLike), modifiers));
    }

    public HeatingRecipeBuilder outputItem(ItemStackProvider outputItem) {
        this.outputItem = outputItem;
        return this;
    }

    public HeatingRecipeBuilder outputFluid(Fluid fluid) {
        return this.outputFluid(fluid, 1000);
    }

    public HeatingRecipeBuilder outputFluid(Fluid fluid, int amount) {
        return this.outputFluid(new FluidStack(fluid, amount));
    }

    public HeatingRecipeBuilder outputFluid(FluidStack fluidStack) {
        this.outputFluid = fluidStack;
        return this;
    }

    public HeatingRecipeBuilder useDurability() {
        this.useDurability = true;
        return this;
    }

    public HeatingRecipeBuilder chance(double chance) {
        this.chance = chance;
        return this;
    }

    @Override
    public void serializeRecipeData(JsonObject pJson) {
        pJson.add("ingredient", this.ingredient.toJson());

        if(this.outputItem != null) {
            pJson.add("result_item", JsonHelper.toJson(this.outputItem));
        }

        if(this.outputFluid != null) {
            pJson.add("result_fluid", JsonHelper.toJson(this.outputFluid));
        }
        pJson.addProperty("temperature", this.temperature);
        if(this.useDurability) {
            pJson.addProperty("use_durability", true);
        }
        if(this.chance > 0 && this.chance < 1) {
            pJson.addProperty("chance", this.chance);
        }
    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.HEATING.get();
    }
}
