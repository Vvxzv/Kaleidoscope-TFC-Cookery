package net.vvxzv.ktfcc.datagen.recipe;

import net.dries007.tfc.common.recipes.ingredients.*;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;

import java.util.ArrayList;
import java.util.List;

public interface IHelper {
    static FluidStackIngredient fluid(List<Fluid> fluid, int amount) {
        List<IngredientType.Entry<Fluid>> fluidObject = new ArrayList<>(List.of());
        for(Fluid f: fluid) {
            fluidObject.add(new IngredientType.ObjEntry<>(f));
        }
        return new FluidStackIngredient(new FluidIngredient(fluidObject), amount);
    }
    static FluidStackIngredient fluid(Fluid fluid, int amount) {
        return new FluidStackIngredient(new FluidIngredient(List.of(new IngredientType.ObjEntry<>(fluid))), amount);
    }

    static FluidStackIngredient fluid(TagKey<Fluid> fluidTag, int amount) {
        return new FluidStackIngredient(new FluidIngredient(List.of(new FluidIngredient.FluidTag(fluidTag))), amount);
    }

    static FluidItemIngredient fluidItem(List<Fluid> fluid, int amount) {
        return new FluidItemIngredient(null, fluid(fluid, amount));
    }

    static FluidItemIngredient fluidItem(Fluid fluid, int amount) {
        return new FluidItemIngredient(null, fluid(fluid, amount));
    }

    static FluidItemIngredient fluidItem(TagKey<Fluid> fluidTag, int amount) {
        return new FluidItemIngredient(null, fluid(fluidTag, amount));
    }

    static FluidItemIngredient waterItem(int amount) {
        return new FluidItemIngredient(null, fluid(Fluids.WATER, amount));
    }

    static FluidItemIngredient waterDrinkItem() {
        return new FluidItemIngredient(null, fluid(Fluids.WATER, 100));
    }

    static FluidItemIngredient waterBucketItem() {
        return new FluidItemIngredient(null, fluid(Fluids.WATER, 1000));
    }

    static NotRottenIngredient notRotten(ItemLike... items) {
        return NotRottenIngredient.of(Ingredient.of(items));
    }

    static NotRottenIngredient notRotten(TagKey<Item> items) {
        return NotRottenIngredient.of(Ingredient.of(items));
    }
}
