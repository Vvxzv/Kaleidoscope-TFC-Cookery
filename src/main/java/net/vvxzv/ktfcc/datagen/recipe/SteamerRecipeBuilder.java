package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModRecipes;
import com.google.gson.JsonObject;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Objects;

public class SteamerRecipeBuilder extends RecipeBuilder {
    private Ingredient ingredient;
    private final ItemStack result;
    private int cookTick = 0;

    public SteamerRecipeBuilder(ItemLike result, int count) {
        this.result = new ItemStack(result, count);
    }

    public SteamerRecipeBuilder ingredient(ItemLike item) {
        return this.ingredient(Ingredient.of(item));
    }

    public SteamerRecipeBuilder ingredient(TagKey<Item> tag) {
        return this.ingredient(Ingredient.of(tag));
    }

    public SteamerRecipeBuilder ingredient(Ingredient ingredient) {
        this.ingredient = ingredient;
        return this;
    }

    public SteamerRecipeBuilder cookTick(int cookTick) {
        this.cookTick = cookTick;
        return this;
    }

    @Override
    public void serializeRecipeData(JsonObject json) {
        json.add("ingredient", this.ingredient.toJson());
        JsonObject itemJson = new JsonObject();
        itemJson.addProperty("item", Objects.requireNonNull(ForgeRegistries.ITEMS.getKey(this.result.getItem())).toString());
        if (this.result.getCount() > 1) {
            itemJson.addProperty("count", this.result.getCount());
        }

        json.add("result", itemJson);
        if(this.cookTick > 0) {
            json.addProperty("cook_tick", this.cookTick);
        }

    }

    @Override
    public RecipeSerializer<?> getType() {
        return ModRecipes.STEAMER_SERIALIZER.get();
    }
}
