package net.bijad79.milknchurn.platform.neoforge;

//? if neoforge {
import com.mojang.serialization.MapCodec;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.services.IRegistryHelper;
import net.minecraft.core.registries.Registries;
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
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Arrays;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class NeoForgeRegistryHelper implements IRegistryHelper {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, Constants.MOD_ID);

    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, Constants.MOD_ID);

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY_TYPE = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, Constants.MOD_ID);

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Constants.MOD_ID);
    
    public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, Constants.MOD_ID);
    
    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, Constants.MOD_ID);
    
    public static final DeferredRegister<MapCodec<? extends Feature>> FEATURE_TYPES = DeferredRegister.create(Registries.FEATURE_TYPE, Constants.MOD_ID);

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        BLOCKS.register(eventBus);
        BLOCK_ENTITY_TYPE.register(eventBus);
        CREATIVE_MODE_TABS.register(eventBus);
        RECIPE_TYPES.register(eventBus);
        RECIPE_SERIALIZERS.register(eventBus);
        FEATURE_TYPES.register(eventBus);
    }

    @Override
    public <T extends Item> Supplier<T> registerItem(String path, Function<Item.Properties, T> factory, Supplier<Item.Properties> propertiesSupplier) {
        return ITEMS.register(path, () -> factory.apply(propertiesSupplier.get()));
    }

    @Override
    public <T extends Block> Supplier<T> registerBlock(String path, Function<BlockBehaviour.Properties, T> factory, Supplier<BlockBehaviour.Properties> propertiesSupplier) {
        return BLOCKS.register(path, () -> factory.apply(propertiesSupplier.get()));
    }

    @Override
    public <T extends BlockEntity> Supplier<BlockEntityType<T>> registerBlockEntity(String path, BlockEntityType.BlockEntitySupplier<T> factory, Supplier<? extends Block>... validBlocks) {
        return BLOCK_ENTITY_TYPE.register(path, () -> {
            Block[] blocks = Arrays.stream(validBlocks).map(Supplier::get).toArray(Block[]::new);
            return new BlockEntityType<>(factory, blocks);
        });
    }

    @Override
    public Supplier<CreativeModeTab> registerCreativeTab(String path, UnaryOperator<CreativeModeTab.Builder> builderOperator) {
        return CREATIVE_MODE_TABS.register(path, () -> builderOperator.apply(CreativeModeTab.builder()).build());
    }
    
    @Override
    public <T extends Recipe<?>> Supplier<RecipeType<T>> registerRecipeType(String path) {
        return RECIPE_TYPES.register(path, () -> RecipeType.simple(Constants.id(path)));
    }
    
    @Override
    public <T extends RecipeSerializer<?>> Supplier<T> registerRecipeSerializer(String path, Supplier<T> serializerSupplier) {
        return RECIPE_SERIALIZERS.register(path, serializerSupplier);
    }
    
    @Override
    public <T extends Feature> Supplier<MapCodec<T>> registerFeatureType(String path, MapCodec<T> codec) {
        return FEATURE_TYPES.register(path, () -> codec);
    }
}
//?}