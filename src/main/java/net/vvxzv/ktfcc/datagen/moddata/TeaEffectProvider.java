package net.vvxzv.ktfcc.datagen.moddata;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

public class TeaEffectProvider extends ModDataProvider {
    public TeaEffectProvider(PackOutput pOutput) {
        super(pOutput, DataType.TEA_EFFECT);
    }

    @Override
    protected void buildData(Consumer<FinishedData> pWriter) {
        teaEffect("kaleidoscope_cookery:barley_tea")
            .addEffect(IEffects.speed, 2400)
            .build(pWriter);

        teaEffect("kaleidoscope_cookery:tieguanyin")
                .addEffect(IEffects.resistance, 2400)
                .build(pWriter);

        teaEffect("kaleidoscope_cookery:biluochun")
                .addEffect(IEffects.projectile_dodge, 2400)
                .build(pWriter);

        teaEffect("kaleidoscope_cookery:oolong")
                .addEffect(IEffects.slow_falling, 2400)
                .addEffect(IEffects.jump_boost, 2400, 1)
                .build(pWriter);

        teaEffect("kaleidoscope_cookery:sakura_fubuki")
                .addEffect(IEffects.hinder, 2400)
                .build(pWriter);

        teaEffect("kaleidoscope_cookery:flower_tea")
                .addEffect(IEffects.regeneration, 400)
                .build(pWriter);

        teaEffect("kaleidoscope_cookery:butter_tea")
                .addEffect(IEffects.projectile_dodge, 2400)
                .build(pWriter);
    }

    public EffectBuilder teaEffect(String objectId) {
        return this.teaEffect(ResourceLocation.parse(objectId));
    }

    public EffectBuilder teaEffect(ResourceLocation objectId) {
        return new EffectBuilder(objectId).tea();
    }
}
