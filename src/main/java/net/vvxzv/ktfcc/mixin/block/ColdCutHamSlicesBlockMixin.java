package net.vvxzv.ktfcc.mixin.block;

import com.github.ysbbbbbb.kaleidoscopecookery.block.food.ColdCutHamSlicesBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.blockentity.food.ColdCutHamSlicesBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ColdCutHamSlicesBlock.class)
public class ColdCutHamSlicesBlockMixin {

    @Inject(method = "newBlockEntity", at = @At("HEAD"), cancellable = true)
    private void newBlockEntity(BlockPos pos, BlockState state, CallbackInfoReturnable<BlockEntity> cir) {
        cir.setReturnValue(new ColdCutHamSlicesBlockEntity(pos, state));
    }
}
