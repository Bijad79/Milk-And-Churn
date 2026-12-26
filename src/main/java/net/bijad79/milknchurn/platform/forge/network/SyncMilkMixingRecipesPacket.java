package net.bijad79.milknchurn.platform.forge.network;

//? if forge {
/*import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.RecipeHolder;

import java.util.List;

public record SyncMilkMixingRecipesPacket(List<RecipeHolder<MilkMixingRecipe>> recipes) {
    public static final StreamCodec<RegistryFriendlyByteBuf, RecipeHolder<MilkMixingRecipe>> HOLDER_CODEC = StreamCodec.composite(
            ResourceKey.streamCodec(Registries.RECIPE), RecipeHolder::id, MilkMixingRecipe.STREAM_CODEC, RecipeHolder::value, RecipeHolder::new);
    
    public static final StreamCodec<RegistryFriendlyByteBuf, SyncMilkMixingRecipesPacket> STREAM_CODEC = HOLDER_CODEC.apply(
            ByteBufCodecs.list()).map(
            SyncMilkMixingRecipesPacket::new,
            SyncMilkMixingRecipesPacket::recipes
    );
}
*///?}