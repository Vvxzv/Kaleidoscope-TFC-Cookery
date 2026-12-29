package net.vvxzv.ktfcc.common.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.effect.MobEffect;

public record Effect(Holder<MobEffect> effect, int duration, int amplifier) {
    public static final Codec<Effect> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            MobEffect.CODEC.fieldOf("id").forGetter(c -> c.effect),
            Codec.INT.fieldOf("duration").forGetter(c -> c.duration),
            Codec.INT.fieldOf("amplifier").forGetter(c -> c.amplifier)
    ).apply(instance, Effect::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, Effect> STREAM_CODEC = StreamCodec.composite(
            MobEffect.STREAM_CODEC, c -> c.effect,
            StreamCodec.of(RegistryFriendlyByteBuf::writeInt, RegistryFriendlyByteBuf::readInt), c -> c.duration,
            StreamCodec.of(RegistryFriendlyByteBuf::writeInt, RegistryFriendlyByteBuf::readInt), c -> c.amplifier,
            Effect::new
    );
}