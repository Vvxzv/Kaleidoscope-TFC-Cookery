package net.vvxzv.ktfcc.datagen.moddata;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

public class FoodEffectProvider extends ModDataProvider {

    public FoodEffectProvider(PackOutput pOutput) {
        super(pOutput, DataType.FOOD_EFFECT);
    }

    @Override
    protected void buildData(Consumer<FinishedData> pWriter) {foodEffect("kaleidoscope_cookery:donkey_burger")
            .addEffect(IEffects.satiated_shield, 20 * 45)
            .build(pWriter);

        foodEffect("kaleidoscope_cookery:baozi")
                .addEffect(IEffects.absorption, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:samsa")
                .addEffect(IEffects.haste, 20 * 100)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:meat_pie")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:dumpling")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:scramble_egg_with_tomatoes")
                .addEffect(IEffects.vigor, 20 * 90)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:scramble_egg_with_tomatoes_rice_bowl")
                .addEffect(IEffects.satiated_shield, 20 * 60 * 3)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:braised_beef")
                .addEffect(IEffects.vigor, 20 * 90)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:braised_beef_rice_bowl")
                .addEffect(IEffects.satiated_shield, 20 * 60 * 3)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:stir_fried_pork_with_peppers")
                .addEffect(IEffects.vigor, 20 * 90)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:stir_fried_pork_with_peppers_rice_bowl")
                .addEffect(IEffects.satiated_shield, 20 * 60 * 3)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:sweet_and_sour_pork")
                .addEffect(IEffects.vigor, 20 * 90)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:sweet_and_sour_pork_rice_bowl")
                .addEffect(IEffects.satiated_shield, 20 * 60 * 3)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:fish_flavored_shredded_pork")
                .addEffect(IEffects.vigor, 20 * 90)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:fish_flavored_shredded_pork_rice_bowl")
                .addEffect(IEffects.satiated_shield, 20 * 60 * 3)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:pork_bone_soup")
                .addEffect(IEffects.vigor, 5 * 20 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:seafood_miso_soup")
                .addEffect(IEffects.water_breathing, 20 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:fearsome_thick_soup")
                .addEffect(IEffects.sulfur, 8 * 60 * 20)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:lamb_and_radish_soup")
                .addEffect(IEffects.tundra_strider, 20 * 5 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:braised_beef_with_potatoes")
                .addEffect(IEffects.warmth, 20 * 8 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:wild_mushroom_rabbit_soup")
                .addEffect(IEffects.speed, 20 * 8 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:pufferfish_soup")
                .addEffect(IEffects.mustard, 20 * 10 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:borscht")
                .addEffect(IEffects.flatulence, 20 * 3 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:beef_meatball_soup")
                .addEffect(IEffects.warmth, 20 * 8 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:chicken_and_mushroom_stew")
                .addEffect(IEffects.warmth, 20 * 8 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:beef_noodle")
                .addEffect(IEffects.warmth, 20 * 8 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:hui_noodle")
                .addEffect(IEffects.warmth, 20 * 3 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:udon_noodle")
                .addEffect(IEffects.warmth, 20 * 3 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:slime_ball_meal")
                .addEffect(IEffects.flatulence, 20 * 35)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:fondant_pie")
                .addEffect(IEffects.satiated_shield, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:dongpo_pork")
                .addEffect(IEffects.satiated_shield, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:fondant_spider_eye")
                .addEffect(IEffects.flatulence, 20 * 35)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:chorus_fried_egg")
                .addEffect(IEffects.flatulence, 20 * 35)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:golden_salad")
                .addEffect(IEffects.resistance, 20 * 100)
                .addEffect(IEffects.regeneration, 20 * 10, 1)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:spicy_chicken")
                .addEffect(IEffects.satiated_shield, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:yakitori")
                .addEffect(IEffects.satiated_shield, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:pan_seared_knight_steak")
                .addEffect(IEffects.satiated_shield, 20 * 90)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:stargazy_pie")
                .addEffect(IEffects.flatulence, 20 * 35)
                .addEffect(IEffects.unluck, 20 * 3 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:sweet_and_sour_ender_pearls")
                .addEffect(IEffects.flatulence, 20 * 35)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:crystal_lamb_chop")
                .addEffect(IEffects.haste, 5 * 20 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:blaze_lamb_chop")
                .addEffect(IEffects.strength, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:frost_lamb_chop")
                .addEffect(IEffects.tundra_strider, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:nether_style_sashimi")
                .addEffect(IEffects.mustard, 5 * 20 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:end_style_sashimi")
                .addEffect(IEffects.mustard, 5 * 20 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:desert_style_sashimi")
                .addEffect(IEffects.mustard, 5 * 20 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:tundra_style_sashimi")
                .addEffect(IEffects.mustard, 5 * 20 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:cold_style_sashimi")
                .addEffect(IEffects.mustard, 5 * 20 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:shengjian_mantou")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:candied_potato")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:dough_drop_soup")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:stuffed_tiger_skin_pepper")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:spicy_rabbit_head")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:four_joy_meatball_soup")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:numbing_spicy_chicken")
                .addEffect(IEffects.strength, 20 * 60 * 2)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:fried_caterpillar")
                .addEffect(IEffects.flatulence, 10 * 20)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:fried_spring_roll")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:spicy_blood_stew")
                .addEffect(IEffects.strength, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:braised_pork_ribs")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:oil_splashed_fish")
                .addEffect(IEffects.warmth, 20 * 80)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:brown_mushroom_pot_soup")
                .addEffect(IEffects.warmth, 20 * 5 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:red_mushroom_pot_soup")
                .addEffect(IEffects.warmth, 20 * 5 * 60)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:warped_fungus_pot_soup")
                .addEffect(IEffects.fire_resistance, 2 * 60 * 20)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:crimson_fungus_pot_soup")
                .addEffect(IEffects.fire_resistance, 2 * 60 * 20)
                .build(pWriter);

        foodEffect("kaleidoscope_cookery:buddha_jumps_over_the_wall")
                .addEffect(IEffects.satiated_shield, 20 * 3 * 60)
                .build(pWriter);
    }

    public EffectBuilder foodEffect(String objectId) {
        return this.foodEffect(ResourceLocation.parse(objectId));
    }

    public EffectBuilder foodEffect(ResourceLocation objectId) {
        return new EffectBuilder(objectId).food();
    }
}
