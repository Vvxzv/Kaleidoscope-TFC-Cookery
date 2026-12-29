package net.vvxzv.ktfcc.datagen.moddata;

import com.google.gson.JsonObject;
import net.minecraft.resources.ResourceLocation;

public interface FinishedData {
    JsonObject serialize();

    ResourceLocation getId();
}
