package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonObject;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.dries007.tfc.common.recipes.ingredients.FluidStackIngredient;
import net.dries007.tfc.common.recipes.ingredients.ItemStackIngredient;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.fluids.FluidStack;
import net.vvxzv.ktfcc.datagen.JsonHelper;

public class BarrelRecipeBuilder extends RecipeBuilder {
    private final Type type;
    private ItemStackIngredient inputItem = ItemStackIngredient.EMPTY;
    private FluidStackIngredient inputFluid = FluidStackIngredient.EMPTY;
    private FluidStackIngredient addedFluid = FluidStackIngredient.EMPTY;
    private ItemStackProvider outputItem = ItemStackProvider.empty();
    private FluidStack outputFluid = FluidStack.EMPTY;
    private int duration = 9600;
    private ItemStackProvider onSealItem = null;
    private ItemStackProvider onUnSealItem = null;

    private BarrelRecipeBuilder(Type type) {
        this.type = type;
    }

    public static BarrelRecipeBuilder instant() {
        return new BarrelRecipeBuilder(Type.INSTANT);
    }

    public static BarrelRecipeBuilder instantFluid(FluidStackIngredient inputFluid, FluidStackIngredient addedFluid) {
        return new BarrelRecipeBuilder(Type.INSTANT_FLUID).inputFluid(inputFluid).addedFluid(addedFluid);
    }

    public static BarrelRecipeBuilder sealed() {
        return new BarrelRecipeBuilder(Type.SEALED);
    }

    public static BarrelRecipeBuilder sealed(int duration) {
        return sealed().duration(duration);
    }

    public BarrelRecipeBuilder inputItem(ItemLike item) {
        return this.inputItem(Ingredient.of(item));
    }

    public BarrelRecipeBuilder inputItem(TagKey<Item> tag) {
        return this.inputItem(Ingredient.of(tag));
    }

    public BarrelRecipeBuilder inputItem(Ingredient ingredient) {
        return this.inputItem(ingredient, 1);
    }

    public BarrelRecipeBuilder inputItem(Ingredient ingredient, int count) {
        return this.inputItem(new ItemStackIngredient(ingredient, count));
    }

    public BarrelRecipeBuilder inputItem(ItemStackIngredient inputItem) {
        this.inputItem = inputItem;
        return this;
    }

    public BarrelRecipeBuilder inputFluid(FluidStackIngredient inputFluid) {
        this.inputFluid = inputFluid;
        return this;
    }

    public BarrelRecipeBuilder addedFluid(FluidStackIngredient addedFluid) {
        this.addedFluid = addedFluid;
        return this;
    }

    public BarrelRecipeBuilder outputItem(ItemLike item) {
        return this.outputItem(item, 1);
    }

    public BarrelRecipeBuilder outputItem(ItemLike item, int count) {
        return this.outputItem(ItemStackProvider.of(new ItemStack(item, count)));
    }

    public BarrelRecipeBuilder outputItem(ItemStackProvider outputItem) {
        this.outputItem = outputItem;
        return this;
    }

    public BarrelRecipeBuilder outputFluid(Fluid fluid) {
        this.outputFluid = new FluidStack(fluid, 1000);
        return this;
    }

    public BarrelRecipeBuilder outputFluid(Fluid fluid, int amount) {
        this.outputFluid = new FluidStack(fluid, amount);
        return this;
    }

    public BarrelRecipeBuilder outputFluid(FluidStack outputFluid) {
        this.outputFluid = outputFluid;
        return this;
    }

    public BarrelRecipeBuilder duration(int duration) {
        this.duration = duration;
        return this;
    }

    public BarrelRecipeBuilder onSealItem(ItemStackProvider onSealItem) {
        this.onSealItem = onSealItem;
        return this;
    }

    public BarrelRecipeBuilder onUnSealItem(ItemStackProvider onUnSealItem) {
        this.onUnSealItem = onUnSealItem;
        return this;
    }

    @Override
    public void serializeRecipeData(JsonObject pJson) {
        if(this.type == Type.INSTANT || this.type == Type.SEALED) {
            if(this.inputItem != ItemStackIngredient.EMPTY) {
                pJson.add("input_item", JsonHelper.toJson(this.inputItem));
            }
            if(this.inputFluid != FluidStackIngredient.EMPTY) {
                pJson.add("input_fluid", this.inputFluid.toJson());
            }
            if(this.outputItem != ItemStackProvider.empty()) {
                pJson.add("output_item", JsonHelper.toJson(this.outputItem));
            }
            if(this.outputFluid != FluidStack.EMPTY) {
                pJson.add("output_fluid", JsonHelper.toJson(this.outputFluid));
            }
            if(this.type == Type.SEALED) {
                pJson.addProperty("duration", this.duration);
                if(this.onSealItem != null) {
                    pJson.add("on_seal", JsonHelper.toJson(this.onSealItem));
                }
                if(this.onUnSealItem != null) {
                    pJson.add("on_unseal", JsonHelper.toJson(this.onUnSealItem));
                }
            }
        }
        if(this.type == Type.INSTANT_FLUID) {
            pJson.add("primary_fluid", this.inputFluid.toJson());
            pJson.add("added_fluid", this.addedFluid.toJson());
            pJson.add("output_fluid", JsonHelper.toJson(this.outputFluid));
        }
    }

    @Override
    public RecipeSerializer<?> getType() {
        return this.type.getSerializerType();
    }

    private enum Type {
        INSTANT(TFCRecipeSerializers.INSTANT_BARREL.get()),
        INSTANT_FLUID(TFCRecipeSerializers.INSTANT_FLUID_BARREL.get()),
        SEALED(TFCRecipeSerializers.SEALED_BARREL.get());

        final RecipeSerializer<?> type;

        Type(RecipeSerializer<?> type) {
            this.type = type;
        }

        public RecipeSerializer<?> getSerializerType() {
            return this.type;
        }
    }
}
