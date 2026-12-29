package net.vvxzv.ktfcc.datagen.moddata;

import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

public abstract class DataBuilder implements FinishedData {
    private final ResourceLocation id;
    
    protected DataBuilder(ResourceLocation id) {
        this.id = id;
    }

    public void build(Consumer<FinishedData> pWriter) {
        pWriter.accept(this);
    }

    @Override
    public ResourceLocation getId() {
        return this.id;
    }
}
