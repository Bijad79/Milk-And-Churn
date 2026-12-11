package net.bijad79.milknchurn.platform.services;

import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Collection;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public interface IRegistryHelper {
    @FunctionalInterface
    interface BlockEntityFactory<T extends BlockEntity> {
        T create(BlockPos pos, BlockState state);
    }

    <T> Supplier<DataComponentType<T>> registerDataComponent(
            String path,
            UnaryOperator<DataComponentType.Builder<T>> builderOperator
    );

    <T extends Block> Supplier<T> registerBlock(
            String path,
            Function<BlockBehaviour.Properties, T> factory,
            Supplier<BlockBehaviour.Properties> propertiesSupplier
    );

    <T extends BlockEntity> Supplier<BlockEntityType<T>> registerBlockEntity(
            String path,
            BlockEntityFactory<T> factory,
            Collection<Supplier<? extends Block>> validBlocks
    );

    <T extends Item> Supplier<T> registerItem(
            String path,
            Function<Item.Properties, T> factory,
            Supplier<Item.Properties> propertiesSupplier
    );

    Supplier<CreativeModeTab> registerCreativeTab(
            String path,
            UnaryOperator<CreativeModeTab.Builder> builderOperator
    );

    <T extends Recipe<?>> Supplier<RecipeType<T>> registerRecipeType(String path);

    <T extends RecipeSerializer<?>> Supplier<T> registerRecipeSerializer(String path, Supplier<T> serializerSupplier);
}
