package net.vvxzv.ktfcc.datagen.moddata;

import com.google.gson.JsonObject;
import com.mojang.serialization.JsonOps;
import net.minecraft.resources.ResourceLocation;
import net.vvxzv.ktfcc.common.data.Plate;

public class PlateBuilder extends DataBuilder {
    private final ResourceLocation plateItemId;
    private final ResourceLocation itemInPlateId;

    public PlateBuilder(ResourceLocation plateItemId, ResourceLocation itemInPlateId) {
        super(ResourceLocation.fromNamespaceAndPath("ktfcc", plateItemId.getPath()));
        this.plateItemId = plateItemId;
        this.itemInPlateId = itemInPlateId;
    }

    @Override
    public JsonObject serialize() {
        Plate plate = new Plate(this.plateItemId, this.itemInPlateId);
        return Plate.CODEC.encodeStart(JsonOps.INSTANCE, plate).getOrThrow().getAsJsonObject();
    }
}
