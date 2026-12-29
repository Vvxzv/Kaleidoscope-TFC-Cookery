package net.vvxzv.ktfcc.datagen;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import com.github.ysbbbbbb.kaleidoscopecookery.init.tag.TagCommon;
import com.github.ysbbbbbb.kaleidoscopecookery.init.tag.TagMod;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.plant.Plant;
import net.dries007.tfc.common.capabilities.food.Nutrient;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.TFCItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.IntrinsicHolderTagsProvider;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.vvxzv.ktfcc.KaleidoscopeTFCCookery;
import net.vvxzv.ktfcc.common.block.Tea;
import net.vvxzv.ktfcc.common.registry.KTCItems;
import net.vvxzv.ktfcc.common.utils.AllTags;
import net.vvxzv.ktfcc.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {

    public ModItemTagsProvider(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider, CompletableFuture<TagLookup<Block>> pBlockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, KaleidoscopeTFCCookery.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider pProvider) {
        List<String> raw_meats = List.of(
                "tfc:food/beef",
                "tfc:food/pork",
                "tfc:food/chicken",
                "tfc:food/quail",
                "tfc:food/mutton",
                "tfc:food/bear",
                "tfc:food/horse_meat",
                "tfc:food/pheasant",
                "tfc:food/grouse",
                "tfc:food/turkey",
                "tfc:food/peafowl",
                "tfc:food/venison",
                "tfc:food/wolf",
                "tfc:food/rabbit",
                "tfc:food/fox",
                "tfc:food/hyena",
                "tfc:food/duck",
                "tfc:food/chevon",
                "tfc:food/gran_feline",
                "tfc:food/turtle",
                "tfc:food/camelidae",
                "tfc:food/frog_legs",
                "tfc:food/cod",
                "tfc:food/tropical_fish",
                "tfc:food/calamari",
                "tfc:food/shellfish",
                "tfc:food/bluegill",
                "tfc:food/crappie",
                "tfc:food/lake_trout",
                "tfc:food/largemouth_bass",
                "tfc:food/rainbow_trout",
                "tfc:food/salmon",
                "tfc:food/smallmouth_bass"
        );
        IntrinsicTagAppender<Item> rawMeatTag = this.tag(TagCommon.RAW_MEATS);
        for (String r: raw_meats) {
            rawMeatTag.add(Utils.getItem(r));
        }

        List<String> vegetables = List.of(
                "tfc:food/beet",
                "tfc:food/cabbage",
                "tfc:food/carrot",
                "tfc:food/garlic",
                "tfc:food/green_bean",
                "tfc:food/green_bell_pepper",
                "tfc:food/onion",
                "tfc:food/potato",
                "tfc:food/red_bell_pepper",
                "tfc:food/soybean",
                "tfc:food/squash",
                "tfc:food/tomato",
                "tfc:food/yellow_bell_pepper",
                "tfc:food/fresh_seaweed"
        );
        IntrinsicTagAppender<Item> vegetableTag = this.tag(TagCommon.VEGETABLES);
        for (String v: vegetables) {
            vegetableTag.add(Utils.getItem(v));
        }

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

        this.tag(AllTags.TFCItems.RAW_MEATS)
                .add(
                        ModItems.RAW_LAMB_CHOPS.get(),
                        ModItems.RAW_COW_OFFAL.get(),
                        ModItems.RAW_PORK_BELLY.get(),
                        ModItems.RAW_CUT_SMALL_MEATS.get(),
                        ModItems.RAW_MEATBALL.get()
                );

        this.tag(AllTags.TFCItems.COOKED_MEATS)
                .add(
                        ModItems.COOKED_LAMB_CHOPS.get(),
                        ModItems.COOKED_COW_OFFAL.get(),
                        ModItems.COOKED_PORK_BELLY.get(),
                        ModItems.COOKED_CUT_SMALL_MEATS.get(),
                        ModItems.COOKED_MEATBALL.get()
                );

        this.tag(TagMod.BUCKET_CONTAINER)
                .add(
                        TFCItems.WOODEN_BUCKET.get(),
                        Utils.getItem("tfc:metal/bucket/red_steel"),
                        Utils.getItem("tfc:metal/bucket/blue_steel")
                );

        this.tag(TagCommon.VEGETABLES_TOMATO)
                .add(TFCItems.FOOD.get(Food.TOMATO).get());

        this.tag(TagCommon.VEGETABLES_CHILI_PEPPER)
                .add(
                        TFCItems.FOOD.get(Food.GREEN_BELL_PEPPER).get(),
                        TFCItems.FOOD.get(Food.YELLOW_BELL_PEPPER).get(),
                        TFCItems.FOOD.get(Food.RED_BELL_PEPPER).get()
                );

        this.tag(TagCommon.RAW_BEEF)
                .add(TFCItems.FOOD.get(Food.BEEF).get());

        this.tag(AllTags.Items.GREEN_PEPPER)
                .add(
                        TFCItems.FOOD.get(Food.GREEN_BELL_PEPPER).get(),
                        ModItems.GREEN_CHILI.get()
                );

        this.tag(TagCommon.RAW_PORK)
                .add(TFCItems.FOOD.get(Food.PORK).get());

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

        this.tag(TagCommon.RAW_MUTTON)
                .add(TFCItems.FOOD.get(Food.MUTTON).get())
                .add(TFCItems.FOOD.get(Food.CHEVON).get());

        this.tag(AllTags.Items.KELP)
                .add(Items.KELP)
                .add(TFCBlocks.PLANTS.get(Plant.LAMINARIA).get().asItem())
                .add(TFCBlocks.PLANTS.get(Plant.WINGED_KELP).get().asItem())
                .add(TFCBlocks.PLANTS.get(Plant.LEAFY_KELP).get().asItem());

        this.tag(TagCommon.RAW_PORK)
                .add(TFCItems.FOOD.get(Food.PORK).get());

        this.tag(TagCommon.COOKED_PORK)
                .add(TFCItems.FOOD.get(Food.COOKED_PORK).get());

        this.tag(TagCommon.FLOUR)
                .addOptionalTag(AllTags.TFCItems.FLOUR);

        this.tag(TagCommon.DOUGH)
                .addOptionalTag(AllTags.TFCItems.DOUGH);

        this.tag(AllTags.Items.RED_PEPPER)
                .add(ModItems.RED_CHILI.get(), TFCItems.FOOD.get(Food.RED_BELL_PEPPER).get());

        List<String> foods = List.of(
                "kaleidoscope_cookery:flour",
                "kaleidoscope_cookery:raw_dough",
                "kaleidoscope_cookery:raw_noodles",
                "kaleidoscope_cookery:stuffed_dough_food",
                "kaleidoscope_cookery:tomato",
                "kaleidoscope_cookery:red_chili",
                "kaleidoscope_cookery:green_chili",
                "kaleidoscope_cookery:lettuce",
                "kaleidoscope_cookery:caterpillar",
                "kaleidoscope_cookery:sashimi",
                "kaleidoscope_cookery:raw_lamb_chops",
                "kaleidoscope_cookery:cooked_lamb_chops",
                "kaleidoscope_cookery:raw_cow_offal",
                "kaleidoscope_cookery:cooked_cow_offal",
                "kaleidoscope_cookery:raw_pork_belly",
                "kaleidoscope_cookery:cooked_pork_belly",
                "kaleidoscope_cookery:raw_cut_small_meats",
                "kaleidoscope_cookery:cooked_cut_small_meats",
                "kaleidoscope_cookery:raw_meatball",
                "kaleidoscope_cookery:cooked_meatball",
                "kaleidoscope_cookery:donkey_burger",
                "kaleidoscope_cookery:mantou",
                "kaleidoscope_cookery:baozi",
                "kaleidoscope_cookery:samsa",
                "kaleidoscope_cookery:meat_pie",
                "kaleidoscope_cookery:dumpling",
                "kaleidoscope_cookery:fried_egg",
                "kaleidoscope_cookery:cooked_rice",
                "kaleidoscope_cookery:egg_fried_rice",
                "kaleidoscope_cookery:scramble_egg_with_tomatoes",
                "kaleidoscope_cookery:scramble_egg_with_tomatoes_rice_bowl",
                "kaleidoscope_cookery:braised_beef",
                "kaleidoscope_cookery:braised_beef_rice_bowl",
                "kaleidoscope_cookery:stir_fried_pork_with_peppers",
                "kaleidoscope_cookery:stir_fried_pork_with_peppers_rice_bowl",
                "kaleidoscope_cookery:sweet_and_sour_pork",
                "kaleidoscope_cookery:sweet_and_sour_pork_rice_bowl",
                "kaleidoscope_cookery:fish_flavored_shredded_pork",
                "kaleidoscope_cookery:fish_flavored_shredded_pork_rice_bowl",
                "kaleidoscope_cookery:pork_bone_soup",
                "kaleidoscope_cookery:seafood_miso_soup",
                "kaleidoscope_cookery:lamb_and_radish_soup",
                "kaleidoscope_cookery:braised_beef_with_potatoes",
                "kaleidoscope_cookery:wild_mushroom_rabbit_soup",
                "kaleidoscope_cookery:pufferfish_soup",
                "kaleidoscope_cookery:borscht",
                "kaleidoscope_cookery:beef_meatball_soup",
                "kaleidoscope_cookery:chicken_and_mushroom_stew",
                "kaleidoscope_cookery:beef_noodle",
                "kaleidoscope_cookery:hui_noodle",
                "kaleidoscope_cookery:udon_noodle",
                "kaleidoscope_cookery:fondant_pie",
                "kaleidoscope_cookery:dongpo_pork",
                "kaleidoscope_cookery:fondant_spider_eye",
                "kaleidoscope_cookery:chorus_fried_egg",
                "kaleidoscope_cookery:golden_salad",
                "kaleidoscope_cookery:spicy_chicken",
                "kaleidoscope_cookery:pan_seared_knight_steak",
                "kaleidoscope_cookery:stargazy_pie",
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
                "kaleidoscope_cookery:buddha_jumps_over_the_wall"
        );
        IntrinsicHolderTagsProvider.IntrinsicTagAppender<Item> foodTag = this.tag(TFCTags.Items.FOODS);
        for (String food: foods){
            foodTag.add(Utils.getItem(food));
        }

        this.tag(AllTags.Items.CANT_PLACE_WHEN_ROTTEN)
                .add(Items.WARPED_FUNGUS)
                .add(Items.CRIMSON_FUNGUS)
                .add(Items.BROWN_MUSHROOM)
                .add(Items.RED_MUSHROOM);

        this.tag(AllTags.TFCItems.CLAY_RECYCLE_1)
                .add(KTCItems.UNFIRED_CUP.get());

        this.tag(AllTags.TFCItems.CLAY_RECYCLE_5)
                .add(KTCItems.UNFIRED_ENAMEL_BASIN.get());

        this.tag(AllTags.Items.LOTUS)
                .add(
                        TFCBlocks.PLANTS.get(Plant.LOTUS).get().asItem(),
                        TFCBlocks.PLANTS.get(Plant.WATER_LILY).get().asItem()
                );

        this.tag(TagCommon.COOKED_EGGS)
                .add(
                        TFCItems.FOOD.get(Food.COOKED_EGG).get(),
                        TFCItems.FOOD.get(Food.BOILED_EGG).get()
                );

        this.tag(AllTags.Items.DISHES)
                .add(
                        KTCItems.DISHES.get(Nutrient.GRAIN).get(),
                        KTCItems.DISHES.get(Nutrient.FRUIT).get(),
                        KTCItems.DISHES.get(Nutrient.VEGETABLES).get(),
                        KTCItems.DISHES.get(Nutrient.PROTEIN).get(),
                        KTCItems.DISHES.get(Nutrient.DAIRY).get()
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
                .addOptionalTag(AllTags.TFCItems.USABLE_IN_SOUP);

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
                .addOptionalTag(AllTags.TFCItems.USABLE_IN_SOUP);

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
                .add(TFCItems.FOOD.get(Food.BEEF).get());

        this.tag(AllTags.Items.COOKED_BEEF)
                .add(Items.COOKED_BEEF)
                .add(TFCItems.FOOD.get(Food.COOKED_BEEF).get());

        this.tag(AllTags.Items.PORK)
                .add(Items.PORKCHOP)
                .add(TFCItems.FOOD.get(Food.PORK).get());

        this.tag(AllTags.Items.COOKED_PORK)
                .add(Items.COOKED_PORKCHOP)
                .add(TFCItems.FOOD.get(Food.COOKED_PORK).get());

        this.tag(AllTags.Items.RABBIT)
                .add(Items.RABBIT)
                .add(TFCItems.FOOD.get(Food.RABBIT).get());

        this.tag(AllTags.Items.COOKED_RABBIT)
                .add(Items.COOKED_RABBIT)
                .add(TFCItems.FOOD.get(Food.COOKED_RABBIT).get());

        this.tag(TagCommon.GRAIN_RICE)
                .add(TFCItems.FOOD.get(Food.RICE_GRAIN).get());

        this.tag(AllTags.Items.CARROT)
                .add(Items.CARROT)
                .add(TFCItems.FOOD.get(Food.CARROT).get());

        this.tag(AllTags.Items.POTATO)
                .add(Items.POTATO)
                .add(TFCItems.FOOD.get(Food.POTATO).get());

        this.tag(AllTags.Items.MATURE_PEPPER)
                .add(TFCItems.FOOD.get(Food.YELLOW_BELL_PEPPER).get())
                .add(TFCItems.FOOD.get(Food.RED_BELL_PEPPER).get())
                .add(ModItems.RED_CHILI.get());

        this.tag(AllTags.Items.CHAIN)
                .add(Items.CHAIN)
                .add(Utils.getItem("tfc:metal/chain/bismuth_bronze"))
                .add(Utils.getItem("tfc:metal/chain/black_bronze"))
                .add(Utils.getItem("tfc:metal/chain/bronze"))
                .add(Utils.getItem("tfc:metal/chain/copper"))
                .add(Utils.getItem("tfc:metal/chain/wrought_iron"))
                .add(Utils.getItem("tfc:metal/chain/steel"))
                .add(Utils.getItem("tfc:metal/chain/black_steel"))
                .add(Utils.getItem("tfc:metal/chain/blue_steel"))
                .add(Utils.getItem("tfc:metal/chain/red_steel"));

        this.tag(AllTags.Items.CLOTH)
                .add(TFCItems.BURLAP_CLOTH.get())
                .add(TFCItems.WOOL_CLOTH.get())
                .add(TFCItems.SILK_CLOTH.get());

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
