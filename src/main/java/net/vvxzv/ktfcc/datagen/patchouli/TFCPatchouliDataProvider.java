package net.vvxzv.ktfcc.datagen.patchouli;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.vvxzv.ktfcc.common.block.Tea;
import net.vvxzv.ktfcc.common.registry.KTCBlocks;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class TFCPatchouliDataProvider extends PatchouliDataProvider{
    public TFCPatchouliDataProvider(PackOutput pOutput) {
        super(pOutput, "field_guide");
    }

    @Override
    protected void buildData(Consumer<FinishedPatchouliData> data) {
        data.accept(
                new PatchouliDataBuilder(ResourceLocation.fromNamespaceAndPath("tfc", "ktfcc"))
                        .category(
                                "Kaleidoscope TFC Cookery",
                                "An introduction about the mod which is making Kaleidoscope Cookery compatible with TFC",
                                KTCBlocks.WILD_TEA_TREES.get(Tea.OOLONG).get(),
                                20261229
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("wild_plant"),
                                        "Wild Plant",
                                        KTCBlocks.WILD_TEA_TREES.get(Tea.OOLONG).get()
                                )
                                        .addSpotlight(
                                                "Tea Tree",
                                                PatchouliDataBuilder.Text.of("This mod add two kinds of tea tree. ")
                                                        .addThing("Oolong Tea Tree ")
                                                        .add("and ")
                                                        .addThing("Biluochun Tea Tree")
                                                        .br2()
                                                        .add("Wild tea trees grow in forests with a certain temperature and precipitation. ")
                                                        .br2()
                                                        .addChatFormatting("Temperature", ChatFormatting.RED).add(": -8 ~ 35 °C")
                                                        .br()
                                                        .addChatFormatting("Rain", ChatFormatting.BLUE).add(": 160 ~ 420 mm"),
                                                KTCBlocks.TEA_TREES.get(Tea.OOLONG).get()
                                        )
                                        .addSpotlight(
                                                "Mugwort",
                                                PatchouliDataBuilder.Text.of("Wild mugwort grows in forests with a certain temperature and precipitation. ")
                                                        .br2()
                                                        .addChatFormatting("Temperature", ChatFormatting.RED).add(": 0 ~ 35 °C")
                                                        .br()
                                                        .addChatFormatting("Rain", ChatFormatting.BLUE).add(": 110 ~ 420 mm"),
                                                KTCBlocks.MUGWORT.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("shawarma"),
                                        "Shawarma",
                                        ModItems.SHAWARMA_SPIT.get()
                                )
                                        .addSpotlight(
                                                "Shawarma Spit",
                                                PatchouliDataBuilder.Text.of("It needs to be placed on the heat source block and signaled with a redstone to start baking."),
                                                ModItems.SHAWARMA_SPIT.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("fruit_bucket"),
                                        "Fruit Bucket",
                                        ModItems.FRUIT_BASKET.get()
                                )
                                        .addSpotlight(
                                                "Fruit Bucket",
                                                PatchouliDataBuilder.Text.of("It can store 8 group of items, and the types of items that can be stored are the same as chests.")
                                                        .br2()
                                                        .add("You can use it to quickly collect fruits from fruit trees"),
                                                ModItems.FRUIT_BASKET.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("straw_hat"),
                                        "Straw Hat",
                                        ModItems.STRAW_HAT.get()
                                )
                                        .addSpotlight(
                                                "Straw Hat",
                                                PatchouliDataBuilder.Text.of("When worn, breaking grass drops extra straw."),
                                                ModItems.STRAW_HAT.get(), ModItems.STRAW_HAT_FLOWER.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("oil_pot"),
                                        "Oil Pot",
                                        KTCBlocks.OIL_POT.get()
                                )
                                        .addSpotlight(
                                                "Oil Pot",
                                                PatchouliDataBuilder.Text.of("It is worth noting that this is an ")
                                                        .addThing("oil pot ")
                                                        .add("that can hold liquid oil.")
                                                        .br2()
                                                        .add("It can hold ")
                                                        .addThing("Soybean Oil")
                                                        .add(", ")
                                                        .addThing("Olive Oil")
                                                        .add(", ")
                                                        .addThing("Canola Oil")
                                                        .add("、")
                                                        .addThing("Tallow")
                                                        .br2()
                                                        .add("Right Click on the ")
                                                        .addThing("Oil Pot ")
                                                        .add("filled with oil ")
                                                        .add("with ")
                                                        .addThing("Kitchen Shovel ")
                                                        .add("can make ")
                                                        .addThing("Kitchen Shovel ")
                                                        .add("with oil."),
                                                KTCBlocks.OIL_POT.get(), ModItems.KITCHEN_SHOVEL.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("stove"),
                                        "Stove",
                                        ModItems.STOVE.get()
                                )
                                        .addSpotlight(
                                                "Stove",
                                                PatchouliDataBuilder.Text.of()
                                                        .add("You need to add fuel to the stove before lit it.")
                                                        .br2()
                                                        .addThing("Stove ")
                                                        .add("can provide tfc heat sources for the above block."),
                                                ModItems.STOVE.get()
                                        )
                        )
        );
    }

    @Override
    public @NotNull String getName() {
        return "tfc_patchouli/en_us";
    }
}
