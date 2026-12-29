package net.vvxzv.ktfcc.datagen.moddata;

import com.google.common.collect.Sets;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public abstract class ModDataProvider implements DataProvider {
    private final PackOutput.PathProvider dataPath;
    private final DataType type;
    
    public ModDataProvider(PackOutput pOutput, DataType type) {
        this.dataPath = pOutput.createPathProvider(PackOutput.Target.DATA_PACK, "ktfcc/" + type.getDataName());
        this.type = type;
    }
    
    @Override
    public @NotNull CompletableFuture<?> run(@NotNull CachedOutput pOutput) {
        Set<ResourceLocation> set = Sets.newHashSet();
        List<CompletableFuture<?>> list = new ArrayList<>();
        this.buildData(data -> {
            if (!set.add(data.getId())) {
                throw new IllegalStateException("Duplicate data " + data.getId());
            } else {
                list.add(DataProvider.saveStable(pOutput, data.serialize(), this.dataPath.json(data.getId())));
            }
        });
        return CompletableFuture.allOf(list.toArray(CompletableFuture[]::new));
    }

    protected abstract void buildData(Consumer<FinishedData> pWriter);

    @Override
    public @NotNull String getName() {
        return type.getDataName();
    };
    
    public enum DataType {
        FOOD_EFFECT("food_effect"),
        TEA_EFFECT("tea_effect"),
        PLATE("plate"),
        OIL("oil");

        private final String dataName;

        DataType(String dataName) {
            this.dataName = dataName;
        }

        public String getDataName() {
            return this.dataName;
        }
    }
}
