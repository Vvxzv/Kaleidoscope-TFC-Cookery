package net.vvxzv.ktfcc.datagen.moddata;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.vvxzv.ktfcc.common.data.Effect;
import net.vvxzv.ktfcc.common.data.FoodEffect;
import net.vvxzv.ktfcc.common.data.TeaEffect;
import net.vvxzv.ktfcc.common.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class EffectBuilder extends DataBuilder {
    private final Ingredient ingredient;
    private final List<Effect> effects = new ArrayList<>();
    private boolean isFood = false;

    public EffectBuilder(ResourceLocation objectId) {
        super(ResourceLocation.fromNamespaceAndPath("ktfcc", objectId.getPath()));
        this.ingredient = Ingredient.of(Utils.getItem(objectId));
    }

    public EffectBuilder addEffect(ResourceLocation effect, int duration) {
        return this.addEffect(effect, duration, 0);
    }

    public EffectBuilder addEffect(ResourceLocation effect, int duration, int amplifier) {
        this.effects.add(new Effect(BuiltInRegistries.MOB_EFFECT.getHolder(effect).get(), duration, amplifier));
        return this;
    }

    public EffectBuilder food(){
        this.isFood = true;
        return this;
    }

    public EffectBuilder tea(){
        this.isFood = false;
        return this;
    }
    
    @Override
    public JsonObject serialize() {
        if(this.isFood) {
            FoodEffect effect = new FoodEffect(this.ingredient, this.effects);
            return FoodEffect.CODEC.encodeStart(JsonOps.INSTANCE, effect).getOrThrow().getAsJsonObject();
        }
        TeaEffect effect = new TeaEffect(this.ingredient, this.effects);
        return TeaEffect.CODEC.encodeStart(JsonOps.INSTANCE, effect).getOrThrow().getAsJsonObject();
    }
}
