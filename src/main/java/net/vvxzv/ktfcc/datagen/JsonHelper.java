package net.vvxzv.ktfcc.datagen;

import com.google.gson.JsonElement;
import com.mojang.serialization.JsonOps;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.fluids.FluidStack;

public class JsonHelper {
    public static JsonElement toJson(FluidStack fluidStack) {
        return FluidStack.CODEC.encodeStart(JsonOps.INSTANCE, fluidStack).getOrThrow();
    }

    public static JsonElement toJson(ItemStack stack) {
        return ItemStack.CODEC.encodeStart(JsonOps.INSTANCE, stack).getOrThrow();
    }

    public static JsonElement toJson(Ingredient ingredient) {
        return Ingredient.CODEC.encodeStart(JsonOps.INSTANCE, ingredient).getOrThrow();
    }

    public static JsonElement toJson(ItemStackProvider itemStackProvider) {
        return ItemStackProvider.CODEC.encodeStart(JsonOps.INSTANCE, itemStackProvider).getOrThrow();
    }
}
