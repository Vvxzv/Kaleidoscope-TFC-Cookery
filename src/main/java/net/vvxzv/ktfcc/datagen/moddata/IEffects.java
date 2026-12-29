package net.vvxzv.ktfcc.datagen.moddata;

import net.minecraft.resources.ResourceLocation;

public interface IEffects {
    // mincraft
    ResourceLocation absorption = ResourceLocation.parse("absorption");
    ResourceLocation bad_omen = ResourceLocation.parse("bad_omen");
    ResourceLocation blindness = ResourceLocation.parse("blindness");
    ResourceLocation conduit_power = ResourceLocation.parse("conduit_power");
    ResourceLocation darkness = ResourceLocation.parse("darkness");
    ResourceLocation dolphins_grace = ResourceLocation.parse("dolphins_grace");
    ResourceLocation fire_resistance = ResourceLocation.parse("fire_resistance");
    ResourceLocation glowing = ResourceLocation.parse("glowing");
    ResourceLocation haste = ResourceLocation.parse("haste");
    ResourceLocation health_boost = ResourceLocation.parse("health_boost");
    ResourceLocation hero_of_the_village = ResourceLocation.parse("hero_of_the_village");
    ResourceLocation hunger = ResourceLocation.parse("hunger");
    ResourceLocation infested = ResourceLocation.parse("infested");
    ResourceLocation instant_damage = ResourceLocation.parse("instant_damage");
    ResourceLocation instant_health = ResourceLocation.parse("instant_health");
    ResourceLocation invisibility = ResourceLocation.parse("invisibility");
    ResourceLocation jump_boost = ResourceLocation.parse("jump_boost");
    ResourceLocation levitation = ResourceLocation.parse("levitation");
    ResourceLocation luck = ResourceLocation.parse("luck");
    ResourceLocation mining_fatigue = ResourceLocation.parse("mining_fatigue");
    ResourceLocation nausea = ResourceLocation.parse("nausea");
    ResourceLocation night_vision = ResourceLocation.parse("night_vision");
    ResourceLocation oozing = ResourceLocation.parse("oozing");
    ResourceLocation poison = ResourceLocation.parse("poison");
    ResourceLocation raid_omen = ResourceLocation.parse("raid_omen");
    ResourceLocation regeneration = ResourceLocation.parse("regeneration");
    ResourceLocation resistance = ResourceLocation.parse("resistance");
    ResourceLocation saturation = ResourceLocation.parse("saturation");
    ResourceLocation slow_falling = ResourceLocation.parse("slow_falling");
    ResourceLocation slowness = ResourceLocation.parse("slowness");
    ResourceLocation speed = ResourceLocation.parse("speed");
    ResourceLocation strength = ResourceLocation.parse("strength");
    ResourceLocation trial_omen = ResourceLocation.parse("trial_omen");
    ResourceLocation unluck = ResourceLocation.parse("unluck");
    ResourceLocation water_breathing = ResourceLocation.parse("water_breathing");
    ResourceLocation weakness = ResourceLocation.parse("weakness");
    ResourceLocation weaving = ResourceLocation.parse("weaving");
    ResourceLocation wind_charged = ResourceLocation.parse("wind_charged");
    ResourceLocation wither = ResourceLocation.parse("wither");

    // kaleidoscope_cookery
    ResourceLocation flatulence = kcRl("flatulence");
    ResourceLocation hinder = kcRl("hinder");
    ResourceLocation instant_smelting = kcRl("instant_smelting");
    ResourceLocation mustard = kcRl("mustard");
    ResourceLocation preservation = kcRl("preservation");
    ResourceLocation projectile_dodge = kcRl("projectile_dodge");
    ResourceLocation satiated_shield = kcRl("satiated_shield");
    ResourceLocation sulfur = kcRl("sulfur");
    ResourceLocation tundra_strider = kcRl("tundra_strider");
    ResourceLocation vigor = kcRl("vigor");
    ResourceLocation vitality = kcRl("vitality");
    ResourceLocation warmth = kcRl("warmth");

    static ResourceLocation kcRl(String id) {
        return ResourceLocation.fromNamespaceAndPath("kaleidoscope_cookery", id);
    }
}
