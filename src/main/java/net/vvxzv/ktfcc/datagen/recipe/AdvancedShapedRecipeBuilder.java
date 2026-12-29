package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.dries007.tfc.common.recipes.AdvancedShapedRecipe;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.dries007.tfc.common.recipes.outputs.ItemStackModifier;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipePattern;

import java.util.Optional;

public class AdvancedShapedRecipeBuilder extends ShapedRecipeBuilder {
    private final ItemStackProvider result;
    private final int row;
    private final int column;
    private Optional<ItemStackProvider> remainder = Optional.empty();

    public AdvancedShapedRecipeBuilder(ItemStackProvider result, int row, int column) {
        super(result.stack().getItem(), result.stack().getCount());
        this.result = result;
        this.row = row;
        this.column = column;
    }

    public AdvancedShapedRecipeBuilder remainder(ItemStackModifier... modifiers) {
        return this.remainder(ItemStackProvider.of(modifiers));
    }

    public AdvancedShapedRecipeBuilder remainder(ItemStackProvider itemStackProvider) {
        this.remainder = Optional.of(itemStackProvider);
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        AdvancedShapedRecipe recipe = new AdvancedShapedRecipe(ShapedRecipePattern.of(this.key, this.patterns), true, this.result, this.remainder, this.row, this.column);
        return AdvancedShapedRecipe.CODEC.codec().encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.ADVANCED_SHAPED_CRAFTING.get();
    }
}
