package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.dries007.tfc.common.component.forge.ForgeRule;
import net.dries007.tfc.common.recipes.AnvilRecipe;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AnvilRecipeBuilder extends RecipeBuilder {
    private final Ingredient input;
    private int minTier = -1;
    private final List<ForgeRule> rules = new ArrayList<>();
    private boolean applyForgingBonus = false;
    private final ItemStackProvider output;

    public AnvilRecipeBuilder(ItemStackProvider output, Ingredient input) {
        this.input = input;
        this.output = output;
    }

    public AnvilRecipeBuilder rule(ForgeRule... rules) {
        this.rules.addAll(Arrays.asList(rules));
        return this;
    }

    public AnvilRecipeBuilder tier(int tier) {
        this.minTier = tier;
        return this;
    }

    public AnvilRecipeBuilder applyForgingBonus() {
        this.applyForgingBonus = true;
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        AnvilRecipe recipe = new AnvilRecipe(this.input, this.minTier, this.rules, this.applyForgingBonus, this.output);
        return AnvilRecipe.CODEC.codec().encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.ANVIL.get();
    }
}
