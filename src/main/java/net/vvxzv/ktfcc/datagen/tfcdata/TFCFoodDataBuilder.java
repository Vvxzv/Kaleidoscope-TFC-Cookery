package net.vvxzv.ktfcc.datagen.tfcdata;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class TFCFoodDataBuilder extends TFCDataBuilder {
    private int hunger = 4;
    private float saturation = 0;
    private float water = 0;
    private float decayModifier = -1;
    private final Map<String, Float> nutrients = new HashMap<>();
    private boolean edible = true;

    public TFCFoodDataBuilder(ResourceLocation id, Ingredient ingredient) {
        super(id, ingredient);
    }

    public TFCFoodDataBuilder hunger(int hunger) {
        this.hunger = hunger;
        return this;
    }

    public TFCFoodDataBuilder saturation(float saturation) {
        this.saturation = saturation;
        return this;
    }

    public TFCFoodDataBuilder water(float water) {
        this.water = water;
        return this;
    }

    public TFCFoodDataBuilder decayModifier(float decayModifier) {
        this.decayModifier = decayModifier;
        return this;
    }

    public TFCFoodDataBuilder nutrients(float grain, float fruit, float vegetables, float protein, float dairy) {
        if(grain > 0) {
            this.nutrients.put("grain", grain);
        }
        if(fruit > 0) {
            this.nutrients.put("fruit", fruit);
        }
        if(vegetables > 0) {
            this.nutrients.put("vegetables", vegetables);
        }
        if(protein > 0) {
            this.nutrients.put("protein", protein);
        }
        if(dairy > 0) {
            this.nutrients.put("dairy", dairy);
        }
        return this;
    }

    public TFCFoodDataBuilder edible(boolean edible) {
        this.edible = edible;
        return this;
    }

    public void build(Consumer<FinishedTFCData> pWriter) {
        pWriter.accept(this);
    }

    @Override
    public void serializeData(JsonObject pJson) {
        if(!this.nutrients.isEmpty()) {
            this.nutrients.forEach(pJson::addProperty);
        }

        if(this.hunger > 0) {
            pJson.addProperty("hunger", this.hunger);
        }

        if(this.saturation > 0) {
            pJson.addProperty("saturation", this.saturation);
        }

        if(this.water > 0) {
            pJson.addProperty("water", this.water);
        }

        if(this.decayModifier >= 0) {
            pJson.addProperty("decay_modifier", this.decayModifier);
        }

        if(!this.edible) {
            pJson.addProperty("edible", false);
        }
    }
}
