package net.vvxzv.ktfcc.common.data;

import net.minecraft.world.effect.MobEffect;

public record Effect(MobEffect effect, int duration, int amplifier) {

}