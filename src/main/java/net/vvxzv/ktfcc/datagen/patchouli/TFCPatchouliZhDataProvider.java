package net.vvxzv.ktfcc.datagen.patchouli;

import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.vvxzv.ktfcc.common.block.Tea;
import net.vvxzv.ktfcc.common.registry.KTCBlocks;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class TFCPatchouliZhDataProvider extends PatchouliDataProvider{
    private final String lang;

    public TFCPatchouliZhDataProvider(PackOutput pOutput, String lang) {
        super(pOutput, "field_guide", lang);
        this.lang = lang;
    }

    @Override
    protected void buildData(Consumer<FinishedPatchouliData> data) {
        data.accept(
                new PatchouliDataBuilder(ResourceLocation.fromNamespaceAndPath("tfc", "ktfcc"))
                        .category(
                                "森羅物語：群巒廚房",
                                "這是《森羅物語：廚房》與《群巒傳說》的相容模組《森羅物語：群巒廚房》的介紹",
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
                                                "茶樹",
                                                PatchouliDataBuilder.Text.of("模組裏添加了兩種茶樹，")
                                                        .addThing("烏龍茶樹")
                                                        .add("和")
                                                        .addThing("綠茶樹")
                                                        .add("。")
                                                        .br2()
                                                        .add("野生的茶樹生長在一定溫度和降水的樹林之中。")
                                                        .br2()
                                                        .addChatFormatting("溫度", ChatFormatting.RED).add("：-8 ~ 35 °C")
                                                        .br()
                                                        .addChatFormatting("降水", ChatFormatting.BLUE).add("：160 ~ 420 mm"),
                                                KTCBlocks.TEA_TREES.get(Tea.OOLONG).get()
                                        )
                                        .addSpotlight(
                                                "艾草",
                                                PatchouliDataBuilder.Text.of("野生艾草生長在一定溫度和降水的樹林之中。")
                                                        .br2()
                                                        .addChatFormatting("溫度", ChatFormatting.RED).add("：0 ~ 35 °C")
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
                                                "旋風烤肉塔",
                                                PatchouliDataBuilder.Text.of("它需要放置在熱源方塊上，並且用紅石訊號才會開始烤制。"),
                                                ModItems.SHAWARMA_SPIT.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("fruit_bucket"),
                                        "果籃",
                                        ModItems.FRUIT_BASKET.get()
                                )
                                        .addSpotlight(
                                                "果籃",
                                                PatchouliDataBuilder.Text.of("它可以存放8組物品，能存放的物品類型和箱子一樣。")
                                                        .br2()
                                                        .add("你可以用它快速收集果樹上的水果"),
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
                                                PatchouliDataBuilder.Text.of("佩戴時打草會掉落更多的乾草"),
                                                ModItems.STRAW_HAT.get(), ModItems.STRAW_HAT_FLOWER.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("oil_pot"),
                                        "油壺",
                                        KTCBlocks.OIL_POT.get()
                                )
                                        .addSpotlight(
                                                "油壺",
                                                PatchouliDataBuilder.Text.of("值得注意的是，這個是能裝液體油的")
                                                        .addThing("油壺")
                                                        .br2()
                                                        .add("它可以裝")
                                                        .addThing("大豆油")
                                                        .add("、")
                                                        .addThing("橄欖油")
                                                        .add("、")
                                                        .addThing("菜籽油")
                                                        .add("、")
                                                        .addThing("油脂")
                                                        .br2()
                                                        .add("用")
                                                        .addThing("鍋鏟")
                                                        .add("右鍵點擊裝有油的")
                                                        .addThing("油壺")
                                                        .add("能使鍋鏟粘上油脂"),
                                                KTCBlocks.OIL_POT.get(), ModItems.KITCHEN_SHOVEL.get()
                                        )
                        )
                        .addEntry(
                                new PatchouliDataBuilder.EntriesBuilder(
                                        ResourceLocation.parse("stove"),
                                        "爐灶",
                                        ModItems.STOVE.get()
                                )
                                        .addSpotlight(
                                                "爐灶",
                                                PatchouliDataBuilder.Text.of()
                                                        .add("需要給它添加燃料後，再點火，它才會燃燒。")
                                                        .br2()
                                                        .addThing("爐灶")
                                                        .add("能給上方的方塊提供群巒的熱源。"),
                                                ModItems.STOVE.get()
                                        )
                        )
        );
    }

    @Override
    public @NotNull String getName() {
        return "tfc_patchouli/" + this.lang;
    }
}
