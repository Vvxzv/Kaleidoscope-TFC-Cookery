package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.crafting.recipe.BambooTrayRecipe;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

public class BambooTrayRecipeBuilder extends RecipeBuilder {
    private final BambooTrayRecipe.Subtype subtype;
    private final ItemStack result;
    private Ingredient ingredient;
    private int duration = 900;

    private BambooTrayRecipeBuilder(BambooTrayRecipe.Subtype subtype, ItemLike item, int count) {
        this.subtype = subtype;
        this.result = new ItemStack(item, count);
    }

    public static BambooTrayRecipeBuilder drying(ItemLike item, int count) {
        return new BambooTrayRecipeBuilder(BambooTrayRecipe.Subtype.DRYING, item, count);
    }

    public static BambooTrayRecipeBuilder wetting(ItemLike item, int count) {
        return new BambooTrayRecipeBuilder(BambooTrayRecipe.Subtype.WETTING, item, count);
    }

    public BambooTrayRecipeBuilder ingredient(ItemLike item) {
        return this.ingredient(Ingredient.of(item));
    }

    public BambooTrayRecipeBuilder ingredient(TagKey<Item> tagKey) {
        return this.ingredient(Ingredient.of(tagKey));
    }

    public BambooTrayRecipeBuilder ingredient(Ingredient ingredient) {
        this.ingredient = ingredient;
        return this;
    }

    public BambooTrayRecipeBuilder duration(int duration) {
        this.duration = duration;
        return this;
    }

    @Override
    public JsonObject serializeRecipeData() {
        BambooTrayRecipe recipe = new BambooTrayRecipe(this.ingredient, this.result, this.subtype, this.duration);
        return BambooTrayRecipe.CODEC.encodeStart(JsonOps.INSTANCE, recipe).getOrThrow().getAsJsonObject();
    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.BAMBOO_TRAY_SERIALIZER.get();
    }
}
