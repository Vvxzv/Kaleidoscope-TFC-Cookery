package net.vvxzv.ktfcc.client;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModDataComponents;
import com.github.ysbbbbbb.kaleidoscopecookery.item.OilPotItem;
import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.item.ItemProperties;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.vvxzv.ktfcc.KaleidoscopeTFCCookery;
import net.vvxzv.ktfcc.common.registry.KTCBlocks;

@SuppressWarnings("removal")
@EventBusSubscriber(modid = KaleidoscopeTFCCookery.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientEventHandler {

    @SubscribeEvent
    public static void clientSetupEvent(FMLClientSetupEvent event) {
        KTCBlocks.TEA_TREES.forEach((tea, block) -> ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout()));
        KTCBlocks.WILD_TEA_TREES.forEach((tea, block) -> ItemBlockRenderTypes.setRenderLayer(block.get(), RenderType.cutout()));

        ItemBlockRenderTypes.setRenderLayer(KTCBlocks.MUGWORT.get(), RenderType.cutout());
        ItemBlockRenderTypes.setRenderLayer(KTCBlocks.WILD_MUGWORT.get(), RenderType.cutout());


        event.enqueueWork(() -> ItemProperties.register(KTCBlocks.OIL_POT.get().asItem(), OilPotItem.HAS_OIL_PROPERTY, ((pStack, pLevel, pEntity, pSeed) -> pStack.getOrDefault(ModDataComponents.OIL_POT_OIL_COUNT, 0) > 0? 1: 0)));
    }
}
