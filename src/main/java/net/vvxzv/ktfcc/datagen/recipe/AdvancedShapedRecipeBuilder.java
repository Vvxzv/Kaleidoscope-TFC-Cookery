package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.dries007.tfc.common.recipes.TFCRecipeSerializers;
import net.dries007.tfc.common.recipes.outputs.ItemStackProvider;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.vvxzv.ktfcc.datagen.JsonHelper;

import java.util.Map;

public class AdvancedShapedRecipeBuilder extends ShapedRecipeBuilder {
    private final ItemStackProvider result;
    private final int row;
    private final int column;

    public AdvancedShapedRecipeBuilder(ItemStackProvider result, int row, int column) {
        super(result.stack().get().getItem(), result.stack().get().getCount());
        this.result = result;
        this.row = row;
        this.column = column;
    }

    @Override
    public void serializeRecipeData(JsonObject pJson) {
        JsonArray jsonarray = new JsonArray();
        for(String s : this.patterns) {
            jsonarray.add(s);
        }
        pJson.add("pattern", jsonarray);

        JsonObject jsonobject = new JsonObject();
        for(Map.Entry<Character, Ingredient> entry : this.key.entrySet()) {
            jsonobject.add(String.valueOf(entry.getKey()), entry.getValue().toJson());
        }
        pJson.add("key", jsonobject);

        pJson.addProperty("input_row", this.row);
        pJson.addProperty("input_column", this.column);

        pJson.add("result", JsonHelper.toJson(this.result));
    }

    @Override
    public RecipeSerializer<?> getType() {
        return TFCRecipeSerializers.ADVANCED_SHAPED_CRAFTING.get();
    }
}
