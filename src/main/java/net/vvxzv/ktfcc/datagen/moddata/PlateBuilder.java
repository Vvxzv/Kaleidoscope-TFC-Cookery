package net.vvxzv.ktfcc.datagen.moddata;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

public class PlateBuilder extends DataBuilder {
    private final String plateItemId;
    private final String itemInPlateId;

    public PlateBuilder(ResourceLocation plateItemId, ResourceLocation itemInPlateId) {
        super(ResourceLocation.fromNamespaceAndPath("ktfcc", plateItemId.getPath()));
        this.plateItemId = plateItemId.toString();
        this.itemInPlateId = itemInPlateId.toString();
    }

    @Override
    public JsonObject serialize() {
        JsonObject object = new JsonObject();
        object.addProperty("plateItem", this.plateItemId);
        object.addProperty("itemInPlate", this.itemInPlateId);
        return object;
    }
}
