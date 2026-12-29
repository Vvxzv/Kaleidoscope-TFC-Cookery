package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.dries007.tfc.common.capabilities.forge.ForgeRule;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.vvxzv.ktfcc.datagen.JsonHelper;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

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
    public void serializeRecipeData(JsonObject pJson) {
        pJson.add("input", this.input.toJson());
        pJson.add("result", JsonHelper.toJson(this.output));
        if(applyForgingBonus) {
            pJson.addProperty("apply_forging_bonus", true);
        }
        if(this.minTier > -1) {
            pJson.addProperty("tier", this.minTier);
        }
        JsonArray array = new JsonArray();
        for (ForgeRule rule: this.rules) {
            array.add(rule.name().toLowerCase(Locale.ROOT));
        }
        pJson.add("rules", array);
    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.ANVIL.get();
    }
}
