package net.vvxzv.ktfcc.datagen.recipe;

import net.dries007.tfc.common.recipes.ingredients.FluidContentIngredient;
import net.dries007.tfc.common.recipes.ingredients.NotRottenIngredient;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.common.crafting.IntersectionIngredient;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.List;

public interface IHelper {

    static Ingredient fluidItem(Fluid fluid, int amount) {
        return new FluidContentIngredient(SizedFluidIngredient.of(fluid, amount)).toVanilla();
    }

    static Ingredient fluidItem(FluidStack stack) {
        return new FluidContentIngredient(SizedFluidIngredient.of(stack)).toVanilla();
    }

    static Ingredient fluidItem(TagKey<Fluid> tag, int amount) {
        return new FluidContentIngredient(SizedFluidIngredient.of(tag, amount)).toVanilla();
    }

    static Ingredient waterItem(int amount) {
        return new FluidContentIngredient(SizedFluidIngredient.of(new FluidStack(Fluids.WATER, amount))).toVanilla();
    }

    static Ingredient waterDrinkItem() {
        return new FluidContentIngredient(SizedFluidIngredient.of(new FluidStack(Fluids.WATER, 100))).toVanilla();
    }

    static Ingredient waterBucketItem() {
        return new FluidContentIngredient(SizedFluidIngredient.of(new FluidStack(Fluids.WATER, 1000))).toVanilla();
    }

    static Ingredient notRotten(ItemLike... items) {
        return new IntersectionIngredient(List.of(NotRottenIngredient.INSTANCE.toVanilla(), Ingredient.of(items))).toVanilla();
    }

    static Ingredient notRotten(TagKey<Item> items) {
        return new IntersectionIngredient(List.of(NotRottenIngredient.INSTANCE.toVanilla(), Ingredient.of(items))).toVanilla();
    }
}
