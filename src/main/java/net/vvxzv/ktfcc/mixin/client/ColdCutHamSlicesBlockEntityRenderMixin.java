package net.vvxzv.ktfcc.mixin.client;

import com.github.ysbbbbbb.kaleidoscopecookery.block.food.FoodBiteThreeByThreeBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.blockentity.food.ColdCutHamSlicesBlockEntity;
import com.github.ysbbbbbb.kaleidoscopecookery.client.render.block.ColdCutHamSlicesBlockEntityRender;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ColdCutHamSlicesBlockEntityRender.class)
public class ColdCutHamSlicesBlockEntityRenderMixin {

    @Inject(method = "render(Lcom/github/ysbbbbbb/kaleidoscopecookery/blockentity/food/ColdCutHamSlicesBlockEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", at = @At("HEAD"), cancellable = true)
    public void render(ColdCutHamSlicesBlockEntity be, float partialTick, PoseStack poseStack, MultiBufferSource buffer, int packedLight, int packedOverlay, CallbackInfo ci) {
        BlockState blockState = be.getBlockState();
        if(!blockState.getValue(FoodBiteThreeByThreeBlock.PART).isCenter()) {
            ci.cancel();
        }
    }

}
