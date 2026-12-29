package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.dries007.tfc.client.TFCSounds;
import net.dries007.tfc.common.recipes.*;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.core.Holder;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.crafting.SizedIngredient;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import java.util.Optional;

public class BarrelRecipeBuilder extends RecipeBuilder {
    private final Type type;
    private Optional<SizedIngredient> inputItem = Optional.empty();
    private SizedFluidIngredient inputFluid;
    private SizedFluidIngredient addedFluid;
    private ItemStackProvider outputItem = ItemStackProvider.empty();
    private FluidStack outputFluid = FluidStack.EMPTY;
    private int duration = 9600;
    private RecipeHolder<BarrelRecipe> recipeHolder = null;
    private Holder<SoundEvent> sound = TFCSounds.BARREL_DRIP.holder();

    private BarrelRecipeBuilder(Type type) {
        this.type = type;
    }

    public static BarrelRecipeBuilder instant() {
        return new BarrelRecipeBuilder(Type.INSTANT);
    }

    public static BarrelRecipeBuilder instantFluid(SizedFluidIngredient inputFluid, SizedFluidIngredient addedFluid) {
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
        return this.inputItem(new SizedIngredient(ingredient, count));
    }

    public BarrelRecipeBuilder inputItem(SizedIngredient inputItem) {
        this.inputItem = Optional.of(inputItem);
        return this;
    }

    public BarrelRecipeBuilder inputFluid(SizedFluidIngredient inputFluid) {
        this.inputFluid = inputFluid;
        return this;
    }

    public BarrelRecipeBuilder addedFluid(SizedFluidIngredient addedFluid) {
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

    public BarrelRecipeBuilder sound(Holder<SoundEvent> sound) {
        this.sound = sound;
        return this;
    }

    private void add(RecipeHolder<BarrelRecipe> recipeHolder) {
        this.recipeHolder = recipeHolder;
    }

    @Override
    public JsonObject serializeRecipeData() {
        BarrelRecipe.Builder builder = new BarrelRecipe.Builder(barrelRecipe -> {
            RecipeHolder<BarrelRecipe> holder = new RecipeHolder<>(
                    this.getId(),
                    barrelRecipe
            );
            this.add(holder);
        });
        if(this.type == Type.INSTANT) {
            if(this.inputItem.isPresent()) {
                builder = builder.input(this.inputItem.get());
            }
            builder.input(this.inputFluid).output(this.outputItem).output(this.outputFluid).instant();

            return InstantBarrelRecipe.CODEC.codec().encodeStart(JsonOps.INSTANCE, (InstantBarrelRecipe) this.recipeHolder.value()).getOrThrow().getAsJsonObject();
        }
        if(this.type == Type.SEALED) {
            if(this.inputItem.isPresent()) {
                builder = builder.input(this.inputItem.get());
            }
            builder.input(this.inputFluid).output(this.outputItem).output(this.outputFluid).sealed(this.duration);

            return SealedBarrelRecipe.CODEC.codec().encodeStart(JsonOps.INSTANCE, (SealedBarrelRecipe) this.recipeHolder.value()).getOrThrow().getAsJsonObject();
        }

        if(this.type == Type.INSTANT_FLUID) {
            InstantFluidBarrelRecipe recipe = new InstantFluidBarrelRecipe(this.inputFluid, this.addedFluid, this.outputFluid, this.sound);
            return InstantFluidBarrelRecipe.CODEC.codec().encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
        }

        throw new IllegalArgumentException("Barrel recipe error");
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
