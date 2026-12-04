package net.bijad79.milknchurn.platform.services;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public interface IRegistryHelper {

    <T> Supplier<DataComponentType<T>> registerDataComponent(
            String path,
            UnaryOperator<DataComponentType.Builder<T>> builderOperator
    );

    <T extends Block> Supplier<T> registerBlock(
            String path,
            Function<BlockBehaviour.Properties, T> factory,
            Supplier<BlockBehaviour.Properties> propertiesSupplier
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
}
