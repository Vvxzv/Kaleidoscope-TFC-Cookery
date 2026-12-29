package net.vvxzv.ktfcc.mixin.block;

import com.github.ysbbbbbb.kaleidoscopecookery.block.decoration.CandiedSkewerBlock;
import net.dries007.tfc.common.component.food.FoodCapability;
import net.dries007.tfc.common.component.food.IFood;
import net.dries007.tfc.util.Helpers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.neoforged.neoforge.items.ItemHandlerHelper;
import net.vvxzv.ktfcc.common.block.entity.DecayingFoodBlockEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;
import java.util.function.Supplier;

@Mixin(CandiedSkewerBlock.class)
public abstract class CandiedSkewerBlockMixin extends HorizontalDirectionalBlock implements EntityBlock {

    @Final
    @Shadow
    private IntegerProperty countProperty;

    @Final
    @Shadow
    private int maxCount;

    protected CandiedSkewerBlockMixin(Properties pProperties) {
        super(pProperties);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NotNull BlockPos pPos, @NotNull BlockState pState) {
        return new DecayingFoodBlockEntity(pPos, pState);
    }

    @Shadow
    public abstract Supplier<Item> getItem();

    @Inject(method = "useItemOn", at = @At("HEAD"), cancellable = true)
    private void useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hit, CallbackInfoReturnable<ItemInteractionResult> cir) {
        if (hand != InteractionHand.MAIN_HAND) {
            cir.setReturnValue(ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION);
        } else {
            ItemStack held = player.getItemInHand(hand);
            if (held.is(this.getItem().get())) {
                int count = state.getValue(this.countProperty);
                if (count >= this.maxCount) {
                    cir.setReturnValue(ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION);
                } else {
                    if(level.getBlockEntity(pos) instanceof DecayingFoodBlockEntity decaying) {
                        ItemStack blockStack = decaying.getStack();
                        IFood blockFood = FoodCapability.get(blockStack);
                        IFood food = FoodCapability.get(held);
                        if(blockFood != null && food != null) {
                            ItemStack returnItem = blockFood.getCreationDate() > food.getCreationDate()? held: blockStack;
                            decaying.setStack(ItemStack.EMPTY);
                            level.setBlockAndUpdate(pos, state.setValue(this.countProperty, count + 1));
                            decaying.setStack(returnItem);
                            if (!player.isCreative()) {
                                held.shrink(1);
                            }
                        }
                    }

                    level.playSound(player, pos, this.soundType.getPlaceSound(), SoundSource.BLOCKS, 1.0F, 1.0F);
                    cir.setReturnValue(ItemInteractionResult.SUCCESS);
                }
            } else {
                if(level.getBlockEntity(pos) instanceof DecayingFoodBlockEntity decaying) {
                    ItemStack blockStack = decaying.getStack().copy();
                    if (held.isEmpty()) {
                        ItemHandlerHelper.giveItemToPlayer(player, blockStack);
                    } else {
                        Block.popResourceFromFace(level, pos, Direction.UP, blockStack);
                    }

                    int count = state.getValue(this.countProperty);
                    if (count <= 1) {
                        decaying.setStack(ItemStack.EMPTY);
                        level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                    } else {
                        decaying.setStack(ItemStack.EMPTY);
                        level.setBlockAndUpdate(pos, state.setValue(this.countProperty, count - 1));
                        decaying.setStack(blockStack);
                    }
                }

                level.playSound(player, pos, this.soundType.getBreakSound(), SoundSource.BLOCKS, 1.0F, 1.0F);
                cir.setReturnValue(ItemInteractionResult.SUCCESS);
            }
        }
    }

    @Inject(method = "getDrops", at = @At("RETURN"), cancellable = true)
    private void getDrops(BlockState state, LootParams.Builder params, CallbackInfoReturnable<List<ItemStack>> cir) {
        cir.setReturnValue(List.of());
    }

    @Override
    public void setPlacedBy(@NotNull Level level, @NotNull BlockPos pos, @NotNull BlockState state, @Nullable LivingEntity entity, @NotNull ItemStack stack) {
        super.setPlacedBy(level, pos, state, entity, stack);
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof DecayingFoodBlockEntity decaying) {
            decaying.setStack(stack);
        }
    }

    @Override
    public boolean onDestroyedByPlayer(@NotNull BlockState state, Level level, @NotNull BlockPos pos, @NotNull Player player, boolean willHarvest, @NotNull FluidState fluid) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof DecayingFoodBlockEntity decaying) {
            if (player.isCreative()) {
                decaying.setStack(ItemStack.EMPTY);
            }
        }

        return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
    }

    @Override
    public void onRemove(@NotNull BlockState state, Level level, @NotNull BlockPos pos, @NotNull BlockState newState, boolean isMoving) {
        BlockEntity entity = level.getBlockEntity(pos);
        if (entity instanceof DecayingFoodBlockEntity decaying) {
            if (!Helpers.isBlock(state, newState.getBlock())) {
                int count = state.getValue(this.countProperty);
                ItemStack stack = decaying.getStack();
                stack.setCount(count);
                Helpers.spawnItem(level, pos, stack);
            }
        }

        super.onRemove(state, level, pos, newState, isMoving);
    }
}
