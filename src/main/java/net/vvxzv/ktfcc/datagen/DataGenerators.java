package net.vvxzv.ktfcc.datagen;

import net.dries007.tfc.common.recipes.ingredients.TFCIngredients;
import net.dries007.tfc.common.recipes.outputs.ItemStackModifiers;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.vvxzv.ktfcc.KaleidoscopeTFCCookery;
import net.vvxzv.ktfcc.datagen.loot.LootModifierProvider;
import net.vvxzv.ktfcc.datagen.loot.ModLootTablesProvider;
import net.vvxzv.ktfcc.datagen.moddata.FoodEffectProvider;
import net.vvxzv.ktfcc.datagen.moddata.OilProvider;
import net.vvxzv.ktfcc.datagen.moddata.PlateProvider;
import net.vvxzv.ktfcc.datagen.moddata.TeaEffectProvider;
import net.vvxzv.ktfcc.datagen.patchouli.TFCPatchouliDataProvider;
import net.vvxzv.ktfcc.datagen.patchouli.TFCPatchouliZhCnDataProvider;
import net.vvxzv.ktfcc.datagen.patchouli.TFCPatchouliZhDataProvider;
import net.vvxzv.ktfcc.datagen.recipe.AllRecipeProvider;
import net.vvxzv.ktfcc.datagen.recipe.DeleteRecipeProvider;
import net.vvxzv.ktfcc.datagen.tfcdata.TFCClimateDataProvider;
import net.vvxzv.ktfcc.datagen.tfcdata.TFCFoodDataProvider;
import net.vvxzv.ktfcc.datagen.tfcdata.TFCHeatDataProvider;

import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = KaleidoscopeTFCCookery.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenerators {

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void gatherData(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput output = gen.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();
        ExistingFileHelper helper = event.getExistingFileHelper();

        if(event.includeServer()) {
            TFCIngredients.registerIngredientTypes();
            ItemStackModifiers.registerItemStackModifierTypes();
        }

        genData(gen, event.includeServer(), output, lookup, helper);

        gen.addProvider(event.includeClient(), new TFCPatchouliDataProvider(output));
        gen.addProvider(event.includeClient(), new TFCPatchouliZhCnDataProvider(output));
        gen.addProvider(event.includeClient(), new TFCPatchouliZhDataProvider(output, "zh_hk"));
        gen.addProvider(event.includeClient(), new TFCPatchouliZhDataProvider(output, "zh_tw"));
    }

    private static void genData(DataGenerator gen, boolean includeServer, PackOutput output, CompletableFuture<HolderLookup.Provider> lookup, ExistingFileHelper helper) {
        ModBlockTagsProvider blockTagsProvider = new ModBlockTagsProvider(output, lookup, helper);
        gen.addProvider(includeServer, blockTagsProvider);
        gen.addProvider(includeServer, new ModItemTagsProvider(output, lookup, blockTagsProvider.contentsGetter(), helper));
        gen.addProvider(includeServer, new ModLootTablesProvider(output));
        gen.addProvider(includeServer, new LootModifierProvider(output));

        gen.addProvider(includeServer, new TFCHeatDataProvider(output));
        gen.addProvider(includeServer, new TFCFoodDataProvider(output));
        gen.addProvider(includeServer, new TFCClimateDataProvider(output));

        gen.addProvider(includeServer, new FoodEffectProvider(output));
        gen.addProvider(includeServer, new TeaEffectProvider(output));
        gen.addProvider(includeServer, new PlateProvider(output));
        gen.addProvider(includeServer, new OilProvider(output));

        gen.addProvider(includeServer, new AllRecipeProvider(output));
        gen.addProvider(includeServer, new DeleteRecipeProvider(output));
    }
}
