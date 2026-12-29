package net.vvxzv.ktfcc.datagen;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import com.github.ysbbbbbb.kaleidoscopecookery.init.tag.TagCommon;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.plant.Plant;
import net.dries007.tfc.common.component.food.Nutrient;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.TFCItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.vvxzv.ktfcc.KaleidoscopeTFCCookery;
import net.vvxzv.ktfcc.common.block.Tea;
import net.vvxzv.ktfcc.common.registry.KTCItems;
import net.vvxzv.ktfcc.common.utils.AllTags;
import net.vvxzv.ktfcc.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, KaleidoscopeTFCCookery.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider pProvider) {
        this.tag(AllTags.Items.RED_PEPPER)
                .add(ModItems.RED_CHILI.get())
                .add(Utils.getItem("tfc:food/red_bell_pepper"));

        this.tag(TFCTags.Items.MEATS)
                .add(ModItems.RAW_LAMB_CHOPS.get())
                .add(ModItems.COOKED_LAMB_CHOPS.get())
                .add(ModItems.RAW_COW_OFFAL.get())
                .add(ModItems.COOKED_COW_OFFAL.get())
                .add(ModItems.RAW_PORK_BELLY.get())
                .add(ModItems.COOKED_PORK_BELLY.get())
                .add(ModItems.RAW_CUT_SMALL_MEATS.get())
                .add(ModItems.COOKED_CUT_SMALL_MEATS.get())
                .add(ModItems.RAW_MEATBALL.get())
                .add(ModItems.COOKED_MEATBALL.get());

        this.tag(TFCTags.Items.RAW_MEATS)
                .add(ModItems.RAW_LAMB_CHOPS.get())
                .add(ModItems.RAW_COW_OFFAL.get())
                .add(ModItems.RAW_PORK_BELLY.get())
                .add(ModItems.RAW_CUT_SMALL_MEATS.get())
                .add(ModItems.RAW_MEATBALL.get());

        this.tag(TFCTags.Items.COOKED_MEATS)
                .add(ModItems.COOKED_LAMB_CHOPS.get())
                .add(ModItems.COOKED_COW_OFFAL.get())
                .add(ModItems.COOKED_PORK_BELLY.get())
                .add(ModItems.COOKED_CUT_SMALL_MEATS.get())
                .add(ModItems.COOKED_MEATBALL.get());


        this.tag(AllTags.Items.CHICKEN_TYPE)
                .add(Items.CHICKEN)
                .add(TFCItems.FOOD.get(Food.CHICKEN).get())
                .add(TFCItems.FOOD.get(Food.QUAIL).get())
                .add(TFCItems.FOOD.get(Food.PHEASANT).get())
                .add(TFCItems.FOOD.get(Food.GROUSE).get())
                .add(TFCItems.FOOD.get(Food.TURKEY).get())
                .add(TFCItems.FOOD.get(Food.PEAFOWL).get())
                .add(TFCItems.FOOD.get(Food.DUCK).get());

        this.tag(AllTags.Items.COOKED_CHICKEN_TYPE)
                .add(Items.COOKED_CHICKEN)
                .add(TFCItems.FOOD.get(Food.COOKED_CHICKEN).get())
                .add(TFCItems.FOOD.get(Food.COOKED_QUAIL).get())
                .add(TFCItems.FOOD.get(Food.COOKED_PHEASANT).get())
                .add(TFCItems.FOOD.get(Food.COOKED_GROUSE).get())
                .add(TFCItems.FOOD.get(Food.COOKED_TURKEY).get())
                .add(TFCItems.FOOD.get(Food.COOKED_PEAFOWL).get())
                .add(TFCItems.FOOD.get(Food.COOKED_DUCK).get());

        this.tag(AllTags.Items.CHICKEN)
                .add(Items.CHICKEN)
                .add(ModItems.RAW_CUT_SMALL_MEATS.get())
                .add(TFCItems.FOOD.get(Food.CHICKEN).get())
                .add(TFCItems.FOOD.get(Food.QUAIL).get())
                .add(TFCItems.FOOD.get(Food.PHEASANT).get())
                .add(TFCItems.FOOD.get(Food.GROUSE).get())
                .add(TFCItems.FOOD.get(Food.TURKEY).get())
                .add(TFCItems.FOOD.get(Food.PEAFOWL).get())
                .add(TFCItems.FOOD.get(Food.DUCK).get());

        this.tag(TagCommon.VEGETABLES_CHILI_PEPPER)
                .add(Utils.getItem("tfc:food/green_bell_pepper"))
                .add(Utils.getItem("tfc:food/red_bell_pepper"))
                .add(Utils.getItem("tfc:food/yellow_bell_pepper"));

        this.tag(TagCommon.COOKED_EGGS)
                .add(Utils.getItem("tfc:food/cooked_egg"))
                .add(Utils.getItem("tfc:food/boiled_egg"));

        this.tag(AllTags.Items.CANT_PLACE_WHEN_ROTTEN)
                .add(Items.WARPED_FUNGUS)
                .add(Items.CRIMSON_FUNGUS)
                .add(Items.BROWN_MUSHROOM)
                .add(Items.RED_MUSHROOM);

        this.tag(TFCTags.Items.DOUGH)
                .add(ModItems.RAW_DOUGH.get());

        this.tag(AllTags.Items.LOTUS)
                .add(TFCBlocks.PLANTS.get(Plant.LOTUS).get().asItem())
                .add(TFCBlocks.PLANTS.get(Plant.WHITE_WATER_LILY).get().asItem())
                .add(TFCBlocks.PLANTS.get(Plant.PURPLE_WATER_LILY).get().asItem())
                .add(TFCBlocks.PLANTS.get(Plant.YELLOW_WATER_LILY).get().asItem());

        this.tag(AllTags.Items.DISHES)
                .add(
                        KTCItems.DISHES.get(Nutrient.GRAIN).get(),
                        KTCItems.DISHES.get(Nutrient.FRUIT).get(),
                        KTCItems.DISHES.get(Nutrient.VEGETABLES).get(),
                        KTCItems.DISHES.get(Nutrient.PROTEIN).get(),
                        KTCItems.DISHES.get(Nutrient.DAIRY).get()
                );

        this.tag(AllTags.Items.SOUPS)
                .add(
                        TFCItems.SOUPS.get(Nutrient.GRAIN).get(),
                        TFCItems.SOUPS.get(Nutrient.FRUIT).get(),
                        TFCItems.SOUPS.get(Nutrient.VEGETABLES).get(),
                        TFCItems.SOUPS.get(Nutrient.PROTEIN).get(),
                        TFCItems.SOUPS.get(Nutrient.DAIRY).get()
                );

        this.tag(AllTags.Items.POT_INGREDIENT)
                .add(
                        ModItems.CATERPILLAR.get(),
                        ModItems.SASHIMI.get(),
                        ModItems.RAW_LAMB_CHOPS.get(),
                        ModItems.RAW_COW_OFFAL.get(),
                        ModItems.RAW_PORK_BELLY.get(),
                        ModItems.RAW_CUT_SMALL_MEATS.get(),
                        ModItems.RAW_MEATBALL.get()

                )
                .addOptionalTag(TFCTags.Items.USABLE_IN_SOUP);

        this.tag(AllTags.Items.STOCKPOT_INGREDIENT)
                .add(
                        ModItems.CATERPILLAR.get(),
                        ModItems.SASHIMI.get(),
                        ModItems.RAW_LAMB_CHOPS.get(),
                        ModItems.RAW_COW_OFFAL.get(),
                        ModItems.RAW_PORK_BELLY.get(),
                        ModItems.RAW_CUT_SMALL_MEATS.get(),
                        ModItems.RAW_MEATBALL.get()

                )
                .addOptionalTag(TFCTags.Items.USABLE_IN_SOUP);

        this.tag(AllTags.Items.TEA_LEAVES)
                .add(
                        ModItems.DRIED_TEA_LEAVES.get(),
                        KTCItems.TEA_LEAVES.get(Tea.TIEGUANYIN).get(),
                        KTCItems.TEA_LEAVES.get(Tea.OOLONG).get(),
                        KTCItems.TEA_LEAVES.get(Tea.BILUOCHUN).get(),
                        KTCItems.TEA_LEAVES.get(Tea.BLACK).get()
                );

        this.tag(AllTags.Items.MUTTON)
                .add(Items.MUTTON)
                .add(TFCItems.FOOD.get(Food.MUTTON).get())
                .add(TFCItems.FOOD.get(Food.CHEVON).get());

        this.tag(AllTags.Items.COOKED_MUTTON)
                .add(Items.COOKED_MUTTON)
                .add(TFCItems.FOOD.get(Food.COOKED_MUTTON).get())
                .add(TFCItems.FOOD.get(Food.COOKED_CHEVON).get());

        this.tag(AllTags.Items.BEEF)
                .add(Items.BEEF)
                .add(TFCItems.FOOD.get(Food.BEEF).get())
                .add(TFCItems.FOOD.get(Food.BISON).get());

        this.tag(AllTags.Items.COOKED_BEEF)
                .add(Items.COOKED_BEEF)
                .add(TFCItems.FOOD.get(Food.COOKED_BEEF).get())
                .add(TFCItems.FOOD.get(Food.COOKED_BISON).get());

        this.tag(AllTags.Items.PORK)
                .add(Items.PORKCHOP)
                .add(TFCItems.FOOD.get(Food.PORK).get());

        this.tag(AllTags.Items.COOKED_PORK)
                .add(Items.COOKED_PORKCHOP)
                .add(TFCItems.FOOD.get(Food.COOKED_PORK).get());

        this.tag(AllTags.Items.RABBIT)
                .add(Items.RABBIT)
                .add(TFCItems.FOOD.get(Food.RABBIT).get());

        this.tag(TagCommon.GRAIN_RICE)
                .add(TFCItems.FOOD.get(Food.RICE_GRAIN).get());

        this.tag(TagCommon.VEGETABLES_TOMATO)
                .add(TFCItems.FOOD.get(Food.TOMATO).get());

        this.tag(AllTags.Items.GREEN_PEPPER)
                .add(
                        TFCItems.FOOD.get(Food.GREEN_BELL_PEPPER).get(),
                        ModItems.GREEN_CHILI.get()
                );

        this.tag(AllTags.Items.CARROT)
                .add(Items.CARROT)
                .add(TFCItems.FOOD.get(Food.CARROT).get());

        this.tag(AllTags.Items.POTATO)
                .add(Items.POTATO)
                .add(TFCItems.FOOD.get(Food.POTATO).get());

        this.tag(TagCommon.RAW_FISHES)
                .add(TFCItems.FOOD.get(Food.COD).get())
                .add(TFCItems.FOOD.get(Food.TROPICAL_FISH).get())
                .add(TFCItems.FOOD.get(Food.SHELLFISH).get())
                .add(TFCItems.FOOD.get(Food.BLUEGILL).get())
                .add(TFCItems.FOOD.get(Food.CRAPPIE).get())
                .add(TFCItems.FOOD.get(Food.LAKE_TROUT).get())
                .add(TFCItems.FOOD.get(Food.LARGEMOUTH_BASS).get())
                .add(TFCItems.FOOD.get(Food.RAINBOW_TROUT).get())
                .add(TFCItems.FOOD.get(Food.SALMON).get())
                .add(TFCItems.FOOD.get(Food.SMALLMOUTH_BASS).get());

        this.tag(AllTags.Items.KELP)
                .add(Items.KELP)
                .add(TFCBlocks.PLANTS.get(Plant.LAMINARIA).get().asItem())
                .add(TFCBlocks.PLANTS.get(Plant.WINGED_KELP).get().asItem())
                .add(TFCBlocks.PLANTS.get(Plant.LEAFY_KELP).get().asItem());

        this.tag(AllTags.Items.MATURE_PEPPER)
                .add(TFCItems.FOOD.get(Food.YELLOW_BELL_PEPPER).get())
                .add(TFCItems.FOOD.get(Food.RED_BELL_PEPPER).get())
                .add(ModItems.RED_CHILI.get());

        this.tag(AllTags.Items.TROPICAL_FISH)
                .add(Items.TROPICAL_FISH)
                .add(TFCItems.FOOD.get(Food.TROPICAL_FISH).get());

        this.tag(AllTags.Items.COD)
                .add(Items.COD)
                .add(TFCItems.FOOD.get(Food.COD).get());

        this.tag(AllTags.Items.SALMON)
                .add(Items.SALMON)
                .add(TFCItems.FOOD.get(Food.SALMON).get());

        this.tag(AllTags.Items.RED_BERRY)
                .add(Items.SWEET_BERRIES)
                .add(TFCItems.FOOD.get(Food.BUNCHBERRY).get())
                .add(TFCItems.FOOD.get(Food.CLOUDBERRY).get())
                .add(TFCItems.FOOD.get(Food.CRANBERRY).get())
                .add(TFCItems.FOOD.get(Food.RASPBERRY).get())
                .add(TFCItems.FOOD.get(Food.STRAWBERRY).get())
                .add(TFCItems.FOOD.get(Food.WINTERGREEN_BERRY).get());

        this.tag(AllTags.Items.RED_APPLE)
                .add(Items.APPLE)
                .add(TFCItems.FOOD.get(Food.RED_APPLE).get());
    }

    protected IntrinsicTagAppender<Item> tag(String tagResourceLocation) {
        return this.tag(ResourceLocation.parse(tagResourceLocation));
    }

    protected IntrinsicTagAppender<Item> tag(ResourceLocation tagResourceLocation) {
        return this.tag(ItemTags.create(tagResourceLocation));
    }
}
