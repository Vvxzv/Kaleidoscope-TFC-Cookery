package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonObject;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.minecraft.world.item.crafting.RecipeSerializer;

public class DamageInputRecipeBuilder extends RecipeBuilder {
    private final Type type;
    private final RecipeBuilder builder;

    public DamageInputRecipeBuilder(ShapelessRecipeBuilder builder) {
        this.type = Type.SHAPELESS;
        this.builder = builder;
    }

    public DamageInputRecipeBuilder(ShapedRecipeBuilder builder) {
        this.type = Type.SHAPED;
        this.builder = builder;
    }


    @Override
    public void serializeRecipeData(JsonObject pJson) {
        JsonObject recipe = this.builder.serializeRecipe();
        pJson.add("recipe", recipe);
    }

    @Override
    public RecipeSerializer<?> getType() {
        return type == Type.SHAPELESS? TFCRecipeSerializers.DAMAGE_INPUTS_SHAPELESS_CRAFTING.get(): TFCRecipeSerializers.DAMAGE_INPUT_SHAPED_CRAFTING.get();
    }

    public enum Type {
        SHAPED,
        SHAPELESS
    }
}
