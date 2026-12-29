package net.vvxzv.ktfcc.datagen.recipe;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import com.github.ysbbbbbb.kaleidoscopecookery.init.tag.TagCommon;
import com.github.ysbbbbbb.kaleidoscopecookery.init.tag.TagMod;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.plant.Plant;
import net.dries007.tfc.common.blocks.rock.Ore;
import net.dries007.tfc.common.component.forge.ForgeRule;
import net.dries007.tfc.common.items.Food;
import net.dries007.tfc.common.items.Powder;
import net.dries007.tfc.common.items.TFCItems;
import net.dries007.tfc.common.recipes.outputs.*;
import net.dries007.tfc.util.Metal;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;
import net.vvxzv.ktfcc.common.block.Tea;
import net.vvxzv.ktfcc.common.registry.KTCBlocks;
import net.vvxzv.ktfcc.common.registry.KTCItems;
import net.vvxzv.ktfcc.common.utils.AllTags;
import net.vvxzv.ktfcc.common.utils.Utils;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Consumer;

public class AllRecipeProvider extends RecipeProvider {
    public static final Ingredient STICK = Ingredient.of(Tags.Items.RODS_WOODEN);
    public static final Ingredient DOUGH = IHelper.notRotten(TagCommon.DOUGH);
    public static final Ingredient VEGETABLES = IHelper.notRotten(TFCTags.Items.VEGETABLES);
    public static final Ingredient RAW_MEATS = IHelper.notRotten(TFCTags.Items.RAW_MEATS);
    public static final Ingredient RICE_GRAIN = IHelper.notRotten(TagCommon.GRAIN_RICE);
    public static final Ingredient EGGS = IHelper.notRotten(Items.EGG);
    public static final Ingredient TOMATO = IHelper.notRotten(TagCommon.VEGETABLES_TOMATO);
    public static final Ingredient RAW_BEEF = IHelper.notRotten(TagCommon.RAW_BEEF);
    public static final Ingredient CHILI = IHelper.notRotten(TagCommon.VEGETABLES_CHILI_PEPPER);
    public static final Ingredient GREEN_PEPPER = IHelper.notRotten(AllTags.Items.GREEN_PEPPER);
    public static final Ingredient RAW_PORK = IHelper.notRotten(TagCommon.RAW_PORK);
    public static final Ingredient SUGAR = Ingredient.of(Items.SUGAR);
    public static final Ingredient SALT = Ingredient.of(TFCItems.POWDERS.get(Powder.SALT).get());
    public static final Ingredient RAW_FISH = IHelper.notRotten(TagCommon.RAW_FISHES);
    public static final Ingredient CARROT = IHelper.notRotten(AllTags.Items.CARROT);
    public static final Ingredient RAW_MUTTON = IHelper.notRotten(TagCommon.RAW_MUTTON);
    public static final Ingredient POTATO = IHelper.notRotten(AllTags.Items.POTATO);
    public static final Ingredient RAW_CHICKEN_MEAT = IHelper.notRotten(AllTags.Items.CHICKEN);
    public static final Ingredient SASHIMI = IHelper.notRotten(ModItems.SASHIMI.get());
    public static final Ingredient FLOUR = IHelper.notRotten(TagCommon.FLOUR);
    public static final Ingredient RAW_NODDLES = IHelper.notRotten(ModItems.RAW_NOODLES.get());
    public static final Ingredient IRON_CHAIN = Ingredient.of(TFCBlocks.METALS.get(Metal.WROUGHT_IRON).get(Metal.BlockType.CHAIN).get());
    public static final Ingredient COOKED_RICE = IHelper.notRotten(ModItems.COOKED_RICE.get());

    public AllRecipeProvider(PackOutput pOutput) {
        super(pOutput);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> pWriter) {
        shaped(ModItems.STOVE.get())
                .patterns("aaa", "aba")
                .define('a', Tags.Items.COBBLESTONES)
                .define('b', TFCBlocks.THATCH.get())
                .id(pWriter, "ktfcc:stove");

        shaped(ModItems.SHAWARMA_SPIT.get())
                .patterns("a","b","a")
                .define('a', TFCItems.METAL_ITEMS.get(Metal.CAST_IRON).get(Metal.ItemType.SHEET).get())
                .define('b', TFCItems.METAL_ITEMS.get(Metal.CAST_IRON).get(Metal.ItemType.ROD).get())
                .id(pWriter, "kaleidoscope_cookery:shawarma_spit");

        shaped(ModItems.STOCKPOT_LID.get())
                .patterns("a","b")
                .define('a', Items.BRICK)
                .define('b', TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.SHEET).get())
                .id(pWriter, "kaleidoscope_cookery:stockpot_lid");

        shaped(ModItems.MILLSTONE.get())
                .patterns(" a ", "bc ", "ddd")
                .define('a', ItemTags.WOODEN_FENCES)
                .define('b', STICK)
                .define('c', TFCItems.HANDSTONE.get())
                .define('d', TFCBlocks.QUERN.get())
                .id(pWriter, "kaleidoscope_cookery:millstone");

        shaped(ModItems.STOCKPOT.get())
                .patterns("a a", " b ")
                .define('a', Items.BRICK)
                .define('b', KTCBlocks.PAN.get().asItem())
                .id(pWriter, "kaleidoscope_cookery:stockpot");

        shaped(ModItems.TRASH_CAN.get())
                .patterns("aba", " a ")
                .define('a', TFCItems.METAL_ITEMS.get(Metal.CAST_IRON).get(Metal.ItemType.SHEET).get())
                .define('b', TFCBlocks.COMPOSTER.get())
                .id(pWriter, "kaleidoscope_cookery:trash_can");

        shaped(ModItems.KITCHENWARE_RACKS.get())
                .patterns("aaa", "bbb")
                .define('a', STICK)
                .define('b', TFCItems.METAL_ITEMS.get(Metal.CAST_IRON).get(Metal.ItemType.ROD).get())
                .id(pWriter, "kaleidoscope_cookery:kitchenware_racks");

        shaped(ModItems.FRUIT_BASKET.get())
                .patterns(" a ", "bcb", "bbb")
                .define('a', STICK)
                .define('b', ItemTags.PLANKS)
                .define('c', Tags.Items.CHESTS_WOODEN)
                .id(pWriter, "kaleidoscope_cookery:fruit_basket");

        shaped(ModItems.STRAW_HAT.get())
                .patterns(" a ", " b ", "aaa")
                .define('a', TFCItems.STRAW.get())
                .define('b', Tags.Items.STRINGS)
                .id(pWriter, "kaleidoscope_cookery:straw_hat");

        anvil(KTCBlocks.PAN.get().asItem(), TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.DOUBLE_SHEET).get())
                .rule(ForgeRule.HIT_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.BEND_THIRD_LAST)
                .tier(3)
                .id(pWriter, "ktfcc:anvil/pan");

        welding(ModItems.POT.get(), KTCBlocks.PAN.get().asItem(), Items.BRICK)
                .tier(3)
                .id(pWriter, "ktfcc:welding/pot");

        advancedShapeless(Items.BAMBOO_PLANKS, 2)
                .primaryIngredient(Ingredient.of(TFCTags.Items.TOOLS_SAW), ItemStackProvider.of(DamageCraftingRemainderModifier.INSTANCE))
                .addIngredient(TFCTags.Items.TOOLS_SAW)
                .addIngredient(Items.BAMBOO_BLOCK)
                .id(pWriter, "ktfcc:bamboo_planks");

        anvil(ModItems.TEAPOT.get(), TFCItems.METAL_ITEMS.get(Metal.COPPER).get(Metal.ItemType.DOUBLE_SHEET).get())
                .rule(ForgeRule.BEND_LAST, ForgeRule.BEND_SECOND_LAST, ForgeRule.HIT_THIRD_LAST)
                .tier(1)
                .id(pWriter, "ktfcc:anvil/teapot");

        shaped(ModItems.SCARECROW.get())
                .patterns(" a ", "bcb", " d ")
                .define('a', TagMod.STRAW_HAT)
                .define('b', STICK)
                .define('c', IHelper.notRotten(TFCBlocks.PUMPKIN.get()))
                .define('d', TagMod.STRAW_BALE)
                .id(pWriter, "kaleidoscope_cookery:scarecrow");

        knapping(KTCItems.UNFIRED_ENAMEL_BASIN.get())
                .patterns("     ", "a   a", "a   a", "a   a", "aaaaa")
                .id(pWriter, "ktfcc:knapping/unfired_enamel_basin");

        heating(KTCItems.UNFIRED_ENAMEL_BASIN.get(), 1399)
                .outputItem(ModItems.ENAMEL_BASIN.get())
                .id(pWriter, "ktfcc:heating/enamel_basin");

        anvil(ModItems.OIL_POT.get(), TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.DOUBLE_SHEET).get())
                .rule(ForgeRule.BEND_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.BEND_THIRD_LAST)
                .tier(3)
                .id(pWriter, "ktfcc:anvil/oil_pot");

        millstone(IHelper.notRotten(TFCTags.Items.FLOUR))
                .addResult(ModItems.FLOUR.get())
                .id(pWriter, "kaleidoscope_cookery:millstone/flour_from_wheat");

        for (int i = 1; i < 9; i++) {
            shapeless(ModItems.RAW_DOUGH.get(), i)
                    .addIngredient(IHelper.waterDrinkItem())
                    .addIngredients(IHelper.notRotten(ModItems.FLOUR.get()), i)
                    .id(pWriter, "minecraft:flour_from_"+i+"_wheat");
        }

        shapeless(ModItems.STUFFED_DOUGH_FOOD.get())
                .addIngredient(DOUGH)
                .addIngredient(VEGETABLES)
                .addIngredient(RAW_MEATS)
                .id(pWriter, "kaleidoscope_cookery:stuffed_dough_food");

        shaped(ModItems.CHILI_RISTRA.get())
                .patterns("aa","aa","aa")
                .define('a', IHelper.notRotten(AllTags.Items.RED_PEPPER))
                .id(pWriter, "kaleidoscope_cookery:chili_ristra");

        shaped(ModItems.STRUNG_MUSHROOMS.get())
                .patterns("aa","aa","aa")
                .define('a', IHelper.notRotten(Items.BROWN_MUSHROOM))
                .id(pWriter, "kaleidoscope_cookery:strung_mushrooms");

        anvil(KTCItems.KITCHEN_SHOVEL_HEAD.get(), TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.INGOT).get())
                .rule(ForgeRule.HIT_LAST, ForgeRule.HIT_SECOND_LAST, ForgeRule.UPSET_THIRD_LAST)
                .tier(3)
                .applyForgingBonus()
                .id(pWriter, "ktfcc:anvil/kitchen_shovel_head");

        advancedShaped(ItemStackProvider.of(new ItemStack(ModItems.KITCHEN_SHOVEL.get()), CopyForgingBonusModifier.INSTANCE), 0, 1)
                .patterns(" a", "b ")
                .define('a', KTCItems.KITCHEN_SHOVEL_HEAD.get())
                .define('b', STICK)
                .id(pWriter, "kaleidoscope_cookery:kitchen_shovel");

        anvil(KTCItems.IRON_KITCHEN_KNIFE_HEAD.get(), TFCItems.METAL_ITEMS.get(Metal.WROUGHT_IRON).get(Metal.ItemType.INGOT).get())
                .rule(ForgeRule.HIT_LAST, ForgeRule.UPSET_SECOND_LAST, ForgeRule.UPSET_THIRD_LAST)
                .tier(3)
                .id(pWriter, "ktfcc:anvil/iron_kitchen_knife_head");

        advancedShaped(ItemStackProvider.of(new ItemStack(ModItems.IRON_KITCHEN_KNIFE.get()), CopyForgingBonusModifier.INSTANCE), 0, 1)
                .patterns(" a", "b ")
                .define('a', KTCItems.IRON_KITCHEN_KNIFE_HEAD.get())
                .define('b', STICK)
                .id(pWriter, "kaleidoscope_cookery:iron_kitchen_knife");

        welding(
                ModItems.DIAMOND_KITCHEN_KNIFE.get(),
                ModItems.IRON_KITCHEN_KNIFE.get(),
                Utils.getItem("tfc:powder/diamond")
        ).copyBest().tier(4).id(pWriter, "kaleidoscope_cookery:welding/diamond_kitchen_knife");

        List<String> woodenTypes = List.of(
                "oak",
                "spruce",
                "acacia",
                "birch",
                "mangrove"
        );
        for (String type: woodenTypes) {
            shaped(Utils.getItem("kaleidoscope_cookery:cook_stool_" + type))
                    .patterns("aaa", "a a")
                    .define('a', Utils.getItem("tfc:wood/planks/"+type))
                    .id(pWriter, "ktfcc:cook_stool_"+type);

            shaped(Utils.getItem("kaleidoscope_cookery:chair_" + type))
                    .patterns("b  ", "aaa", "b b")
                    .define('a', Utils.getItem("tfc:wood/planks/"+type+"_slab"))
                    .define('b', Utils.getItem("tfc:wood/fence/"+type))
                    .id(pWriter, "ktfcc:chair_"+type);

            shaped(Utils.getItem("kaleidoscope_cookery:table_" + type))
                    .patterns("aaa", "b b")
                    .define('a', Utils.getItem("tfc:wood/planks/"+type+"_slab"))
                    .define('b', Utils.getItem("tfc:wood/fence/"+type))
                    .id(pWriter, "ktfcc:table_"+type);
        }

        choppingBoard(IHelper.notRotten(AllTags.Items.SALMON), "kaleidoscope_cookery:salmon")
                .addResult(ModItems.SASHIMI.get(), 2)
                .id(pWriter, "kaleidoscope_cookery:chopping_board/sashimi_from_salmon");

        choppingBoard(IHelper.notRotten(AllTags.Items.TROPICAL_FISH), "kaleidoscope_cookery:sashimi")
                .addResult(ModItems.SASHIMI.get(), 2)
                .id(pWriter, "kaleidoscope_cookery:chopping_board/sashimi_from_tropical_fish");

        choppingBoard(IHelper.notRotten(AllTags.Items.COD), "kaleidoscope_cookery:cod")
                .addResult(ModItems.SASHIMI.get(), 2)
                .id(pWriter, "kaleidoscope_cookery:chopping_board/sashimi_from_cod");

        choppingBoard(IHelper.notRotten(AllTags.Items.MUTTON), "kaleidoscope_cookery:raw_lamb_chops")
                .addResult(ModItems.RAW_LAMB_CHOPS.get(), 2)
                .id(pWriter, "kaleidoscope_cookery:chopping_board/raw_lamb_chops");

        choppingBoard(IHelper.notRotten(AllTags.Items.COOKED_MUTTON), "kaleidoscope_cookery:cooked_lamb_chops")
                .addResult(ModItems.COOKED_LAMB_CHOPS.get(), 2)
                .id(pWriter, "kaleidoscope_cookery:chopping_board/cooked_lamb_chops");

        choppingBoard(IHelper.notRotten(AllTags.Items.BEEF), "kaleidoscope_cookery:raw_cow_offal")
                .addResult(ModItems.RAW_COW_OFFAL.get(), 2)
                .id(pWriter, "kaleidoscope_cookery:chopping_board/raw_cow_offal");

        choppingBoard(IHelper.notRotten(AllTags.Items.COOKED_BEEF), "kaleidoscope_cookery:cooked_cow_offal")
                .addResult(ModItems.COOKED_COW_OFFAL.get(), 2)
                .id(pWriter, "kaleidoscope_cookery:chopping_board/cooked_cow_offal");

        choppingBoard(IHelper.notRotten(AllTags.Items.PORK), "kaleidoscope_cookery:raw_pork_belly")
                .addResult(ModItems.RAW_PORK_BELLY.get(), 2)
                .id(pWriter, "kaleidoscope_cookery:chopping_board/raw_pork_belly");

        choppingBoard(IHelper.notRotten(AllTags.Items.COOKED_PORK), "kaleidoscope_cookery:cooked_pork_belly")
                .addResult(ModItems.COOKED_PORK_BELLY.get(), 2)
                .id(pWriter, "kaleidoscope_cookery:chopping_board/cooked_pork_belly");

        choppingBoard(IHelper.notRotten(Utils.getItem("tfc:food/rabbit")), "kaleidoscope_cookery:raw_rabbit")
                .addResult(ModItems.RAW_CUT_SMALL_MEATS.get(), 3)
                .addResult(Items.BONE)
                .id(pWriter, "ktfcc:chopping_board/raw_rabbit");

        choppingBoard(IHelper.notRotten(Utils.getItem("tfc:food/fox")), "kaleidoscope_cookery:raw_rabbit")
                .addResult(ModItems.RAW_CUT_SMALL_MEATS.get(), 3)
                .addResult(Items.BONE)
                .id(pWriter, "ktfcc:chopping_board/raw_fox");

        choppingBoard(IHelper.notRotten(Utils.getItem("minecraft:cooked_rabbit")), "kaleidoscope_cookery:cooked_rabbit")
                .addResult(ModItems.COOKED_CUT_SMALL_MEATS.get(), 3)
                .addResult(Items.BONE)
                .id(pWriter, "ktfcc:chopping_board/cooked_rabbit");

        choppingBoard(IHelper.notRotten(Utils.getItem("tfc:food/cooked_fox")), "kaleidoscope_cookery:cooked_rabbit")
                .addResult(ModItems.COOKED_CUT_SMALL_MEATS.get(), 3)
                .addResult(Items.BONE)
                .id(pWriter, "ktfcc:chopping_board/cooked_fox");

        choppingBoard(IHelper.notRotten(AllTags.Items.COOKED_CHICKEN_TYPE), "kaleidoscope_cookery:cooked_chicken")
                .addResult(ModItems.COOKED_CUT_SMALL_MEATS.get(), 2)
                .id(pWriter, "ktfcc:chopping_board/cooked_chicken");

        shapeless(ModItems.RAW_MEATBALL.get())
                .addIngredients(RAW_MEATS, 2)
                .addIngredient(VEGETABLES)
                .id(pWriter, "kaleidoscope_cookery:raw_meatball");

        heating(ModItems.RAW_LAMB_CHOPS.get(), 200)
                .outputItem(ModItems.COOKED_LAMB_CHOPS.get(), CopyFoodModifier.INSTANCE)
                .id(pWriter, "ktfcc:heating/raw_lamb_chops");

        heating(ModItems.RAW_COW_OFFAL.get(), 200)
                .outputItem(ModItems.COOKED_COW_OFFAL.get(), CopyFoodModifier.INSTANCE)
                .id(pWriter, "ktfcc:heating/raw_cow_offal");

        heating(ModItems.RAW_PORK_BELLY.get(), 200)
                .outputItem(ModItems.COOKED_PORK_BELLY.get(), CopyFoodModifier.INSTANCE)
                .id(pWriter, "ktfcc:heating/raw_pork_belly");

        heating(ModItems.RAW_CUT_SMALL_MEATS.get(), 200)
                .outputItem(ModItems.COOKED_CUT_SMALL_MEATS.get(), CopyFoodModifier.INSTANCE)
                .id(pWriter, "ktfcc:heating/raw_cut_small_meats");

        heating(ModItems.RAW_MEATBALL.get(), 200)
                .outputItem(ModItems.COOKED_MEATBALL.get(), CopyFoodModifier.INSTANCE)
                .id(pWriter, "ktfcc:heating/raw_meatball");

        heating(ModItems.STUFFED_DOUGH_FOOD.get(), 200)
                .outputItem(ModItems.SAMSA.get(), CopyFoodModifier.INSTANCE)
                .id(pWriter, "ktfcc:heating/stuffed_dough_food");

        shapeless(ModItems.COOKED_RICE.get())
                .addIngredient(IHelper.notRotten(TFCItems.FOOD.get(Food.COOKED_RICE).get()))
                .addIngredient(Items.BOWL)
                .id(pWriter, "ktfcc:cooked_rice");

        for (int i = 1; i <= 9; i++) {
            stockpot(TFCItems.FOOD.get(Food.COOKED_RICE).get(), i)
                    .addIngredients(RICE_GRAIN, i)
                    .finishedBubbleColor(15328219)
                    .finishedTexture("kaleidoscope_cookery:stockpot/rice_finished")
                    .emptyCarrier()
                    .id(pWriter, "kaleidoscope_cookery:stockpot/rice_"+i);
        }

        pot(ModItems.EGG_FRIED_RICE.get())
                .addIngredients(EGGS, 2)
                .addIngredient(Utils.getItem("tfc:food/cooked_rice"))
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/egg_fried_rice");

        pot(ModItems.SCRAMBLE_EGG_WITH_TOMATOES.get())
                .addIngredients(EGGS, 3)
                .addIngredients(TOMATO, 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/scramble_egg_with_tomatoes");

        pot(ModItems.BRAISED_BEEF.get())
                .addIngredients(RAW_BEEF, 3)
                .addIngredients(CHILI, 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/braised_beef");

        pot(ModItems.STIR_FRIED_PORK_WITH_PEPPERS.get())
                .addIngredients(GREEN_PEPPER, 3)
                .addIngredients(RAW_PORK, 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/stir_fried_pork_with_peppers");

        pot(ModItems.SWEET_AND_SOUR_PORK.get())
                .addIngredients(SUGAR, 4)
                .addIngredients(RAW_PORK, 2)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/sweet_and_sour_pork");

        stockpot(ModItems.PORK_BONE_SOUP.get())
                .addIngredient(Items.BONE)
                .addIngredient(RAW_PORK)
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/pork_bone_soup");

        stockpot(ModItems.SEAFOOD_MISO_SOUP.get())
                .addIngredient(RAW_FISH)
                .addIngredient(IHelper.notRotten(TFCItems.FOOD.get(Food.DRIED_KELP).get()))
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/seafood_miso_soup");

        stockpot(ModItems.LAMB_AND_RADISH_SOUP.get())
                .addIngredient(CARROT)
                .addIngredient(RAW_MUTTON)
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/lamb_and_radish_soup");

        stockpot(ModItems.BRAISED_BEEF_WITH_POTATOES.get())
                .addIngredient(POTATO)
                .addIngredient(RAW_BEEF)
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/braised_beef_with_potatoes");

        stockpot(ModItems.WILD_MUSHROOM_RABBIT_SOUP.get())
                .addIngredient(IHelper.notRotten(AllTags.Items.RABBIT))
                .addIngredient(IHelper.notRotten(Tags.Items.MUSHROOMS))
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/wild_mushroom_rabbit_soup");

        stockpot(ModItems.PUFFERFISH_SOUP.get())
                .addIngredient(Items.PUFFERFISH)
                .addIngredient(IHelper.notRotten(TFCItems.FOOD.get(Food.DRIED_KELP).get()))
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/pufferfish_soup");

        stockpot(ModItems.BORSCHT.get())
                .addIngredient(RAW_BEEF)
                .addIngredients(TOMATO, 2)
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/borscht");

        stockpot(ModItems.BEEF_MEATBALL_SOUP.get())
                .addIngredients(IHelper.notRotten(ModItems.RAW_COW_OFFAL.get()), 2)
                .addIngredient(VEGETABLES)
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/beef_meatball_soup");

        stockpot(ModItems.CHICKEN_AND_MUSHROOM_STEW.get())
                .addIngredient(RAW_CHICKEN_MEAT)
                .addIngredient(IHelper.notRotten(Tags.Items.MUSHROOMS))
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/chicken_and_mushroom_stew");

        stockpot(ModItems.BEEF_NOODLE.get())
                .addIngredient(RAW_BEEF)
                .addIngredients(RAW_NODDLES, 2)
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/beef_noodle");

        stockpot(ModItems.HUI_NOODLE.get())
                .addIngredient(RAW_MUTTON)
                .addIngredients(RAW_NODDLES, 2)
                .addIngredient(IHelper.notRotten(TagCommon.COOKED_EGGS))
                .addIngredient(VEGETABLES)
                .id(pWriter, "kaleidoscope_cookery:stockpot/hui_noodle");

        stockpot(ModItems.UDON_NOODLE.get())
                .addIngredients(RAW_MEATS, 2)
                .addIngredient(IHelper.notRotten(TagCommon.COOKED_EGGS))
                .addIngredients(VEGETABLES, 2)
                .addIngredients(RAW_NODDLES, 3)
                .addIngredient(SALT)
                .id(pWriter, "kaleidoscope_cookery:stockpot/udon_noodle");

        pot(Utils.getItem("kaleidoscope_cookery:fondant_pie"))
                .addIngredients(SUGAR, 3)
                .addIngredient(IHelper.notRotten(Items.PUMPKIN_PIE))
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/fondant_pie");

        pot(Utils.getItem("kaleidoscope_cookery:dongpo_pork"))
                .addIngredients(Items.BAMBOO, 3)
                .addIngredients(RAW_PORK, 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/dongpo_pork");

        pot(Utils.getItem("kaleidoscope_cookery:spicy_chicken"))
                .addIngredients(CHILI, 3)
                .addIngredients(RAW_CHICKEN_MEAT, 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/spicy_chicken");

        pot(Utils.getItem("kaleidoscope_cookery:pan_seared_knight_steak"))
                .addIngredient(Items.BONE)
                .addIngredients(IHelper.notRotten(TFCTags.Items.FRUITS), 2)
                .addIngredients(RAW_BEEF, 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/pan_seared_knight_steak");

        pot(Utils.getItem("kaleidoscope_cookery:stargazy_pie"))
                .addIngredient(IHelper.notRotten(Items.PUMPKIN_PIE))
                .addIngredients(RAW_FISH, 2)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/stargazy_pie");

        pot(Utils.getItem("kaleidoscope_cookery:crystal_lamb_chop"))
                .addIngredient(TFCItems.GEMS.get(Ore.AMETHYST).get())
                .addIngredients(RAW_MUTTON, 2)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/crystal_lamb_chop");

        pot(Utils.getItem("kaleidoscope_cookery:blaze_lamb_chop"))
                .addIngredient(Items.BLAZE_POWDER)
                .addIngredients(RAW_MUTTON, 2)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/blaze_lamb_chop");

        pot(Utils.getItem("kaleidoscope_cookery:frost_lamb_chop"))
                .addIngredient(Items.BLUE_ICE)
                .addIngredients(RAW_MUTTON, 2)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/frost_lamb_chop");

        pot(Utils.getItem("kaleidoscope_cookery:candied_potato"))
                .addIngredients(SUGAR, 3)
                .addIngredients(POTATO, 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/candied_potato");

        pot(Utils.getItem("kaleidoscope_cookery:stuffed_tiger_skin_pepper"))
                .addIngredients(GREEN_PEPPER, 3)
                .addIngredients(IHelper.notRotten(ModItems.RAW_CUT_SMALL_MEATS.get()), 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/stuffed_tiger_skin_pepper");

        pot(Utils.getItem("kaleidoscope_cookery:spicy_rabbit_head"))
                .addIngredients(CHILI, 3)
                .addIngredients(IHelper.notRotten(AllTags.Items.RABBIT), 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/spicy_rabbit_head");

        pot(Utils.getItem("kaleidoscope_cookery:fried_caterpillar"))
                .addIngredients(IHelper.notRotten(ModItems.CATERPILLAR), 3)
                .addIngredients(FLOUR, 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/fried_caterpillar");

        pot(Utils.getItem("kaleidoscope_cookery:braised_pork_ribs"))
                .addIngredients(IHelper.notRotten(ModItems.RAW_PORK_BELLY.get()), 4)
                .addIngredients(Items.BONE, 4)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/braised_pork_ribs");

        pot(Utils.getItem("kaleidoscope_cookery:oil_splashed_fish"))
                .addIngredient(RAW_FISH)
                .addIngredients(CHILI, 2)
                .addIngredient(SALT)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/oil_splashed_fish");

        stockpot(Utils.getItem("kaleidoscope_cookery:dough_drop_soup"))
                .addIngredients(FLOUR, 2)
                .addIngredients(VEGETABLES, 4)
                .id(pWriter, "kaleidoscope_cookery:stockpot/dough_drop_soup");

        stockpot(Utils.getItem("kaleidoscope_cookery:numbing_spicy_chicken"))
                .addIngredients(CHILI, 3)
                .addIngredients(RAW_CHICKEN_MEAT, 3)
                .id(pWriter, "kaleidoscope_cookery:stockpot/numbing_spicy_chicken");

        stockpot(Utils.getItem("kaleidoscope_cookery:spicy_blood_stew"))
                .addIngredients(IHelper.notRotten(AllTags.Items.RED_PEPPER), 3)
                .addIngredients(RAW_PORK, 3)
                .id(pWriter, "kaleidoscope_cookery:stockpot/spicy_blood_stew");

        stockpot(Utils.getItem("kaleidoscope_cookery:brown_mushroom_pot_soup"))
                .addIngredients(IHelper.notRotten(Items.BROWN_MUSHROOM), 6)
                .carrier(Utils.getItem("tfc:ceramic/vessel"))
                .id(pWriter, "kaleidoscope_cookery:stockpot/brown_mushroom_pot_soup");

        stockpot(Utils.getItem("kaleidoscope_cookery:red_mushroom_pot_soup"))
                .addIngredients(IHelper.notRotten(Items.RED_MUSHROOM), 6)
                .carrier(Utils.getItem("tfc:ceramic/vessel"))
                .id(pWriter, "kaleidoscope_cookery:stockpot/red_mushroom_pot_soup");

        stockpot(Utils.getItem("kaleidoscope_cookery:warped_fungus_pot_soup"))
                .addIngredients(IHelper.notRotten(Items.WARPED_FUNGUS), 6)
                .carrier(Utils.getItem("tfc:ceramic/vessel"))
                .id(pWriter, "kaleidoscope_cookery:stockpot/warped_fungus_pot_soup");

        stockpot(Utils.getItem("kaleidoscope_cookery:crimson_fungus_pot_soup"))
                .addIngredients(IHelper.notRotten(Items.CRIMSON_FUNGUS), 6)
                .carrier(Utils.getItem("tfc:ceramic/vessel"))
                .id(pWriter, "kaleidoscope_cookery:stockpot/crimson_fungus_pot_soup");

        stockpot(Utils.getItem("kaleidoscope_cookery:buddha_jumps_over_the_wall"))
                .addIngredients(EGGS, 2)
                .addIngredients(IHelper.notRotten(AllTags.Items.KELP), 2)
                .addIngredients(IHelper.notRotten(TFCTags.Items.FRUITS), 2)
                .addIngredient(RAW_FISH)
                .addIngredient(RAW_MEATS)
                .addIngredient(VEGETABLES)
                .carrier(Utils.getItem("tfc:ceramic/vessel"))
                .id(pWriter, "kaleidoscope_cookery:stockpot/buddha_jumps_over_the_wall");

        heating(KTCItems.UNFIRED_CUP.get(), 1399)
                .outputItem(ModItems.EMPTY_CUP.get())
                .id(pWriter, "ktfcc:heating/unfired_cup");

        shapeless(KTCItems.UNFIRED_CUP.get())
                .addIngredient(TFCItems.UNFIRED_FLOWER_POT.get())
                .id(pWriter, "ktfcc:unfired_cup");

        shapeless(Items.CLAY_BALL, 5)
                .addIngredient(KTCItems.UNFIRED_ENAMEL_BASIN)
                .id(pWriter, "ktfcc:unfired_enamel_basin_to_clay");

        shapeless(Items.CLAY_BALL, 2)
                .addIngredient(KTCItems.UNFIRED_CUP)
                .id(pWriter, "ktfcc:unfired_cup_to_clay");

        shaped(ModItems.FARMER_CHEST_PLATE.get())
                .patterns("a a", "aba", "aaa")
                .define('a', IRON_CHAIN)
                .define('b', Items.LEATHER_CHESTPLATE)
                .id(pWriter, "kaleidoscope_cookery:farmer_chest_plate");

        shaped(ModItems.FARMER_LEGGINGS.get())
                .patterns("aba", "a a", "a a")
                .define('a', IRON_CHAIN)
                .define('b', Items.LEATHER_LEGGINGS)
                .id(pWriter, "kaleidoscope_cookery:farmer_leggings");

        shaped(ModItems.FARMER_BOOTS.get())
                .patterns("a a", "aba")
                .define('a', IRON_CHAIN)
                .define('b', Items.LEATHER_BOOTS)
                .id(pWriter, "kaleidoscope_cookery:farmer_boots");

        steamer(KTCItems.TEA_LEAVES.get(Tea.TIEGUANYIN).get())
                .ingredient(KTCItems.TEA_TREE_LEAVES.get(Tea.OOLONG).get())
                .id(pWriter, "ktfcc:steamer/tieguanyin");

        steamer(KTCItems.TEA_LEAVES.get(Tea.BILUOCHUN).get())
                .ingredient(KTCItems.TEA_TREE_LEAVES.get(Tea.BILUOCHUN).get())
                .id(pWriter, "ktfcc:steamer/biluochun");

        pot(ModItems.STICKY_CANDY.get())
                .addIngredient(SUGAR)
                .addIngredient(DOUGH)
                .id(pWriter, "kaleidoscope_cookery:pot/sticky_candy");

        for (int i = 1; i <= 9; i++) {
            pot(ModItems.STICKY_RICE_CAKE.get())
                    .addIngredients(IHelper.notRotten(Utils.getItem("tfc:food/cooked_rice")), i)
                    .id(pWriter, "kaleidoscope_cookery:pot/cooked_rice_to_sticky_rice_cake_"+i);
        }

        shapeless(Utils.getItem("kaleidoscope_cookery:raw_bamboo_tube_rice"))
                .addIngredient(Items.BAMBOO)
                .addIngredient(RICE_GRAIN)
                .addIngredient(RAW_MEATS)
                .id(pWriter, "kaleidoscope_cookery:raw_bamboo_tube_rice");

        heating(Utils.getItem("kaleidoscope_cookery:raw_bamboo_tube_rice"), 200)
                .outputItem(ModItems.BAMBOO_TUBE_RICE.get(), CopyFoodModifier.INSTANCE)
                .id(pWriter, "ktfcc:heating/raw_bamboo_tube_rice");

        heating(ModItems.BAMBOO_TUBE_RICE.get(), 900)
                .id(pWriter, "ktfcc:heating/bamboo_tube_rice");

        steamer(ModItems.ZONGZI.get())
                .ingredient(IHelper.notRotten(ModItems.RAW_ZONGZI.get()))
                .id(pWriter, "ktfcc:steamer/zongzi");

        stockpot(ModItems.LABA_CONGEE.get())
                .addIngredient(RICE_GRAIN)
                .addIngredient(IHelper.notRotten(TFCItems.FOOD.get(Food.RYE_GRAIN).get()))
                .addIngredient(IHelper.notRotten(TFCItems.FOOD.get(Food.WHEAT_GRAIN).get()))
                .addIngredient(IHelper.notRotten(TFCItems.FOOD.get(Food.GREEN_BEAN).get()))
                .addIngredient(IHelper.notRotten(TFCItems.FOOD.get(Food.SOYBEAN).get()))
                .addIngredient(IHelper.notRotten(TFCItems.FOOD.get(Food.MAIZE_GRAIN).get()))
                .addIngredient(IHelper.notRotten(TFCItems.FOOD.get(Food.PEANUT).get()))
                .addIngredients(SUGAR, 2)
                .id(pWriter, "kaleidoscope_cookery:stockpot/laba_congee");

        pot(ModItems.HOT_DRY_NOODLES.get())
                .addIngredients(CHILI, 3)
                .addIngredients(RAW_NODDLES, 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:stockpot/hot_dry_noodles");

        shapeless(Utils.getItem("kaleidoscope_cookery:nether_style_sashimi"))
                .addIngredient(IHelper.notRotten(Items.CRIMSON_FUNGUS))
                .addIngredient(IHelper.notRotten(Items.WARPED_FUNGUS))
                .addIngredients(SASHIMI, 4)
                .addIngredient(Items.BOWL)
                .id(pWriter, "kaleidoscope_cookery:nether_style_sashimi");

        shapeless(Utils.getItem("kaleidoscope_cookery:end_style_sashimi"))
                .addIngredients(IHelper.notRotten(Items.CHORUS_FRUIT), 3)
                .addIngredients(SASHIMI, 4)
                .addIngredient(Items.BOWL)
                .id(pWriter, "kaleidoscope_cookery:end_style_sashimi");

        shapeless(Utils.getItem("kaleidoscope_cookery:desert_style_sashimi"))
                .addIngredients(IHelper.notRotten(TFCBlocks.PLANTS.get(Plant.SAGUARO_FRUIT).get()), 2)
                .addIngredients(SASHIMI, 4)
                .addIngredient(Items.BOWL)
                .id(pWriter, "kaleidoscope_cookery:desert_style_sashimi");

        shapeless(Utils.getItem("kaleidoscope_cookery:tundra_style_sashimi"))
                .addIngredients(ItemTags.FLOWERS, 2)
                .addIngredients(SASHIMI, 4)
                .addIngredient(Items.BOWL)
                .id(pWriter, "kaleidoscope_cookery:tundra_style_sashimi");

        shapeless(Utils.getItem("kaleidoscope_cookery:cold_style_sashimi"))
                .addIngredients(Items.SNOWBALL, 3)
                .addIngredients(SASHIMI, 4)
                .addIngredient(Items.BOWL)
                .id(pWriter, "kaleidoscope_cookery:cold_style_sashimi");

        for (int i = 1; i <= 9; i++) {
            stockpot(ModItems.SHENGJIAN_MANTOU.get(), i)
                    .addIngredients(IHelper.notRotten(ModItems.STUFFED_DOUGH_FOOD.get()), i)
                    .emptyCarrier()
                    .id(pWriter, "kaleidoscope_cookery:stockpot/shengjian_mantou_count_"+i);
        }

        shapeless(Utils.getItem("kaleidoscope_cookery:cold_cut_ham_slices"))
                .addIngredients(IHelper.notRotten(ModItems.COOKED_PORK_BELLY.get()), 8)
                .addIngredient(Items.BOWL)
                .id(pWriter, "kaleidoscope_cookery:cold_cut_ham_slices");

        shapeless(Utils.getItem("kaleidoscope_cookery:cold_roasted_meat"))
                .addIngredients(IHelper.notRotten(AllTags.Items.COOKED_BEEF), 3)
                .addIngredient(Items.BOWL)
                .id(pWriter, "kaleidoscope_cookery:cold_roasted_meat");

        shapeless(ModItems.SCRAMBLE_EGG_WITH_TOMATOES_RICE_BOWL.get())
                .addIngredient(IHelper.notRotten(ModItems.SCRAMBLE_EGG_WITH_TOMATOES.get()))
                .addIngredient(COOKED_RICE)
                .id(pWriter, "kaleidoscope_cookery:scramble_egg_with_tomatoes_rice_bowl");

        shapeless(ModItems.BRAISED_BEEF_RICE_BOWL.get())
                .addIngredient(IHelper.notRotten(ModItems.BRAISED_BEEF.get()))
                .addIngredient(COOKED_RICE)
                .id(pWriter, "kaleidoscope_cookery:braised_beef_rice_bowl");

        shapeless(ModItems.STIR_FRIED_PORK_WITH_PEPPERS_RICE_BOWL.get())
                .addIngredient(IHelper.notRotten(ModItems.STIR_FRIED_PORK_WITH_PEPPERS.get()))
                .addIngredient(COOKED_RICE)
                .id(pWriter, "kaleidoscope_cookery:stir_fried_pork_with_peppers_rice_bowl");

        shapeless(ModItems.SWEET_AND_SOUR_PORK_RICE_BOWL.get())
                .addIngredient(IHelper.notRotten(ModItems.SWEET_AND_SOUR_PORK.get()))
                .addIngredient(COOKED_RICE)
                .id(pWriter, "kaleidoscope_cookery:sweet_and_sour_pork_rice_bowl");

        shapeless(ModItems.FISH_FLAVORED_SHREDDED_PORK_RICE_BOWL.get())
                .addIngredient(IHelper.notRotten(ModItems.FISH_FLAVORED_SHREDDED_PORK.get()))
                .addIngredient(COOKED_RICE)
                .id(pWriter, "kaleidoscope_cookery:fish_flavored_shredded_pork_rice_bowl");

        barrelSealed(20)
                .inputFluid(SizedFluidIngredient.of(Utils.getFluid("tfc:lye"), 10))
                .inputItem(AllTags.Items.LOTUS)
                .outputItem(KTCItems.ZONGZI_LEAVES.get())
                .id(pWriter, "ktfcc:barrel_sealed/zongzi_leaves");

        shapeless(ModItems.RAW_ZONGZI.get())
                .addIngredient(KTCItems.ZONGZI_LEAVES.get())
                .addIngredient(RICE_GRAIN)
                .addIngredient(RAW_MEATS)
                .id(pWriter, "kaleidoscope_cookery:raw_zongzi");

        steamer(ModItems.QINGTUAN.get())
                .ingredient(IHelper.notRotten(KTCItems.RAW_QINGTUAN.get()))
                .id(pWriter, "kaleidoscope_cookery:steamer/qingtuan");

        shapeless(KTCItems.RAW_QINGTUAN.get())
                .addIngredient(FLOUR)
                .addIngredient(EGGS)
                .addIngredient(KTCItems.MUGWORT_LEAVES.get())
                .addIngredient(IHelper.waterDrinkItem())
                .id(pWriter, "ktfcc:raw_qingtuan");

        shapeless(KTCItems.RAW_DUMPLING.get())
                .addIngredient(IHelper.notRotten(ModItems.STUFFED_DOUGH_FOOD.get()))
                .id(pWriter, "ktfcc:raw_dumpling");

        steamer(ModItems.DUMPLING.get())
                .ingredient(IHelper.notRotten(KTCItems.RAW_DUMPLING.get()))
                .id(pWriter, "ktfcc:steamer/dumpling");

        pot(ModItems.DONKEY_BURGER.get())
                .addIngredients(CHILI, 2)
                .addIngredients(DOUGH, 2)
                .addIngredients(IHelper.notRotten(TFCItems.FOOD.get(Food.HORSE_MEAT).get()), 2)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/donkey_burger");

        pot(Utils.getItem("kaleidoscope_cookery:fried_spring_roll"))
                .addIngredients(FLOUR, 2)
                .addIngredients(RAW_PORK, 2)
                .addIngredients(VEGETABLES, 2)
                .id(pWriter, "kaleidoscope_cookery:pot/fried_spring_roll");

        choppingBoard(IHelper.notRotten(AllTags.Items.CHICKEN_TYPE), "kaleidoscope_cookery:raw_chicken")
                .addResult(ModItems.RAW_CUT_SMALL_MEATS.get(), 2)
                .id(pWriter, "kaleidoscope_cookery:chopping_board/raw_cut_small_meats_from_chicken");

        pot(ModItems.FISH_FLAVORED_SHREDDED_PORK.get())
                .addIngredients(RAW_PORK, 3)
                .addIngredients(IHelper.notRotten(AllTags.Items.MATURE_PEPPER), 3)
                .bowlCarrier()
                .id(pWriter, "kaleidoscope_cookery:pot/fish_flavored_shredded_pork");

        shaped(ModItems.BAMBOO_TRAY.get())
                .patterns(" a ", "aba", " a ")
                .define('a', Items.BAMBOO)
                .define('b', Items.BAMBOO_TRAPDOOR)
                .id(pWriter, "kaleidoscope_cookery:bamboo_tray");

        dryingBambooTray(KTCItems.TEA_LEAVES.get(Tea.OOLONG).get())
                .ingredient(KTCItems.TEA_TREE_LEAVES.get(Tea.OOLONG).get())
                .id(pWriter, "ktfcc:bamboo_tray/oolong_tea_leaves");

        dryingBambooTray(KTCItems.TEA_LEAVES.get(Tea.BLACK).get())
                .ingredient(KTCItems.TEA_TREE_LEAVES.get(Tea.BILUOCHUN).get())
                .id(pWriter, "ktfcc:bamboo_tray/black_tea_leaves");

        shaped(ModItems.TEA_BANNER.get())
                .patterns("ab", "c ")
                .define('a', TFCTags.Items.SEWING_LIGHT_CLOTH)
                .define('b', Items.RED_DYE)
                .define('c', STICK)
                .id(pWriter, "kaleidoscope_cookery:tea_banner");

        shaped(ModItems.LONG_BENCH.get())
                .patterns("aaa", "bcb")
                .define('a', TFCTags.Items.LUMBER)
                .define('b', ItemTags.WOODEN_FENCES)
                .define('c', STICK)
                .id(pWriter, "kaleidoscope_cookery:long_bench");

        shaped(ModItems.EIGHT_IMMORTALS_TABLE.get())
                .patterns("aba", "bbb", "aba")
                .define('a', ItemTags.WOODEN_FENCES)
                .define('b', TFCTags.Items.LUMBER)
                .id(pWriter, "kaleidoscope_cookery:eight_immortals_table");

        shaped(ModItems.RED_LANTERN.get())
                .patterns("aba", "cdc", "aca")
                .define('a', Items.PAPER)
                .define('b', Tags.Items.CHAINS)
                .define('c', Items.RED_DYE)
                .define('d', TFCBlocks.CANDLE.get())
                .id(pWriter, "kaleidoscope_cookery:red_lantern");

        for (int i = 1; i <= 4; i++) {
            stockpot(ModItems.TEA_EGG.get(), i)
                    .addIngredients(EGGS, i)
                    .addIngredients(AllTags.Items.TEA_LEAVES, i)
                    .id(pWriter, "kaleidoscope_cookery:stockpot/tea_egg_count_"+i);
        }

        for (int i = 1; i <= 9; i++) {
            stockpot(ModItems.CLAY_POT_MILK_TEA.get(), i)
                    .addIngredients(TagMod.TEA_BAGS, i)
                    .soupBase("minecraft:milk")
                    .carrier(Utils.getItem("tfc:ceramic/vessel"))
                    .id(pWriter, "kaleidoscope_cookery:stockpot/clay_pot_milk_tea_count_"+i);
        }

        shapeless(ModItems.TIEGUANYIN_TEA_BAG.get())
                .addIngredients(KTCItems.TEA_LEAVES.get(Tea.TIEGUANYIN).get(), 8)
                .addIngredient(TFCTags.Items.SEWING_LIGHT_CLOTH)
                .id(pWriter, "kaleidoscope_cookery:tieguanyin_tea_bag");

        shapeless(ModItems.BILUOCHUN_TEA_BAG.get())
                .addIngredients(KTCItems.TEA_LEAVES.get(Tea.BILUOCHUN).get(), 8)
                .addIngredient(TFCTags.Items.SEWING_LIGHT_CLOTH)
                .id(pWriter, "kaleidoscope_cookery:biluochun_tea_bag");

        shapeless(ModItems.OOLONG_TEA_BAG.get())
                .addIngredients(KTCItems.TEA_LEAVES.get(Tea.OOLONG).get(), 8)
                .addIngredient(TFCTags.Items.SEWING_LIGHT_CLOTH)
                .id(pWriter, "kaleidoscope_cookery:oolong_tea_bag");

        shapeless(ModItems.SAKURA_FUBUKI_TEA_BAG.get())
                .addIngredients(KTCItems.TEA_LEAVES.get(Tea.BLACK).get(), 8)
                .addIngredient(TFCTags.Items.SEWING_LIGHT_CLOTH)
                .id(pWriter, "kaleidoscope_cookery:sakura_fubuki_tea_bag");

        shapeless(ModItems.BARLEY_TEA_BAG.get())
                .addIngredients(KTCItems.TEA_LEAVES.get(Tea.OOLONG).get(), 4)
                .addIngredients(IHelper.notRotten(TFCItems.FOOD.get(Food.BARLEY_GRAIN).get()), 4)
                .addIngredient(TFCTags.Items.SEWING_LIGHT_CLOTH)
                .id(pWriter, "kaleidoscope_cookery:barley_tea_bag");

        shapeless(ModItems.BUTTER_TEA_BAG.get())
                .addIngredients(AllTags.Items.TEA_LEAVES, 8)
                .addIngredient(TFCTags.Items.SEWING_LIGHT_CLOTH)
                .id(pWriter, "kaleidoscope_cookery:butter_tea_bag");

        heating(ModItems.SAMSA.get(), 900)
                .id(pWriter, "ktfcc:heating/samsa");

        //new
        shaped(ModItems.KITCHEN_SHELF.get())
                .patterns(" a ", "aba", " a ")
                .define('a', Tags.Items.CHESTS_WOODEN)
                .define('b', Items.DISPENSER)
                .id(pWriter, "kaleidoscope_cookery:kitchen_shelf");

        shaped(ModItems.RECIPE_BINDER.get())
                .patterns("ab","cb","ab")
                .define('a', Tags.Items.STRINGS)
                .define('b', Items.BOOK)
                .define('c', Items.LEATHER)
                .id(pWriter, "kaleidoscope_cookery:recipe_binder");

        shaped(ModItems.TRANSMUTATION_LUNCH_BAG.get())
                .patterns(" a ", "aba", "aaa")
                .define('a', Items.LEATHER)
                .define('b', Utils.getItem("tfc:gem/amethyst"))
                .id(pWriter, "kaleidoscope_cookery:transmutation_lunch_bag");

        shaped(ModItems.GLOW_BERRY_SKEWER.get())
                .patterns("a", "a", "b")
                .define('a', IHelper.notRotten(Items.GLOW_BERRIES))
                .define('b', STICK)
                .id(pWriter, "kaleidoscope_cookery:glow_berry_skewer");

        shaped(ModItems.SWEET_BERRY_SKEWER.get())
                .patterns("a", "a", "b")
                .define('a', IHelper.notRotten(AllTags.Items.RED_BERRY))
                .define('b', STICK)
                .id(pWriter, "kaleidoscope_cookery:sweet_berry_skewer");

        shaped(ModItems.CHORUS_FRUIT_SKEWER.get())
                .patterns("a", "a", "b")
                .define('a', IHelper.notRotten(Items.CHORUS_FRUIT))
                .define('b', STICK)
                .id(pWriter, "kaleidoscope_cookery:chorus_fruit_skewer");

        shaped(ModItems.APPLE_SKEWER.get())
                .patterns("a", "a", "b")
                .define('a', IHelper.notRotten(AllTags.Items.RED_APPLE))
                .define('b', STICK)
                .id(pWriter, "kaleidoscope_cookery:apple_skewer");

        shaped(ModItems.CATERPILLAR_SKEWER.get())
                .patterns("a", "b")
                .define('a', IHelper.notRotten(ModItems.CATERPILLAR))
                .define('b', STICK)
                .id(pWriter, "kaleidoscope_cookery:caterpillar_skewer");

        shapeless(KTCBlocks.OIL_POT.get())
                .addIngredient(ModItems.OIL_POT.get())
                .id(pWriter, "ktfcc:oil_pot");

    }

    @Override
    public @NotNull String getName() {
        return "recipes";
    }

    public ShapedRecipeBuilder shaped(ItemLike pResult) {
        return this.shaped(pResult, 1);
    }

    public ShapedRecipeBuilder shaped(ItemLike pResult, int pCount) {
        return new ShapedRecipeBuilder(pResult, pCount);
    }

    public AnvilRecipeBuilder anvil(ItemLike output, ItemLike input) {
        return this.anvil(output, 1, input);
    }

    public AnvilRecipeBuilder anvil(ItemLike output, int count, ItemLike input) {
        return this.anvil(ItemStackProvider.of(new ItemStack(output, count)), input);
    }

    public AnvilRecipeBuilder anvil(ItemStackProvider output, ItemLike input) {
        return this.anvil(output, Ingredient.of(input));
    }

    public AnvilRecipeBuilder anvil(ItemStackProvider output, Ingredient input) {
        return new AnvilRecipeBuilder(output, input);
    }

    public WeldingRecipeBuilder welding(ItemLike outputItem, ItemLike firstInput, ItemLike secondInput) {
        return this.welding(outputItem, 1, firstInput, secondInput);
    }

    public WeldingRecipeBuilder welding(ItemLike outputItem, int count, ItemLike firstInput, ItemLike secondInput) {
        return this.welding(ItemStackProvider.of(new ItemStack(outputItem, count)), firstInput, secondInput);
    }

    public WeldingRecipeBuilder welding(ItemStackProvider outputItem, ItemLike firstInput, ItemLike secondInput) {
        return this.welding(outputItem, Ingredient.of(firstInput), Ingredient.of(secondInput));
    }

    public WeldingRecipeBuilder welding(ItemStackProvider outputItem, Ingredient firstInput, Ingredient secondInput) {
        return new WeldingRecipeBuilder(firstInput, secondInput, outputItem);
    }

    public AdvancedShapelessRecipeBuilder advancedShapeless(ItemLike item) {
        return this.advancedShapeless(item, 1);
    }

    public AdvancedShapelessRecipeBuilder advancedShapeless(ItemLike item, int count, ItemStackModifier... modifiers) {
        return this.advancedShapeless(ItemStackProvider.of(new ItemStack(item, count), modifiers));
    }

    public AdvancedShapelessRecipeBuilder advancedShapeless(ItemStackProvider result) {
        return new AdvancedShapelessRecipeBuilder(result);
    }

    public KnappingRecipeBuilder knapping(ItemLike item) {
        return this.knapping(item, 1);
    }

    public KnappingRecipeBuilder knapping(ItemLike item, int count) {
        return new KnappingRecipeBuilder(item, count);
    }

    public HeatingRecipeBuilder heating(ItemLike input, int temperature) {
        return this.heating(Ingredient.of(input), temperature);
    }

    public HeatingRecipeBuilder heating(Ingredient input, int temperature) {
        return new HeatingRecipeBuilder(input, temperature);
    }

    public MillstoneRecipeBuilder millstone(TagKey<Item> input) {
        return this.millstone(Ingredient.of(input));
    }

    public MillstoneRecipeBuilder millstone(ItemLike input) {
        return this.millstone(Ingredient.of(input));
    }

    public MillstoneRecipeBuilder millstone(Ingredient ingredient) {
        return new MillstoneRecipeBuilder(ingredient);
    }

    public ShapelessRecipeBuilder shapeless(ItemLike pResult) {
        return this.shapeless(pResult, 1);
    }

    public ShapelessRecipeBuilder shapeless(ItemLike pResult, int pCount) {
        return new ShapelessRecipeBuilder(pResult, pCount);
    }

    public AdvancedShapedRecipeBuilder advancedShaped(ItemStackProvider result, int row, int column) {
        return new AdvancedShapedRecipeBuilder(result, row, column);
    }

    public ChoppingBoardRecipeBuilder choppingBoard(Ingredient ingredient, String modelId) {
        return this.choppingBoard(ingredient, ResourceLocation.parse(modelId));
    }

    public ChoppingBoardRecipeBuilder choppingBoard(Ingredient ingredient, ResourceLocation modelId) {
        return new ChoppingBoardRecipeBuilder(ingredient, modelId);
    }

    public StockpotRecipeBuilder stockpot(ItemLike result) {
        return this.stockpot(result, 1);
    }

    public StockpotRecipeBuilder stockpot(ItemLike result, int count) {
        return new StockpotRecipeBuilder(result, count);
    }

    public PotRecipeBuilder pot(ItemLike result) {
        return this.pot(result, 1);
    }

    public PotRecipeBuilder pot(ItemLike result, int count) {
        return new PotRecipeBuilder(result, count);
    }

    public SteamerRecipeBuilder steamer(ItemLike result) {
        return this.steamer(result, 1);
    }

    public SteamerRecipeBuilder steamer(ItemLike result, int count) {
        return new SteamerRecipeBuilder(result, count);
    }

    public BarrelRecipeBuilder barrelSealed(int duration) {
        return BarrelRecipeBuilder.sealed(duration);
    }

    public BambooTrayRecipeBuilder dryingBambooTray(ItemLike item) {
        return this.drying(item, 1);
    }

    public BambooTrayRecipeBuilder drying(ItemLike item, int count) {
        return BambooTrayRecipeBuilder.drying(item, count);
    }
}
