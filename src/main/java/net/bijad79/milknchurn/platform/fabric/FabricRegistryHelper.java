package net.bijad79.milknchurn.platform.fabric;

//? if fabric {
/*import com.mojang.serialization.MapCodec;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.services.IRegistryHelper;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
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

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class FabricRegistryHelper implements IRegistryHelper {

    @Override
    public <T extends Item> Supplier<T> registerItem(String path, Function<Item.Properties, T> factory, Supplier<Item.Properties> propertiesSupplier) {
        T item = Registry.register(BuiltInRegistries.ITEM, Constants.id(path), factory.apply(propertiesSupplier.get()));
        return () -> item;
    }

    @Override
    public <T extends Block> Supplier<T> registerBlock(String path, Function<BlockBehaviour.Properties, T> factory, Supplier<BlockBehaviour.Properties> propertiesSupplier) {
        T block = Registry.register(BuiltInRegistries.BLOCK, Constants.id(path), factory.apply(propertiesSupplier.get()));
        return () -> block;
    }

    @Override
    public <T extends BlockEntity> Supplier<BlockEntityType<T>> registerBlockEntity(String path, BlockEntityType.BlockEntitySupplier<T> factory, Supplier<? extends Block>... validBlocks) {
        Block[] blocks = Arrays.stream(validBlocks).map(Supplier::get).toArray(Block[]::new);
        BlockEntityType<T> blockEntity = Registry.register(BuiltInRegistries.BLOCK_ENTITY_TYPE, Constants.id(path), FabricBlockEntityTypeBuilder.create(factory::create, blocks).build());
        return () -> blockEntity;
    }

    @Override
    public Supplier<CreativeModeTab> registerCreativeTab(String path, UnaryOperator<CreativeModeTab.Builder> builderOperator) {
        CreativeModeTab tab = Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, Constants.id(path), builderOperator.apply(FabricCreativeModeTab.builder()).build());
        return () -> tab;
    }
    
    @Override
    public <T extends Recipe<?>> Supplier<RecipeType<T>> registerRecipeType(String path) {
        Identifier recipeId = Constants.id(path);
        RecipeType<T> recipeType = Registry.register(BuiltInRegistries.RECIPE_TYPE, recipeId,
                new RecipeType<T>() {
                    @Override
                    public String toString() {
                        return recipeId.toString();
                    }
                });
        return () -> recipeType;
    }
    
    @Override
    public <T extends RecipeSerializer<?>> Supplier<T> registerRecipeSerializer(String path, Supplier<T> serializerSupplier) {
        T serializer = Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, Constants.id(path), serializerSupplier.get());
        return () -> serializer;
    }
    
    @Override
    public <T extends Feature> Supplier<MapCodec<T>> registerFeatureType(String path, MapCodec<T> codec) {
       MapCodec<T> feature = Registry.register(BuiltInRegistries.FEATURE_TYPE, Constants.id(path), codec);
       return () -> feature;
    }
}
*///?}