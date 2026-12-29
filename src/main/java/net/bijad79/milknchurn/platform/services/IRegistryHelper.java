package net.bijad79.milknchurn.platform.services;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.levelgen.feature.Feature;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public interface IRegistryHelper {
    <T extends Item> Supplier<T> registerItem(String path, Function<Item.Properties, T> factory, Supplier<Item.Properties> propertiesSupplier);

    <T extends Block> Supplier<T> registerBlock(String path, Function<BlockBehaviour.Properties, T> factory, Supplier<BlockBehaviour.Properties> propertiesSupplier);

    <T extends BlockEntity> Supplier<BlockEntityType<T>> registerBlockEntity(String path, BlockEntityType.BlockEntitySupplier<T> factory, Supplier<? extends Block>... validBlocks);

    Supplier<CreativeModeTab> registerCreativeTab(String path, UnaryOperator<CreativeModeTab.Builder> builderOperator);
    
    <T extends Recipe<?>> Supplier<RecipeType<T>> registerRecipeType(String path);
    
    <T extends RecipeSerializer<?>> Supplier<T> registerRecipeSerializer(String path, Supplier<T> serializerSupplier);
    
    <T extends Feature> Supplier<MapCodec<T>> registerFeatureType(String path, MapCodec<T> codec);
}