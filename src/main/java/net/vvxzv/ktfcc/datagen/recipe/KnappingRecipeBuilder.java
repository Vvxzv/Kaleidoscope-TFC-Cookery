package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.ItemLike;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KnappingRecipeBuilder extends RecipeBuilder {
    private Type type = Type.CLAY;
    private final List<String> patterns = new ArrayList<>();
    private final ItemLike result;
    private final int count;

    public KnappingRecipeBuilder(ItemLike result, int count) {
        this.result = result;
        this.count = count;
    }

    public KnappingRecipeBuilder type(Type type) {
        this.type = type;
        return this;
    }

    public KnappingRecipeBuilder patterns(String... patterns) {
        this.patterns.addAll(Arrays.asList(patterns));
        return this;
    }

    @Override
    public void serializeRecipeData(JsonObject pJson) {
        JsonArray jsonarray = new JsonArray();
        for(String s : this.patterns) {
            jsonarray.add(s);
        }
        pJson.add("pattern", jsonarray);

        JsonObject result = new JsonObject();
        result.addProperty("item", BuiltInRegistries.ITEM.getKey(this.result.asItem()).toString());
        if (this.count > 1) {
            result.addProperty("count", this.count);
        }
        pJson.add("result", result);

        pJson.addProperty("knapping_type", this.type.knappingType);

    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.KNAPPING.get();
    }

    public enum Type {
        CLAY("tfc:clay");

        private final String knappingType;

        Type(String knappingType) {
            this.knappingType = knappingType;
        }

        public String getKnappingType() {
            return this.knappingType;
        }
    }
}
