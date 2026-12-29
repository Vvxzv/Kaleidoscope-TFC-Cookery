package net.vvxzv.ktfcc.datagen.moddata;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.fluids.crafting.FluidIngredient;
import net.vvxzv.ktfcc.common.data.Oil;

public class OilBuilder extends DataBuilder {
    private final ResourceLocation fluidId;
    private final int consume;

    protected OilBuilder(ResourceLocation oilFluidId, int consume) {
        super(ResourceLocation.fromNamespaceAndPath("ktfcc", oilFluidId.getPath()));
        this.fluidId = oilFluidId;
        this.consume = consume;
    }

    @Override
    public JsonObject serialize() {
        Oil oil = new Oil(FluidIngredient.of(BuiltInRegistries.FLUID.get(this.fluidId)), this.consume);
        return Oil.CODEC.encodeStart(JsonOps.INSTANCE, oil).getOrThrow().getAsJsonObject();
    }
}
