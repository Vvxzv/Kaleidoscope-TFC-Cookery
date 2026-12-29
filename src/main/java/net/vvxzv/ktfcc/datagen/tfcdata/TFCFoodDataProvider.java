package net.vvxzv.ktfcc.datagen.tfcdata;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.function.Consumer;

public class TFCFoodDataProvider extends TFCDataProvider {
    public TFCFoodDataProvider(PackOutput pOutput) {
        super(pOutput, TFCDataTypes.FOOD);
    }

    @Override
    protected void buildData(Consumer<FinishedTFCData> pWriter) {
        // minecraft
         food("minecraft:glow_berries", 5, 4, 0.2, 5, 0, 0.5, 0, 0, 0).build(pWriter);
         food("minecraft:sweet_berries", 5, 4, 0.2, 5, 0, 0.75, 0, 0, 0).build(pWriter);
         food("minecraft:porkchop", 2, 4, 0, 0, 0, 0, 0, 1.5, 0).build(pWriter);
         food("minecraft:cooked_porkchop", 1.5, 4, 2, 0, 0, 0, 0, 2.5, 0).build(pWriter);
         food("minecraft:beef", 2, 4, 0, 0, 0, 0, 0, 2, 0).build(pWriter);
         food("minecraft:cooked_beef", 1.5, 4, 2, 0, 0, 0, 0, 2.5, 0).build(pWriter);
         food("minecraft:cod", 3, 4, 0, 0, 0, 0, 0, 1, 0).build(pWriter);
         food("minecraft:cooked_cod", 2.25, 4, 1, 0, 0, 0, 0, 2, 0).build(pWriter);
         food("minecraft:salmon", 3, 4, 0, 0, 0, 0, 0, 1, 0).build(pWriter);
         food("minecraft:cooked_salmon", 2.25, 4, 1, 0, 0, 0, 0, 2, 0).build(pWriter);
         food("minecraft:tropical_fish", 3, 4, 0, 0, 0, 0, 0, 1, 0).build(pWriter);
         food("minecraft:brown_mushroom", 2, 2, 0, 0, 0, 0, 1, 0, 0, false).build(pWriter);
         food("minecraft:red_mushroom", 2, 2, 0, 0, 0, 0, 1, 0, 0, false).build(pWriter);
         food("minecraft:crimson_fungus", 2, 4, 0, 0, 0, 0, 1, 0, 0, false).build(pWriter);
         food("minecraft:warped_fungus", 2, 4, 0, 0, 0, 0, 1, 0, 0, false).build(pWriter);
         food("minecraft:sugar_cane", 0.5, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
         food("minecraft:cocoa_beans", 0.25, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
         food("minecraft:apple", 1.7, 4, 0.4, 0, 0, 0.9, 0, 0, 0).build(pWriter);
         food("minecraft:golden_apple", 0, 4, 20, 0, 0, 1, 0, 0, 0).build(pWriter);
         food("minecraft:melon_slice", 2.75, 4, 0.4, 0, 0, 0.75, 0, 0, 0).build(pWriter);
         food("minecraft:chorus_fruit", 2, 4, 1, 0, 0, 2, 0, 0, 0).build(pWriter);
         food("minecraft:carrot", 0.7, 4, 2, 0, 0, 0, 1, 0, 0).build(pWriter);
         food("minecraft:golden_carrot", 0, 4, 5, 0, 0, 0, 1, 0, 0).build(pWriter);
         food("minecraft:potato", 0.7, 4, 0.4, 0, 0, 0, 1, 0, 0).build(pWriter);
         food("minecraft:baked_potato", 1, 4, 2, 0, 0, 0, 1.5, 0, 0).build(pWriter);
         food("minecraft:beetroot", 0.7, 4, 2, 0, 0, 0, 1, 0, 0).build(pWriter);
         food("minecraft:dried_kelp", 2.5, 2, 1, 0, 0, 0, 0.5, 0, 0).build(pWriter);
         food("minecraft:mutton", 3, 4, 0, 0, 0, 0, 0, 1.5, 0).build(pWriter);
         food("minecraft:cooked_mutton", 2.25, 4, 2, 0, 0, 0, 0, 2.5, 0).build(pWriter);
         food("minecraft:chicken", 3, 4, 0, 0, 0, 0, 0, 1.5, 0).build(pWriter);
         food("minecraft:cooked_chicken", 2.25, 4, 2, 0, 0, 0, 0, 2.5, 0).build(pWriter);
         food("minecraft:rabbit", 3, 4, 0, 0, 0, 0, 0, 0.5, 0).build(pWriter);
         food("minecraft:cooked_rabbit", 2.25, 4, 2, 0, 0, 0, 0, 1.5, 0).build(pWriter);
         food("minecraft:bread", 1, 4, 1, 0, 1, 0, 0, 0, 0).build(pWriter);
         food("minecraft:cookie", 1, 4, 0.4, 0, 1, 0, 0, 0, 0.2f).build(pWriter);
         food("minecraft:mushroom_stew", 2, 4, 2, 0, 0, 0, 2, 0, 0).build(pWriter);
         food("minecraft:beetroot_soup", 2, 4, 6, 0, 0, 0, 3, 0, 0).build(pWriter);
         food("minecraft:rabbit_stew", 2.5, 4, 6, 0, 0, 0, 3.5, 1.5, 0).build(pWriter);
         food("minecraft:suspicious_stew", 4, 4, 0, 0, 0, 0, 0, 0, 0).build(pWriter);
         food("minecraft:wheat", 2, 2, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);

        //kaleidoscope_cookery
        food("kaleidoscope_cookery:flour", 0.5, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:raw_dough", 2, 1, 0, 0, 0, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:raw_noodles", 2, 1, 0.5, 0, 0, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:stuffed_dough_food", 3, 4, 0, 0, 0, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:tomato", 3.5, 2, 0.4, 5, 0, 0, 1.5, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:red_chili", 0.8, 2, 0.4, 0, 0, 0, 1, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:green_chili", 1, 2, 0.4, 0, 0, 0, 0.8, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:lettuce", 1.2, 2, 0.4, 0, 0, 0, 1, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:caterpillar", 1, 2, 1, 0, 0, 0, 0, 1, 0).build(pWriter);
        food("kaleidoscope_cookery:sashimi", 4, 4, 0.4, 0, 0, 0, 0, 0.8, 0).build(pWriter);
        food("kaleidoscope_cookery:raw_lamb_chops", 3, 4, 0, 0, 0, 0, 0, 1.2, 0).build(pWriter);
        food("kaleidoscope_cookery:cooked_lamb_chops", 2, 4, 1, 0, 0, 0, 0, 2, 0).build(pWriter);
        food("kaleidoscope_cookery:raw_cow_offal", 3, 4, 0, 0, 0, 0, 0, 1.6, 0).build(pWriter);
        food("kaleidoscope_cookery:cooked_cow_offal", 2, 4, 2, 0, 0, 0, 0, 2, 0).build(pWriter);
        food("kaleidoscope_cookery:raw_pork_belly", 3, 4, 0, 0, 0, 0, 0, 1.2, 0).build(pWriter);
        food("kaleidoscope_cookery:cooked_pork_belly", 2, 4, 1, 0, 0, 0, 0, 2, 0).build(pWriter);
        food("kaleidoscope_cookery:raw_cut_small_meats", 3, 4, 0, 0, 0, 0, 0, 0.8, 0).build(pWriter);
        food("kaleidoscope_cookery:cooked_cut_small_meats", 2, 4, 1, 0, 0, 0, 0, 1.6, 0).build(pWriter);
        food("kaleidoscope_cookery:raw_meatball", 3, 4, 0, 0, 0, 0, 1, 2, 0).build(pWriter);
        food("kaleidoscope_cookery:cooked_meatball", 2, 4, 2, 0, 0, 0, 1.5, 3.5, 0).build(pWriter);
        food("kaleidoscope_cookery:mantou", 1.5, 4, 2, 0, 1, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:baozi", 1.5, 4, 3, 0, 1.5, 0, 1.5, 1.5, 0).build(pWriter);
        food("kaleidoscope_cookery:samsa", 1.5, 4, 3, 0, 1.5, 0, 1.5, 1.5, 0).build(pWriter);
        food("kaleidoscope_cookery:meat_pie", 1.5, 4, 3, 0, 1.5, 0, 1.5, 1.5, 0).build(pWriter);
        food("kaleidoscope_cookery:dumpling", 2, 4, 3, 0, 1.5, 0, 1.5, 1.5, 0).build(pWriter);
        food("kaleidoscope_cookery:fried_egg", 3, 4, 1, 0, 0, 0, 0, 1.5, 0.3).build(pWriter);
        food("kaleidoscope_cookery:cooked_rice", 1, 4, 1, 0, 1, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:egg_fried_rice", 2, 4, 4, 0, 1, 0, 0, 3, 0.6).build(pWriter);
        food("kaleidoscope_cookery:scramble_egg_with_tomatoes", 3, 4, 3, 10, 0, 0, 4.5, 4.5, 0.9).build(pWriter);
        food("kaleidoscope_cookery:scramble_egg_with_tomatoes_rice_bowl", 2.5, 4, 5, 5, 1, 0, 4.5, 4.5, 0.9).build(pWriter);
        food("kaleidoscope_cookery:braised_beef", 2, 4, 4, 0, 0, 0, 3, 4.8, 0).build(pWriter);
        food("kaleidoscope_cookery:braised_beef_rice_bowl", 2.5, 4, 6, 0, 1, 0, 3, 4.8, 0).build(pWriter);
        food("kaleidoscope_cookery:stir_fried_pork_with_peppers", 2, 4, 2, 0, 0, 0, 3, 3.6, 0).build(pWriter);
        food("kaleidoscope_cookery:stir_fried_pork_with_peppers_rice_bowl", 2.5, 4, 4, 0, 1, 0, 3, 3.6, 0).build(pWriter);
        food("kaleidoscope_cookery:sweet_and_sour_pork", 1.5, 4, 3, 0, 0, 0, 0, 3.51, 0).build(pWriter);
        food("kaleidoscope_cookery:sweet_and_sour_pork_rice_bowl", 2, 4, 5, 0, 1, 0, 0, 3.51, 0).build(pWriter);
        food("kaleidoscope_cookery:fish_flavored_shredded_pork", 2, 4, 3, 0, 0, 0, 3, 3.6, 0).build(pWriter);
        food("kaleidoscope_cookery:fish_flavored_shredded_pork_rice_bowl", 2.5, 4, 5, 0, 1, 0, 3, 3.6, 0).build(pWriter);
        food("kaleidoscope_cookery:pork_bone_soup", 1.5, 4, 2, 30, 0, 0, 0, 3, 0).build(pWriter);
        food("kaleidoscope_cookery:seafood_miso_soup", 2, 4, 4, 30, 0, 0, 1.25, 2.5, 0).build(pWriter);
        food("kaleidoscope_cookery:lamb_and_radish_soup", 2, 4, 4, 30, 0, 0, 2.5, 3, 0).build(pWriter);
        food("kaleidoscope_cookery:braised_beef_with_potatoes", 2, 4, 5, 10, 0, 0, 2.5, 4, 0).build(pWriter);
        food("kaleidoscope_cookery:wild_mushroom_rabbit_soup", 2.5, 4, 4, 20, 0, 0, 2.5, 1.25, 0).build(pWriter);
        food("kaleidoscope_cookery:pufferfish_soup", 2, 4, 2, 40, 0, 0, 1.25, 5, 0).build(pWriter);
        food("kaleidoscope_cookery:borscht", 2.5, 4, 3, 30, 0, 0, 5, 4, 0).build(pWriter);
        food("kaleidoscope_cookery:beef_meatball_soup", 2, 8, 8, 20, 0, 0, 1.25, 4, 0).build(pWriter);
        food("kaleidoscope_cookery:chicken_and_mushroom_stew", 2.5, 4, 4, 30, 0, 0, 2.5, 2.5, 0).build(pWriter);
        food("kaleidoscope_cookery:beef_noodle", 2.5, 4, 3, 15, 4, 0, 0, 4, 0).build(pWriter);
        food("kaleidoscope_cookery:hui_noodle", 2.5, 4, 3, 15, 2, 0, 1, 2, 0.5).build(pWriter);
        food("kaleidoscope_cookery:udon_noodle", 2.5, 8, 6, 15, 2, 0, 2, 4.37, 0.37).build(pWriter);
        food("kaleidoscope_cookery:fondant_pie", 1, 14, 12, 0, 1.06, 1.7, 0, 1.59, 1.06).build(pWriter);
        food("kaleidoscope_cookery:dongpo_pork", 2, 10, 9, 0, 0, 0, 0.6, 2.88, 0).build(pWriter);
        food("kaleidoscope_cookery:fondant_spider_eye", 3, 14, 4, 0, 0, 0, 0, 2.34, 0).build(pWriter);
        food("kaleidoscope_cookery:chorus_fried_egg", 2, 10, 9, 0, 0, 4.8, 0, 3.6, 0.72).build(pWriter);
        food("kaleidoscope_cookery:golden_salad", 0, 22, 30, 15, 0, 1, 1, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:spicy_chicken", 1.5, 14, 12, 0, 0, 0, 2.4, 2.4, 0).build(pWriter);
        food("kaleidoscope_cookery:pan_seared_knight_steak", 1.5, 14, 8, 0, 0, 1.6, 0, 3.84, 0).build(pWriter);
        food("kaleidoscope_cookery:stargazy_pie", 2, 14, 12, 0, 0.8, 1.28, 0, 2.88, 0.8).build(pWriter);
        food("kaleidoscope_cookery:crystal_lamb_chop", 1.5, 10, 6, 0, 0, 0, 0, 1.92, 0).build(pWriter);
        food("kaleidoscope_cookery:blaze_lamb_chop", 1.5, 10, 6, 0, 0, 0, 0, 1.92, 0).build(pWriter);
        food("kaleidoscope_cookery:frost_lamb_chop", 1.5, 10, 6, 0, 0, 0, 0, 1.92, 0).build(pWriter);
        food("kaleidoscope_cookery:nether_style_sashimi", 3, 14, 4, 0, 0, 0, 1.6, 2.56, 0).build(pWriter);
        food("kaleidoscope_cookery:end_style_sashimi", 3, 14, 4, 0, 0, 4.8, 0, 2.56, 0).build(pWriter);
        food("kaleidoscope_cookery:desert_style_sashimi", 3, 14, 4, 0, 0, 0.8, 0, 2.56, 0).build(pWriter);
        food("kaleidoscope_cookery:tundra_style_sashimi", 3, 14, 4, 0, 0, 0, 0.8, 2.56, 0).build(pWriter);
        food("kaleidoscope_cookery:cold_style_sashimi", 3, 14, 4, 15, 0, 0, 0, 2.56, 0).build(pWriter);
        food("kaleidoscope_cookery:shengjian_mantou", 2, 4, 3, 10, 1.5, 0, 1.5, 1.5, 0).build(pWriter);
        food("kaleidoscope_cookery:candied_potato", 1.5, 10, 12, 0, 0, 0, 3.19, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:dough_drop_soup", 1, 14, 12, 40, 1.5, 0, 4, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:stuffed_tiger_skin_pepper", 2, 18, 10, 0, 0, 0, 2.4, 1.92, 0).build(pWriter);
        food("kaleidoscope_cookery:spicy_rabbit_head", 1.5, 10, 0, 0, 0, 0, 2.4, 1.2, 0).build(pWriter);
        food("kaleidoscope_cookery:four_joy_meatball_soup", 1, 14, 16, 30, 0, 0, 3.2, 6.4, 0).build(pWriter);
        food("kaleidoscope_cookery:numbing_spicy_chicken", 1.5, 10, 12, 20, 0, 0, 2.4, 2.4, 0).build(pWriter);
        food("kaleidoscope_cookery:fried_caterpillar", 1, 10, 12, 0, 1.92, 0, 0, 2.4, 0).build(pWriter);
        food("kaleidoscope_cookery:fried_spring_roll", 1, 10, 12, 0, 1.28, 0, 1.6, 1.92, 0).build(pWriter);
        food("kaleidoscope_cookery:spicy_blood_stew", 2, 14, 14, 0, 0, 0, 2.4, 2.88, 0).build(pWriter);
        food("kaleidoscope_cookery:braised_pork_ribs", 2, 14, 16, 0, 0, 0, 0, 3.84, 0).build(pWriter);
        food("kaleidoscope_cookery:cold_roasted_meat", 1.5, 12, 9, 0, 0, 0, 0, 2, 0).build(pWriter);
        food("kaleidoscope_cookery:oil_splashed_fish", 2, 18, 15, 0, 0, 0, 2, 4, 0).build(pWriter);
        food("kaleidoscope_cookery:cold_cut_ham_slices", 1.5, 30, 24, 0, 0, 0, 0, 2.5, 0, false).build(pWriter);
        food("kaleidoscope_cookery:brown_mushroom_pot_soup", 1, 6, 4, 40, 0, 0, 4.8, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:red_mushroom_pot_soup", 1, 6, 4, 40, 0, 0, 4.8, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:warped_fungus_pot_soup", 1, 6, 4, 40, 0, 0, 4.8, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:crimson_fungus_pot_soup", 1, 6, 4, 40, 0, 0, 4.8, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:buddha_jumps_over_the_wall", 1.5, 6, 8, 40, 0, 1.6, 2.4, 4.8, 0.48).build(pWriter);
        food("kaleidoscope_cookery:donkey_burger", 2, 4, 3, 0, 1.6, 0, 2, 3, 0).build(pWriter);
        food("kaleidoscope_cookery:barley_tea", 0, 0, 0, 40, 0, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:tieguanyin", 0, 0, 0, 40, 0, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:biluochun", 0, 0, 0, 40, 0, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:oolong", 0, 0, 0, 40, 0, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:sakura_fubuki", 0, 0, 0, 40, 0, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:flower_tea", 0, 0, 0, 40, 0, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:sticky_candy", 1, 4, 3, 0, 1, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:sticky_rice_cake", 1.5, 4, 2.5, 0, 1.2, 0, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:raw_bamboo_tube_rice", 4.5, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:bamboo_tube_rice", 2, 4, 3, 0, 1.5, 0, 0, 1.5, 0).build(pWriter);
        food("kaleidoscope_cookery:raw_zongzi", 4.5, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:zongzi", 2, 4, 3, 0, 1.5, 0, 0, 1.5, 0).build(pWriter);
        food("kaleidoscope_cookery:qingtuan", 1, 4, 1.2, 0, 1, 0, 0, 1.2, 0.6).build(pWriter);
        food("kaleidoscope_cookery:laba_congee", 1.5, 4, 6, 25, 3.2, 0, 2, 2.5, 0).build(pWriter);
        food("kaleidoscope_cookery:hot_dry_noodles", 1.5, 4, 4, 0, 2.4, 0, 3, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:shengjian_mantou_plate", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:baozi_plate", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:qingtuan_plate", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:sticky_candy_plate", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:sticky_rice_cake_plate", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:zongzi_plate", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:berry_platter", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:apple_platter", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:tomato_platter", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:watermelon_platter", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:chorus_fruit_platter", -1, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("kaleidoscope_cookery:tea_egg", 1.25, 4, 1.2, 0, 0, 0, 0, 1.5, 0.3).build(pWriter);
        food("kaleidoscope_cookery:clay_pot_milk_tea", 1, 4, 2, 40, 0, 0, 0, 0, 2.5).build(pWriter);
        food("kaleidoscope_cookery:butter_tea", 0, 0, 0, 40, 0, 0, 0, 0, 0).build(pWriter);

        food("kaleidoscope_cookery:glow_berry_skewer", 4.5, 4, 2, 10, 0, 1, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:sweet_berry_skewer", 4.5, 4, 2, 10, 0, 1.5, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:chorus_fruit_skewer", 4.5, 4, 2, 0, 0, 3.2, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:apple_skewer", 4.5, 4, 2, 0, 0, 1.5, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:caterpillar_skewer", 4.5, 4, 2, 0, 0, 0, 0, 1, 0).build(pWriter);
        food("kaleidoscope_cookery:candied_glow_berry_skewer", 4.5, 4, 2, 0, 0, 1.5, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:candied_sweet_berry_skewer", 4.5, 4, 2, 0, 0, 2, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:candied_chorus_fruit_skewer", 4.5, 4, 2, 0, 0, 4, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:candied_apple_skewer", 4.5, 4, 2, 0, 0, 2, 0, 0, 0).build(pWriter);
        food("kaleidoscope_cookery:candied_caterpillar_skewer", 4.5, 4, 2, 0, 0, 0, 0, 1.5, 0).build(pWriter);

        //ktfcc
        food("ktfcc:tea_leaves/oolong", 1.5, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("ktfcc:tea_leaves/biluochun", 1.5, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("ktfcc:raw_qingtuan", 3.5, 0, 0, 0, 0, 0, 0, 0, 0, false).build(pWriter);
        food("ktfcc:raw_dumpling", 3, 4, 0, 0, 0, 0, 0, 0, 0).build(pWriter);
        food("ktfcc:dish/grain").build(pWriter);
        food("ktfcc:dish/fruit").build(pWriter);
        food("ktfcc:dish/vegetables").build(pWriter);
        food("ktfcc:dish/protein").build(pWriter);
        food("ktfcc:dish/dairy").build(pWriter);
    }

     public TFCFoodDataBuilder food(String itemId, double decayModifier, int hunger, double saturation, double water, double grain, double fruit, double vegetables, double protein, double dairy, boolean edible) {
          return this.food(itemId, decayModifier, hunger, saturation, water, grain, fruit, vegetables, protein, dairy).edible(edible);
     }

     public TFCFoodDataBuilder food(String itemId, double decayModifier, int hunger, double saturation, double water, double grain, double fruit, double vegetables, double protein, double dairy) {
          return this.food(itemId)
                  .decayModifier((float) decayModifier)
                  .hunger(hunger)
                  .saturation((float) saturation)
                  .water((float) water)
                  .nutrients((float) grain, (float) fruit, (float) vegetables, (float) protein, (float) dairy);
     }

     public TFCFoodDataBuilder food(String itemId) {
          return this.food(BuiltInRegistries.ITEM.get(ResourceLocation.parse(itemId)));
     }

    public TFCFoodDataBuilder food(ItemLike itemLike) {
        return new TFCFoodDataBuilder(BuiltInRegistries.ITEM.getKey(itemLike.asItem()), Ingredient.of(itemLike));
    }
}
