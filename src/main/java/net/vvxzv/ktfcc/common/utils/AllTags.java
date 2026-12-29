package net.vvxzv.ktfcc.common.utils;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.vvxzv.ktfcc.KaleidoscopeTFCCookery;

public class AllTags {
    public static class Items {
        private static TagKey<Item> create(String path) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(KaleidoscopeTFCCookery.MODID, path));
        }

        private static TagKey<Item> food(String name) {
            return create("foods/" + name);
        }

        public static final TagKey<Item> POT_INGREDIENT = create("pot_ingredient");
        public static final TagKey<Item> STOCKPOT_INGREDIENT = create("stockpot_ingredient");
        public static final TagKey<Item> CANT_PLACE_WHEN_ROTTEN = create("cant_place_when_rotten");
        public static final TagKey<Item> LOTUS = create("lotus");
        public static final TagKey<Item> DISHES = create("dishes");
        public static final TagKey<Item> TEA_LEAVES = create("tea_leaves");
        public static final TagKey<Item> CHAIN = create("chain");
        public static final TagKey<Item> CLOTH = create("cloth");

        public static final TagKey<Item> CHICKEN_TYPE = food("chicken_type");
        public static final TagKey<Item> COOKED_CHICKEN_TYPE = food("cooked_chicken_type");
        public static final TagKey<Item> CHICKEN = food("chicken");
        public static final TagKey<Item> GREEN_PEPPER = food("green_pepper");
        public static final TagKey<Item> RED_PEPPER = food("red_pepper");
        public static final TagKey<Item> KELP = food("kelp");
        public static final TagKey<Item> PORK = food("pork");
        public static final TagKey<Item> COOKED_PORK = food("cooked_pork");
        public static final TagKey<Item> MUTTON = food("mutton");
        public static final TagKey<Item> COOKED_MUTTON = food("cooked_mutton");
        public static final TagKey<Item> BEEF = food("beef");
        public static final TagKey<Item> COOKED_BEEF = food("cooked_beef");
        public static final TagKey<Item> RABBIT = food("rabbit");
        public static final TagKey<Item> COOKED_RABBIT = food("cooked_rabbit");
        public static final TagKey<Item> CARROT = food("carrot");
        public static final TagKey<Item> POTATO = food("potato");
        public static final TagKey<Item> MATURE_PEPPER = food("mature_pepper");
        public static final TagKey<Item> TROPICAL_FISH = food("tropical_fish");
        public static final TagKey<Item> COD = food("cod");
        public static final TagKey<Item> SALMON = food("salmon");
        public static final TagKey<Item> RED_BERRY = food("red_berry");
        public static final TagKey<Item> RED_APPLE = food("red_apple");
    }

    public static class Blocks {
        private static TagKey<Block> create(String path) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(KaleidoscopeTFCCookery.MODID, path));
        }

        public static final TagKey<Block> HEAT_SOURCE = create("heat_source");
        public static final TagKey<Block> PLANT_DROPS_EXTRA_STRAW = create("plant_drops_extra_straw");
    }

    public static class TFCItems {
        private static TagKey<Item> create(String path) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath("tfc", path));
        }

        private static TagKey<Item> food(String name) {
            return create("foods/" + name);
        }

        public static final TagKey<Item> CLAY_RECYCLE_1 = create("clay_recycle_1");
        public static final TagKey<Item> CLAY_RECYCLE_5 = create("clay_recycle_5");
        public static final TagKey<Item> SAWS = create("saws");
        public static final TagKey<Item> SHARP_TOOLS = create("sharp_tools");
        public static final TagKey<Item> SEWING_LIGHT_CLOTH = create("sewing_light_cloth");
        public static final TagKey<Item> LUMBER = create("lumber");

        public static final TagKey<Item> RAW_MEATS = food("raw_meats");
        public static final TagKey<Item> COOKED_MEATS = food("cooked_meats");
        public static final TagKey<Item> FLOUR = food("flour");
        public static final TagKey<Item> DOUGH = food("dough");
        public static final TagKey<Item> USABLE_IN_SOUP = food("usable_in_soup");
        public static final TagKey<Item> FRUITS = food("fruits");

    }
}
