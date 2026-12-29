package net.vvxzv.ktfcc.datagen;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModBlocks;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import net.dries007.tfc.common.TFCTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.vvxzv.ktfcc.KaleidoscopeTFCCookery;
import net.vvxzv.ktfcc.common.utils.AllTags;
import net.vvxzv.ktfcc.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, KaleidoscopeTFCCookery.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider pProvider) {
        this.tag(AllTags.Blocks.HEAT_SOURCE)
                .add(Blocks.LAVA);

        this.tag(AllTags.Blocks.PLANT_DROPS_EXTRA_STRAW)
                .add(Utils.getBlock("tfc:plant/bluegrass"))
                .add(Utils.getBlock("tfc:plant/bromegrass"))
                .add(Utils.getBlock("tfc:plant/fountain_grass"))
                .add(Utils.getBlock("tfc:plant/ryegrass"))
                .add(Utils.getBlock("tfc:plant/scutch_grass"))
                .add(Utils.getBlock("tfc:plant/timothy_grass"))
                .add(Utils.getBlock("tfc:plant/raddia_grass"))
                .add(Utils.getBlock("tfc:plant/tall_fescue_grass"))
                .add(Utils.getBlock("tfc:plant/switchgrass"))
                .add(Utils.getBlock("tfc:plant/beachgrass"))
                .add(Utils.getBlock("tfc:plant/orchard_grass"))
                .add(Utils.getBlock("tfc:plant/pampas_grass"));

        this.tag(TFCTags.Blocks.CHARCOAL_FORGE_INVISIBLE)
                .add(ModBlocks.SHAWARMA_SPIT.get());
    }

    protected IntrinsicTagAppender<Block> tag(String tagResourceLocation) {
        return this.tag(ResourceLocation.parse(tagResourceLocation));
    }

    protected IntrinsicTagAppender<Block> tag(ResourceLocation tagResourceLocation) {
        return this.tag(BlockTags.create(tagResourceLocation));
    }
}
