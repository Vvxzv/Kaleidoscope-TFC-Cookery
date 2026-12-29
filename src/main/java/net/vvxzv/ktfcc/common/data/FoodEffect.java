package net.vvxzv.ktfcc.common.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.dries007.tfc.common.recipes.RecipeHelpers;
import net.dries007.tfc.util.collections.IndirectHashCollection;
import net.dries007.tfc.util.data.DataManager;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.vvxzv.ktfcc.KaleidoscopeTFCCookery;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public record FoodEffect(Ingredient ingredient, List<Effect> effects) {
    public static final Codec<FoodEffect> CODEC = RecordCodecBuilder.create(i -> i.group(
            Ingredient.CODEC.fieldOf("ingredient").forGetter(c -> c.ingredient),
            Effect.CODEC.listOf().fieldOf("effects").forGetter(c -> c.effects)
    ).apply(i, FoodEffect::new));

    public static final StreamCodec<RegistryFriendlyByteBuf, FoodEffect> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, c -> c.ingredient,
            ByteBufCodecs.collection(ArrayList::new, Effect.STREAM_CODEC), FoodEffect::getEffects,
            FoodEffect::new
    );

    public static final DataManager<FoodEffect> MANAGER = new DataManager<>(
            ResourceLocation.fromNamespaceAndPath(KaleidoscopeTFCCookery.MODID, "food_effect"),
            CODEC,
            STREAM_CODEC
    );

    public static final IndirectHashCollection<Item, FoodEffect> CACHE = IndirectHashCollection.create(
            c -> RecipeHelpers.itemKeys(c.ingredient),
            MANAGER::getValues
    );

    public static @Nullable FoodEffect get(ItemStack stack) {
        for (FoodEffect effects: CACHE.getAll(stack.getItem())) {
            if(effects.ingredient.test(stack)){
                return effects;
            }
        }
        return null;
    }

    public List<Effect> getEffects() {
        return this.effects;
    }
}
