package net.vvxzv.ktfcc.datagen.loot;

import com.github.ysbbbbbb.kaleidoscopecookery.block.food.FoodBiteBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.init.tag.TagMod;
import com.github.ysbbbbbb.kaleidoscopecookery.loot.AdvanceBlockMatchTool;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.TFCBlockStateProperties;
import net.minecraft.advancements.critereon.ItemPredicate;
import net.minecraft.advancements.critereon.StatePropertiesPredicate;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.predicates.LootItemBlockStatePropertyCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.predicates.MatchTool;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;
import net.neoforged.neoforge.common.loot.AddTableLootModifier;
import net.neoforged.neoforge.common.loot.LootTableIdCondition;
import net.vvxzv.ktfcc.KaleidoscopeTFCCookery;
import net.vvxzv.ktfcc.common.loot.conditions.BlockTagLootCondition;
import net.vvxzv.ktfcc.common.loot.modifiers.AddItemModifier;
import net.vvxzv.ktfcc.common.loot.modifiers.CompositeModifier;
import net.vvxzv.ktfcc.common.loot.modifiers.RemoveItemsModifier;
import net.vvxzv.ktfcc.common.utils.AllTags;
import net.vvxzv.ktfcc.common.utils.Utils;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class LootModifierProvider extends GlobalLootModifierProvider {
    public LootModifierProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, KaleidoscopeTFCCookery.MODID);
    }

    @Override
    protected void start() {
        List<String> lootNames = List.of(
                "kaleidoscope_cookery:dark_cuisine",
                "kaleidoscope_cookery:suspicious_stir_fry",
                "kaleidoscope_cookery:slime_ball_meal",
                "kaleidoscope_cookery:fondant_pie",
                "kaleidoscope_cookery:dongpo_pork",
                "kaleidoscope_cookery:fondant_spider_eye",
                "kaleidoscope_cookery:chorus_fried_egg",
                "kaleidoscope_cookery:golden_salad",
                "kaleidoscope_cookery:spicy_chicken",
                "kaleidoscope_cookery:pan_seared_knight_steak",
                "kaleidoscope_cookery:stargazy_pie",
                "kaleidoscope_cookery:sweet_and_sour_ender_pearls",
                "kaleidoscope_cookery:crystal_lamb_chop",
                "kaleidoscope_cookery:blaze_lamb_chop",
                "kaleidoscope_cookery:frost_lamb_chop",
                "kaleidoscope_cookery:nether_style_sashimi",
                "kaleidoscope_cookery:end_style_sashimi",
                "kaleidoscope_cookery:desert_style_sashimi",
                "kaleidoscope_cookery:tundra_style_sashimi",
                "kaleidoscope_cookery:cold_style_sashimi",
                "kaleidoscope_cookery:shengjian_mantou",
                "kaleidoscope_cookery:candied_potato",
                "kaleidoscope_cookery:dough_drop_soup",
                "kaleidoscope_cookery:stuffed_tiger_skin_pepper",
                "kaleidoscope_cookery:spicy_rabbit_head",
                "kaleidoscope_cookery:four_joy_meatball_soup",
                "kaleidoscope_cookery:numbing_spicy_chicken",
                "kaleidoscope_cookery:fried_caterpillar",
                "kaleidoscope_cookery:fried_spring_roll",
                "kaleidoscope_cookery:spicy_blood_stew",
                "kaleidoscope_cookery:braised_pork_ribs",
                "kaleidoscope_cookery:cold_roasted_meat",
                "kaleidoscope_cookery:oil_splashed_fish",
                "kaleidoscope_cookery:cold_cut_ham_slices",
                "kaleidoscope_cookery:brown_mushroom_pot_soup",
                "kaleidoscope_cookery:red_mushroom_pot_soup",
                "kaleidoscope_cookery:warped_fungus_pot_soup",
                "kaleidoscope_cookery:crimson_fungus_pot_soup",
                "kaleidoscope_cookery:buddha_jumps_over_the_wall",
                "kaleidoscope_cookery:clay_pot_milk_tea"
        );

        for (String name: lootNames) {
            removeDropSelf(ResourceLocation.parse(name));
        }

        List<String> pots = List.of(
                "kaleidoscope_cookery:brown_mushroom_pot_soup",
                "kaleidoscope_cookery:red_mushroom_pot_soup",
                "kaleidoscope_cookery:warped_fungus_pot_soup",
                "kaleidoscope_cookery:crimson_fungus_pot_soup",
                "kaleidoscope_cookery:buddha_jumps_over_the_wall"
        );

        for (String name: pots) {
            modifyPot(ResourceLocation.parse(name));
        }

        this.add(
                "cabbage",
                new AddItemModifier(
                        new LootItemCondition[]{
                                LootTableIdCondition.builder(
                                        ResourceLocation.fromNamespaceAndPath("tfc", "blocks/crop/cabbage")
                                ).build(),
                                LootItemBlockStatePropertyCondition.hasBlockStateProperties(Utils.getBlock("tfc:crop/cabbage"))
                                        .setProperties(StatePropertiesPredicate.Builder.properties()
                                                .hasProperty(TFCBlockStateProperties.AGE_5, 5)).build(),
                                LootItemRandomChanceCondition.randomChance(0.3f).build()
                        },
                        Utils.getItem("kaleidoscope_cookery:caterpillar"), 1
                )
        );

        this.add(
                "pig",
                new AddTableLootModifier(
                        new LootItemCondition[]{
                                LootTableIdCondition.builder(ResourceLocation.parse("tfc:entities/pig")).build()
                        },
                        ResourceKey.create(Registries.LOOT_TABLE, ResourceLocation.parse("kaleidoscope_cookery:pig"))
                )
        );

        this.add(
                "straw",
                new AddItemModifier(
                        new LootItemCondition[]{
                                new BlockTagLootCondition(AllTags.Blocks.PLANT_DROPS_EXTRA_STRAW),
                                new AdvanceBlockMatchTool(
                                        EquipmentSlot.HEAD,
                                        ItemPredicate.Builder.item().of(TagMod.STRAW_HAT).build()
                                ),
                                MatchTool.toolMatches(ItemPredicate.Builder.item().of(TFCTags.Items.TOOLS_SHARP)).build()
                        },
                        Utils.getItem("tfc:straw"), 1
                )
        );
    }

    private void removeDropSelf(ResourceLocation blockId) {
        this.add(
                blockId.getPath(),
                new RemoveItemsModifier(
                        new LootItemCondition[]{
                                LootTableIdCondition.builder(
                                        ResourceLocation.fromNamespaceAndPath(blockId.getNamespace(), "blocks/"+blockId.getPath())
                                ).build()
                        },
                        List.of(Utils.getItem(blockId))
                )
        );
    }

    private void modifyPot(ResourceLocation blockId) {
        Block block = Utils.getBlock(blockId);
        if(block instanceof FoodBiteBlock foodBiteBlock) {
            this.add(
                    blockId.getPath(),
                    new CompositeModifier(List.of(
                            new RemoveItemsModifier(
                                    new LootItemCondition[]{
                                            LootTableIdCondition.builder(
                                                    ResourceLocation.fromNamespaceAndPath(blockId.getNamespace(), "blocks/"+blockId.getPath())
                                            ).build()
                                    },
                                    List.of(Utils.getItem(blockId), Items.FLOWER_POT)
                            ),
                            new AddItemModifier(
                                    new LootItemCondition[]{
                                            LootTableIdCondition.builder(
                                                    ResourceLocation.fromNamespaceAndPath(blockId.getNamespace(), "blocks/"+blockId.getPath())
                                            ).build(),
                                            LootItemBlockStatePropertyCondition.hasBlockStateProperties(block)
                                                    .setProperties(StatePropertiesPredicate.Builder.properties()
                                                            .hasProperty(foodBiteBlock.getBites(), 0)).invert().build()
                                    },
                                    Utils.getItem("tfc:ceramic/vessel"), 1
                            )
                    ))
            );
        }
    }
}
