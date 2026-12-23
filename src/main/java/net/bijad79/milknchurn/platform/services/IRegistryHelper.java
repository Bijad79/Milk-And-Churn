package net.bijad79.milknchurn.platform.services;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public interface IRegistryHelper {
    <T extends Item> Supplier<T> registerItem(String path, Function<Item.Properties, T> factory, Supplier<Item.Properties> propertiesSupplier);

    <T extends Block> Supplier<T> registerBlock(String path, Function<BlockBehaviour.Properties, T> factory, Supplier<BlockBehaviour.Properties> propertiesSupplier);

    Supplier<CreativeModeTab> registerCreativeTab(String path, UnaryOperator<CreativeModeTab.Builder> builderOperator);
}