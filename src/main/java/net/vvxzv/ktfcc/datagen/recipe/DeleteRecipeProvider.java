package net.vvxzv.ktfcc.datagen.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Consumer;

public class DeleteRecipeProvider extends RecipeProvider{
    public DeleteRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        List<String> ids = List.of(
                "kaleidoscope_cookery:stove_campfire",
                "kaleidoscope_cookery:stove_soul_campfire",
                "kaleidoscope_cookery:pot",
                "kaleidoscope_cookery:enamel_basin",
                "kaleidoscope_cookery:oil_pot",
                "kaleidoscope_cookery:gold_kitchen_knife",
                "kaleidoscope_cookery:diamond_kitchen_knife",
                "kaleidoscope_cookery:stockpot/seafood_miso_soup_salmon_entity",
                "kaleidoscope_cookery:stockpot/seafood_miso_soup_cod_entity",
                "kaleidoscope_cookery:stockpot/seafood_miso_soup_tropical_entity",
                "kaleidoscope_cookery:flex_stockpot/seafood_miso_soup_cod_entity",
                "kaleidoscope_cookery:flex_stockpot/seafood_miso_soup_tropical_entity",
                "kaleidoscope_cookery:flex_stockpot/seafood_miso_soup_salmon_entity",
                "kaleidoscope_cookery:stockpot/pufferfish_soup_entity",
                "kaleidoscope_cookery:flex_stockpot/pufferfish_soup_entity",
                "kaleidoscope_cookery:flex_stockpot/buddha_jumps_over_the_wall",
                "kaleidoscope_cookery:empty_cup",
                "tfc:crafting/ceramic/unfired_flower_pot_to_clay",
                "kaleidoscope_cookery:stuffed_dough_food_steamer",
                "kaleidoscope_cookery:raw_dough_steamer",
                "kaleidoscope_cookery:teapot",
                "minecraft:chili_seed_from_red_chili",
                "minecraft:chili_seed_from_green_chili",

                "kaleidoscope_cookery:shengjian_mantou_plate",
                "kaleidoscope_cookery:baozi_plate",
                "kaleidoscope_cookery:qingtuan_plate",
                "kaleidoscope_cookery:sticky_candy_plate",
                "kaleidoscope_cookery:sticky_rice_cake_plate",
                "kaleidoscope_cookery:zongzi_plate",
                "kaleidoscope_cookery:berry_platter",
                "kaleidoscope_cookery:apple_platter",
                "kaleidoscope_cookery:tomato_platter",
                "kaleidoscope_cookery:watermelon_platter",
                "kaleidoscope_cookery:chorus_fruit_platter",
                "kaleidoscope_cookery:stockpot/zongzi_count_1",
                "kaleidoscope_cookery:stockpot/zongzi_count_2",
                "kaleidoscope_cookery:stockpot/zongzi_count_3",
                "kaleidoscope_cookery:stockpot/zongzi_count_4",
                "kaleidoscope_cookery:stockpot/zongzi_count_5",
                "kaleidoscope_cookery:stockpot/zongzi_count_6",
                "kaleidoscope_cookery:stockpot/zongzi_count_7",
                "kaleidoscope_cookery:stockpot/zongzi_count_8",
                "kaleidoscope_cookery:stockpot/zongzi_count_9",
                "kaleidoscope_cookery:stockpot/dumpling_count_1",
                "kaleidoscope_cookery:stockpot/dumpling_count_2",
                "kaleidoscope_cookery:stockpot/dumpling_count_3",
                "kaleidoscope_cookery:stockpot/dumpling_count_4",
                "kaleidoscope_cookery:stockpot/dumpling_count_5",
                "kaleidoscope_cookery:stockpot/dumpling_count_6",
                "kaleidoscope_cookery:stockpot/dumpling_count_7",
                "kaleidoscope_cookery:stockpot/dumpling_count_8",
                "kaleidoscope_cookery:stockpot/dumpling_count_9",
                "kaleidoscope_cookery:flex_stockpot/laba_congee",

                "kaleidoscope_cookery:flex_pot/candied_potato",
                "kaleidoscope_cookery:flex_pot/chorus_fried_egg",
                "kaleidoscope_cookery:flex_pot/fish_flavored_shredded_pork",
                "kaleidoscope_cookery:flex_pot/oil_splashed_fish",
                "kaleidoscope_cookery:flex_pot/stuffed_tiger_skin_pepper",
                "kaleidoscope_cookery:flex_pot/fondant_pie",
                "kaleidoscope_cookery:flex_pot/egg_fried_rice",
                "kaleidoscope_cookery:flex_pot/dongpo_pork",
                "kaleidoscope_cookery:flex_pot/spicy_chicken",
                "kaleidoscope_cookery:flex_pot/frost_lamb_chop",
                "kaleidoscope_cookery:flex_pot/spicy_rabbit_head",
                "kaleidoscope_cookery:flex_pot/donkey_burger",
                "kaleidoscope_cookery:flex_pot/stir_fried_pork_with_peppers",
                "kaleidoscope_cookery:flex_pot/braised_pork_ribs",
                "kaleidoscope_cookery:flex_pot/fondant_spider_eye",
                "kaleidoscope_cookery:flex_pot/blaze_lamb_chop",
                "kaleidoscope_cookery:flex_pot/pan_seared_knight_steak",
                "kaleidoscope_cookery:flex_pot/fried_caterpillar",
                "kaleidoscope_cookery:flex_pot/stargazy_pie",
                "kaleidoscope_cookery:flex_pot/sticky_candy",
                "kaleidoscope_cookery:flex_pot/fried_spring_roll",
                "kaleidoscope_cookery:flex_pot/scramble_egg_with_tomatoes",
                "kaleidoscope_cookery:flex_pot/braised_beef",
                "kaleidoscope_cookery:flex_pot/sweet_and_sour_pork",
                "kaleidoscope_cookery:flex_pot/crystal_lamb_chop",
                "kaleidoscope_cookery:flex_stockpot/hui_noodle",
                "kaleidoscope_cookery:flex_stockpot/hot_dry_noodles",
                "kaleidoscope_cookery:flex_stockpot/brown_mushroom_pot_soup",
                "kaleidoscope_cookery:flex_stockpot/seafood_miso_soup",
                "kaleidoscope_cookery:flex_stockpot/beef_noodle",
                "kaleidoscope_cookery:flex_stockpot/beef_meatball_soup",
                "kaleidoscope_cookery:flex_stockpot/pork_bone_soup",
                "kaleidoscope_cookery:flex_stockpot/red_mushroom_pot_soup",
                "kaleidoscope_cookery:flex_stockpot/dough_drop_soup",
                "kaleidoscope_cookery:flex_stockpot/warped_fungus_pot_soup",
                "kaleidoscope_cookery:flex_stockpot/borscht",
                "kaleidoscope_cookery:flex_stockpot/four_joy_meatball_soup",
                "kaleidoscope_cookery:flex_stockpot/crimson_fungus_pot_soup",
                "kaleidoscope_cookery:flex_stockpot/lamb_and_radish_soup",
                "kaleidoscope_cookery:flex_stockpot/braised_beef_with_potatoes",
                "kaleidoscope_cookery:flex_stockpot/pufferfish_soup",
                "kaleidoscope_cookery:flex_stockpot/chicken_and_mushroom_stew",
                "kaleidoscope_cookery:flex_stockpot/numbing_spicy_chicken",
                "kaleidoscope_cookery:flex_stockpot/udon_noodle",
                "kaleidoscope_cookery:flex_stockpot/spicy_blood_stew",
                "kaleidoscope_cookery:flex_stockpot/wild_mushroom_rabbit_soup",
                "kaleidoscope_cookery:stockpot/hot_dry_noodles",

                "kaleidoscope_cookery:bamboo_tray/wetting/dried_kelp_to_kelp",
                "kaleidoscope_cookery:bamboo_tray/drying/rotten_flesh_to_leather"
        );
        
        for (String recipeId : ids) {
            DeleteRecipeBuilder.create(pWriter, recipeId);
        }
    }

    @Override
    public @NotNull String getName() {
        return "delete";
    }

    static class DeleteRecipeBuilder extends RecipeBuilder {

        public static void create(Consumer<FinishedRecipe> pWriter, ResourceLocation recipeId) {
            new DeleteRecipeBuilder().id(pWriter, recipeId);
        }

        public static void create(Consumer<FinishedRecipe> pWriter, String recipeId) {
            create(pWriter, ResourceLocation.parse(recipeId));
        }

        @Override
        public JsonObject serializeRecipeData() {
            return null;
        }

        @Override
        public JsonObject serializeRecipe() {
            JsonObject jsonobject = new JsonObject();

            JsonObject condition = new JsonObject();
            condition.addProperty("type", "neoforge:false");

            JsonArray array = new JsonArray();
            array.add(condition);

            jsonobject.add("neoforge:conditions", array);
            return jsonobject;
        }

        @Override
        public RecipeSerializer<?> getType() {
            return null;
        }
    }
}
