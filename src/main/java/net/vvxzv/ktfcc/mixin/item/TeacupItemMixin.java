package net.vvxzv.ktfcc.mixin.item;

import com.github.ysbbbbbb.kaleidoscopecookery.item.TeacupItem;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.alchemy.PotionContents;
import net.minecraft.world.level.Level;
import net.vvxzv.ktfcc.Config;
import net.vvxzv.ktfcc.common.data.Effect;
import net.vvxzv.ktfcc.common.data.TeaEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(TeacupItem.class)
public class TeacupItemMixin {

    @Inject(method = "finishUsingItem", at = @At("HEAD"))
    private void addFoodData(ItemStack stack, Level level, LivingEntity entity, CallbackInfoReturnable<ItemStack> cir) {
        entity.eat(level, new ItemStack(stack.getItem()));
    }

    @Redirect(method = "finishUsingItem", at = @At(value = "INVOKE", target = "Lcom/github/ysbbbbbb/kaleidoscopecookery/item/TeacupItem;addTeaEffect(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;)V"))
    private void addEffect(TeacupItem instance, Level level, LivingEntity entity) {
        TeaEffect tea = TeaEffect.get(new ItemStack(instance));
        if(tea != null) {
            List<Effect> effects = tea.getEffects();
            for (Effect effect: effects) {
                entity.addEffect(new MobEffectInstance(effect.effect(), effect.duration(), effect.amplifier()));
            }
        }
    }

    @Unique
    private static boolean hasTooltip(){
        return Config.foodTooltips;
    }

    @Redirect(method = "appendHoverText", at = @At(value = "INVOKE", target = "Ljava/util/List;add(Ljava/lang/Object;)Z", ordinal = 0))
    private boolean text(List<Object> instance, Object e) {
        if(hasTooltip()) {
            return instance.add(e);
        }
        return false;
    }

    @Redirect(method = "appendHoverText", at = @At(value = "INVOKE", target = "Ljava/util/List;isEmpty()Z"))
    private boolean removeEffectText(List<Object> instance) {
        return true;
    }

    @Inject(method = "appendHoverText", at = @At("TAIL"))
    private void addTooltip(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag tooltipFlag, CallbackInfo ci) {
        TeaEffect tea = TeaEffect.get(stack);
        if(tea != null) {
            List<Effect> effects = tea.getEffects();
            List<MobEffectInstance> mobEffectInstances = new ArrayList<>();
            for (Effect effect: effects) {
                mobEffectInstances.add(new MobEffectInstance(effect.effect(), effect.duration(), effect.amplifier()));
            }
            if(!effects.isEmpty()) {
                tooltip.add(CommonComponents.space());
                PotionContents.addPotionTooltip(mobEffectInstances, tooltip::add, 1.0F, context.tickRate());
            }
        }
    }
}
