package net.vvxzv.ktfcc.datagen.moddata;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

public class OilBuilder extends DataBuilder {
    private final String fluidId;
    private final int consume;

    protected OilBuilder(ResourceLocation oilFluidId, int consume) {
        super(ResourceLocation.fromNamespaceAndPath("ktfcc", oilFluidId.getPath()));
        this.fluidId = oilFluidId.toString();
        this.consume = consume;
    }

    @Override
    public JsonObject serialize() {
        JsonObject object = new JsonObject();
        object.addProperty("fluid", this.fluidId);
        object.addProperty("consume", this.consume);
        return object;
    }
}
