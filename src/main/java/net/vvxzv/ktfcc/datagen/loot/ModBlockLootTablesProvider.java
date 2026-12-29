package net.vvxzv.ktfcc.datagen.loot;

import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.TFCBlockStateProperties;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.AlternativesEntry;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.ExplosionCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.vvxzv.ktfcc.common.block.Tea;
import net.vvxzv.ktfcc.common.registry.KTCBlocks;
import net.vvxzv.ktfcc.common.registry.KTCItems;
import net.vvxzv.ktfcc.common.utils.AllTags;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.stream.Collectors;

public class ModBlockLootTablesProvider extends BlockLootSubProvider {

    public ModBlockLootTablesProvider(HolderLookup.Provider registries) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), registries);
    }

    @Override
    protected void generate() {
        dropSelf(KTCBlocks.PAN.get());

        this.tfcPlantDrop(KTCBlocks.MUGWORT.get());
        this.tfcPlantDrop(KTCBlocks.TEA_TREES.get(Tea.BILUOCHUN).get());
        this.tfcPlantDrop(KTCBlocks.TEA_TREES.get(Tea.OOLONG).get());

        this.tfcWildPlantDrop(
                KTCBlocks.WILD_MUGWORT.get(),
                KTCBlocks.MUGWORT.get(),
                KTCItems.MUGWORT_LEAVES.get()
        );
        this.tfcWildPlantDrop(
                KTCBlocks.WILD_TEA_TREES.get(Tea.BILUOCHUN).get(),
                KTCBlocks.TEA_TREES.get(Tea.BILUOCHUN).get(),
                KTCItems.TEA_TREE_LEAVES.get(Tea.BILUOCHUN).get()
        );
        this.tfcWildPlantDrop(
                KTCBlocks.WILD_TEA_TREES.get(Tea.OOLONG).get(),
                KTCBlocks.TEA_TREES.get(Tea.OOLONG).get(),
                KTCItems.TEA_TREE_LEAVES.get(Tea.OOLONG).get()
        );
    }

    private void tfcPlantDrop(Block block) {
        this.add(
                block,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1.0f))
                                .add(AlternativesEntry.alternatives(
                                        LootItem.lootTableItem(block)
                                                .when(MatchTool.toolMatches(ItemPredicate.Builder.item().of(TFCTags.Items.TOOLS_SHARP))),
                                        LootItem.lootTableItem(Items.STICK)))
                                .when(ExplosionCondition.survivesExplosion())
                        )
        );
    }

    private void tfcWildPlantDrop(Block block, ItemLike plant, ItemLike product) {
        this.add(
                block,
                LootTable.lootTable()
                        .withPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1.0f))
                                .add(LootItem.lootTableItem(plant))
                                .when(ExplosionCondition.survivesExplosion()))
                        .withPool(LootPool.lootPool()
                                .setRolls(ConstantValue.exactly(1.0f))
                                .add(LootItem.lootTableItem(product))
                                .when(LootItemBlockStatePropertyCondition.hasBlockStateProperties(block).setProperties(StatePropertiesPredicate.Builder.properties().hasProperty(TFCBlockStateProperties.MATURE, true))))
        );
    }

    @Override
    protected @NotNull Iterable<Block> getKnownBlocks() {
        return KTCBlocks.BLOCKS.getEntries().stream().map(DeferredHolder::get).collect(Collectors.toList());
    }
}
