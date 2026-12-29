package net.vvxzv.ktfcc.common.registry;

import net.dries007.tfc.util.Helpers;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.vvxzv.ktfcc.KaleidoscopeTFCCookery;
import net.vvxzv.ktfcc.common.block.*;

import java.util.Locale;
import java.util.Map;
import java.util.function.Supplier;

@SuppressWarnings("unused")
public class KTCBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, KaleidoscopeTFCCookery.MODID);

    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block){
        return registerBlockWithItem(name, block, new Item.Properties());
    }

    private static <T extends Block> RegistryObject<T> registerBlockWithItem(String name, Supplier<T> block, Item.Properties properties){
        RegistryObject<T> blockObject = BLOCKS.register(name, block);
        KTCItems.ITEMS.register(name, () -> new BlockItem(blockObject.get(), properties));
        return blockObject;
    }

    public static final RegistryObject<Block> PAN = registerBlock("pan", PanBlock::new);

    public static final Map<Tea, RegistryObject<Block>> WILD_TEA_TREES = Helpers.mapOfKeys(
            Tea.class,
            Tea::isHasTree,
            (tea) -> registerBlock(
                    "wild_tea_tree/" + tea.name().toLowerCase(Locale.ROOT),
                    WildTeaTreeBlock::new
            )
    );

    public static final RegistryObject<Block> WILD_MUGWORT = registerBlock("wild_mugwort",  WildMugwortBlock::new);

    public static final Map<Tea, RegistryObject<Block>> TEA_TREES = Helpers.mapOfKeys(
            Tea.class,
            Tea::isHasTree,
            (tea) -> registerBlock(
                    "tea_tree/" + tea.name().toLowerCase(Locale.ROOT),
                    () -> new TeaTreeBlock(
                            KTCItems.TEA_TREE_LEAVES.get(tea),
                            ResourceLocation.fromNamespaceAndPath(
                                    KaleidoscopeTFCCookery.MODID,
                                    "tea_tree/" + tea.name().toLowerCase(Locale.ROOT)
                            )
                    )
            )
    );

    public static final RegistryObject<Block> MUGWORT = registerBlock(
            "mugwort",
            () -> new MugwortBlock(
                    KTCItems.MUGWORT_LEAVES,
                    ResourceLocation.fromNamespaceAndPath(KaleidoscopeTFCCookery.MODID, "mugwort")
            )
    );

    public static final RegistryObject<Block> OIL_POT = registerBlock("oil_pot", OilPotBlock::new);

}
