package net.vvxzv.ktfcc.datagen.moddata;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.vvxzv.ktfcc.common.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class EffectBuilder extends DataBuilder {
    private final Ingredient ingredient;
    private final List<Effect> effects = new ArrayList<>();

    public EffectBuilder(ResourceLocation objectId) {
        super(ResourceLocation.fromNamespaceAndPath("ktfcc", objectId.getPath()));
        this.ingredient = Ingredient.of(Utils.getItem(objectId));
    }

    public EffectBuilder addEffect(ResourceLocation effect, int duration) {
        return this.addEffect(effect, duration, 0);
    }

    public EffectBuilder addEffect(ResourceLocation effect, int duration, int amplifier) {
        this.effects.add(new Effect(effect, duration, amplifier));
        return this;
    }
    
    @Override
    public JsonObject serialize() {
        JsonObject object = new JsonObject();
        object.add("ingredient", this.ingredient.toJson());

        JsonArray array = new JsonArray();
        for (Effect effect: this.effects) {
            JsonObject json = new JsonObject();
            json.addProperty("id", effect.effect.toString());
            json.addProperty("duration", effect.duration);
            json.addProperty("amplifier", effect.amplifier);
            array.add(json);
        }
        object.add("effects", array);
        return object;
    }

    private record Effect(ResourceLocation effect, int duration, int amplifier) {

    }
}
