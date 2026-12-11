package net.bijad79.milknchurn.platform.fabric;

//? if fabric {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.services.IRegistryHelper;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.Collection;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class FabricRegistryHelper implements IRegistryHelper {
    @Override
    public <T> Supplier<DataComponentType<T>> registerDataComponent(String path, UnaryOperator<DataComponentType.Builder<T>> builderOperator) {
        DataComponentType<T> component = Registry.register(
                BuiltInRegistries.DATA_COMPONENT_TYPE,
                Constants.id(path),
                builderOperator.apply(DataComponentType.builder()).build()
        );
        return () -> component;
    }

    @Override
    public <T extends Block> Supplier<T> registerBlock(
            String path,
            Function<BlockBehaviour.Properties, T> factory,
            Supplier<BlockBehaviour.Properties> propertiesSupplier
    ) {
        T block = Registry.register(
                BuiltInRegistries.BLOCK,
                Constants.id(path),
                factory.apply(propertiesSupplier.get())
        );
        return () -> block;
    }

    @Override
    public final <T extends BlockEntity> Supplier<BlockEntityType<T>> registerBlockEntity(
            String path,
            BlockEntityFactory<T> factory,
            Collection<Supplier<? extends Block>> validBlocks
    ) {
        Block[] blocks = validBlocks.stream().map(Supplier::get).toArray(Block[]::new);
        BlockEntityType<T> blockEntity = Registry.register(
                BuiltInRegistries.BLOCK_ENTITY_TYPE,
                Constants.id(path),
                FabricBlockEntityTypeBuilder.create(factory::create, blocks).build()
        );
        return () -> blockEntity;
    }

    @Override
    public <T extends Item> Supplier<T> registerItem(
            String path,
            Function<Item.Properties, T> factory,
            Supplier<Item.Properties> propertiesSupplier
    ) {
        T item = Registry.register(
                BuiltInRegistries.ITEM,
                Constants.id(path),
                factory.apply(propertiesSupplier.get())
        );
        return () -> item;
    }

    @Override
    public Supplier<CreativeModeTab> registerCreativeTab(String path, UnaryOperator<CreativeModeTab.Builder> builderOperator) {
        CreativeModeTab tab = Registry.register(
                BuiltInRegistries.CREATIVE_MODE_TAB,
                Constants.id(path),
                builderOperator.apply(FabricCreativeModeTab.builder()).build()
        );
        return () -> tab;
    }

    @Override
    public <T extends Recipe<?>> Supplier<RecipeType<T>> registerRecipeType(String path) {
        RecipeType<T> recipeType = Registry.register(
                BuiltInRegistries.RECIPE_TYPE,
                Constants.id(path),
                new RecipeType<T>() {
                    @Override
                    public String toString() {
                        return Constants.id(path).toString();
                    }
                }
        );
        return () -> recipeType;
    }

    @Override
    public <T extends RecipeSerializer<?>> Supplier<T> registerRecipeSerializer(String path, Supplier<T> serializerSupplier) {
        T serializer = Registry.register(
                BuiltInRegistries.RECIPE_SERIALIZER,
                Constants.id(path),
                serializerSupplier.get()
        );
        return () -> serializer;
    }
}
//?}
