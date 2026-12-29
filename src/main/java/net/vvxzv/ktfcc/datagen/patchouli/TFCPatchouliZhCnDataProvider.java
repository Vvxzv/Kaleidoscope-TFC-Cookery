package net.vvxzv.ktfcc.datagen.patchouli;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.vvxzv.ktfcc.common.block.Tea;
import net.vvxzv.ktfcc.common.registry.KTCBlocks;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class TFCPatchouliZhCnDataProvider extends PatchouliDataProvider{
    public TFCPatchouliZhCnDataProvider(PackOutput pOutput) {
        super(pOutput, "field_guide", "zh_cn");
    }

    @Override
    protected void buildData(Consumer<FinishedPatchouliData> data) {
        data.accept(
                new PatchouliDataBuilder(ResourceLocation.fromNamespaceAndPath("tfc", "ktfcc"))
                        .category(
                                "森罗物语：群峦厨房",
                                "这是《森罗物语：厨房》与《群峦传说》的兼容模组《森罗物语：群峦厨房》的介绍",
                                KTCBlocks.WILD_TEA_TREES.get(Tea.OOLONG).get(),
                                20261229
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("wild_plant"),
                                        "野生植物",
                                        KTCBlocks.WILD_TEA_TREES.get(Tea.OOLONG).get()
                                )
                                        .addSpotlight(
                                                "茶树",
                                                PatchouliDataBuilder.Text.of("模组里添加了两种茶树，")
                                                        .addThing("乌龙茶树")
                                                        .add("和")
                                                        .addThing("绿茶树")
                                                        .add("。")
                                                        .br2()
                                                        .add("野生的茶树生长在一定温度和降水的树林之中。")
                                                        .br2()
                                                        .addChatFormatting("温度", ChatFormatting.RED).add("：-8 ~ 35 °C")
                                                        .br()
                                                        .addChatFormatting("降水", ChatFormatting.BLUE).add("：160 ~ 420 mm"),
                                                KTCBlocks.TEA_TREES.get(Tea.OOLONG).get()
                                        )
                                        .addSpotlight(
                                                "艾草",
                                                PatchouliDataBuilder.Text.of("野生艾草生长在一定温度和降水的树林之中。")
                                                        .br2()
                                                        .addChatFormatting("温度", ChatFormatting.RED).add("：0 ~ 35 °C")
                                                        .br()
                                                        .addChatFormatting("降水", ChatFormatting.BLUE).add("：110 ~ 420 mm"),
                                                KTCBlocks.MUGWORT.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("shawarma"),
                                        "烤肉",
                                        ModItems.SHAWARMA_SPIT.get()
                                )
                                        .addSpotlight(
                                                "旋风烤肉塔",
                                                PatchouliDataBuilder.Text.of("它需要放置在热源方块上，并且用红石信号才会开始烤制。"),
                                                ModItems.SHAWARMA_SPIT.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("fruit_bucket"),
                                        "果篮",
                                        ModItems.FRUIT_BASKET.get()
                                )
                                        .addSpotlight(
                                                "果篮",
                                                PatchouliDataBuilder.Text.of("它可以存放8组物品，能存放的物品类型和箱子一样。")
                                                        .br2()
                                                        .add("你可以用它快速收集果树上的水果"),
                                                ModItems.FRUIT_BASKET.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("straw_hat"),
                                        "草帽",
                                        ModItems.STRAW_HAT.get()
                                )
                                        .addSpotlight(
                                                "草帽",
                                                PatchouliDataBuilder.Text.of("佩戴时打草会掉落更多的干草"),
                                                ModItems.STRAW_HAT.get(), ModItems.STRAW_HAT_FLOWER.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("oil_pot"),
                                        "油壶",
                                        KTCBlocks.OIL_POT.get()
                                )
                                        .addSpotlight(
                                                "油壶",
                                                PatchouliDataBuilder.Text.of("值得注意的是，这个是能装液体油的")
                                                        .addThing("油壶")
                                                        .br2()
                                                        .add("它可以装")
                                                        .addThing("大豆油")
                                                        .add("、")
                                                        .addThing("橄榄油")
                                                        .add("、")
                                                        .addThing("菜籽油")
                                                        .add("、")
                                                        .addThing("油脂")
                                                        .br2()
                                                        .add("用")
                                                        .addThing("锅铲")
                                                        .add("右键点击装有油的")
                                                        .addThing("油壶")
                                                        .add("能使锅铲粘上油脂"),
                                                KTCBlocks.OIL_POT.get(), ModItems.KITCHEN_SHOVEL.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("stove"),
                                        "炉灶",
                                        ModItems.STOVE.get()
                                )
                                        .addSpotlight(
                                                "炉灶",
                                                PatchouliDataBuilder.Text.of()
                                                        .add("需要给它添加燃料后，再点火，它才会燃烧。")
                                                        .br2()
                                                        .addThing("炉灶")
                                                        .add("能给上方的方块提供群峦的热源。"),
                                                ModItems.STOVE.get()
                                        )
                        )
        );
    }

    @Override
    public @NotNull String getName() {
        return "tfc_patchouli/zh_cn";
    }
}
