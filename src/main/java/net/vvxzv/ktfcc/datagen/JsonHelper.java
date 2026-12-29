package net.vvxzv.ktfcc.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.dries007.tfc.common.capabilities.food.FoodData;
import net.dries007.tfc.common.capabilities.food.FoodTrait;
import net.dries007.tfc.common.capabilities.food.Nutrient;
import net.dries007.tfc.common.recipes.ingredients.ItemStackIngredient;
import net.dries007.tfc.common.recipes.outputs.*;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import java.util.Map;

public class JsonHelper {
    public static JsonElement toJson(FluidStack fluidStack) {
        JsonObject o = new JsonObject();
        o.addProperty("fluid", BuiltInRegistries.FLUID.getKey(fluidStack.getFluid()).toString());
        o.addProperty("amount", fluidStack.getAmount());
        if (fluidStack.hasTag()) {
            o.addProperty("nbt", fluidStack.getTag().toString());
        }

        return o;
    }

    public static JsonElement toJson(ItemStack stack) {
        JsonObject object = new JsonObject();
        object.addProperty("item", BuiltInRegistries.ITEM.getKey(stack.getItem()).toString());
        if (stack.getCount() > 1) {
            object.addProperty("count", stack.getCount());
        }
        if (stack.hasTag()) {
            object.addProperty("nbt", stack.getTag().toString());
        }

        return object;
    }

    public static JsonElement toJson(ItemStackProvider itemStackProvider) {
        JsonObject json = new JsonObject();

        ItemStack stack = itemStackProvider.stack().get();

        if (itemStackProvider.modifiers().length > 0) {
            json.add("stack", toJson(stack));

            JsonArray modifiersJson = new JsonArray();
            for (ItemStackModifier modifier : itemStackProvider.modifiers()) {
                modifiersJson.add(toJson(modifier));
            }
            json.add("modifiers", modifiersJson);
        } else {
            JsonObject stackJson = toJson(stack).getAsJsonObject();
            for (Map.Entry<String, JsonElement> entry : stackJson.entrySet()) {
                json.add(entry.getKey(), entry.getValue());
            }
        }

        return json;
    }

    public static JsonElement toJson(ItemStackModifier modifier) {
        JsonObject json = new JsonObject();
        json.addProperty("type", ItemStackModifiers.getId(modifier.serializer()).toString());
        if(modifier instanceof AddHeatModifier addHeatModifier) {
            json.addProperty("temperature", addHeatModifier.temperature());
        }
        if(modifier instanceof AddRemoveTraitModifier addRemoveTraitModifier) {
            json.addProperty("trait", FoodTrait.getId(addRemoveTraitModifier.trait()).toString());
        }
        if(modifier instanceof DyeLeatherModifier dyeLeatherModifier) {
            json.addProperty("color", dyeLeatherModifier.color().getName());
        }
        if(modifier instanceof MealModifier mealModifier) {
            json.add("food", toJson(mealModifier.baseFood()));
            if(!mealModifier.portions().isEmpty()) {
                JsonArray array = new JsonArray();
                for (MealModifier.MealPortion portion: mealModifier.portions()) {
                    array.add(toJson(portion));
                }
                json.add("portions", array);
            }
        }
        return json;
    }

    public static JsonElement toJson(FoodData foodData) {
        JsonObject food = new JsonObject();
        food.addProperty("hunger", foodData.hunger());
        food.addProperty("saturation", foodData.saturation());
        food.addProperty("water", foodData.water());
        food.addProperty("decay_modifier", foodData.decayModifier());

        float[] nutrition = foodData.nutrients();
        for(Nutrient nutrient : Nutrient.VALUES) {
            food.addProperty(nutrient.getSerializedName(), nutrition[nutrient.ordinal()]);
        }
        return food;
    }

    public static JsonElement toJson(MealModifier.MealPortion portion) {
        JsonObject object = new JsonObject();
        if(portion.ingredient() != null) {
            object.add("ingredient", portion.ingredient().toJson());
        }
        object.addProperty("nutrient_modifier", portion.nutrientModifier());
        object.addProperty("saturation_modifier", portion.saturationModifier());
        object.addProperty("water_modifier", portion.waterModifier());
        return object;
    }

    public static JsonElement toJson(ItemStackIngredient ingredient) {
        JsonObject object = new JsonObject();
        object.add("ingredient", ingredient.ingredient().toJson());
        object.addProperty("count", ingredient.count());
        return object;
    }
}
