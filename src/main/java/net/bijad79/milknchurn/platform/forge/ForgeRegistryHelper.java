package net.bijad79.milknchurn.platform.forge;

//? if forge && >=1.21.6 {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.services.IRegistryHelper;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ForgeRegistryHelper implements IRegistryHelper {

    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, Constants.MOD_ID);
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Constants.MOD_ID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Constants.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Constants.MOD_ID);

    public static void register(BusGroup modBusGroup) {
        DATA_COMPONENTS.register(modBusGroup);
        BLOCKS.register(modBusGroup);
        ITEMS.register(modBusGroup);
        CREATIVE_MODE_TABS.register(modBusGroup);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Supplier<DataComponentType<T>> registerDataComponent(
            String path,
            UnaryOperator<DataComponentType.Builder<T>> builderOperator
    ) {
        return (Supplier<DataComponentType<T>>) (Supplier<?>) DATA_COMPONENTS.register(
                path,
                () -> builderOperator.apply(DataComponentType.builder()).build()
        );
    }

    @Override
    public <T extends Block> Supplier<T> registerBlock(
            String path,
            Function<BlockBehaviour.Properties, T> factory,
            Supplier<BlockBehaviour.Properties> propertiesSupplier
    ) {
        return BLOCKS.register(path, () -> factory.apply(propertiesSupplier.get()));
    }

    @Override
    public <T extends Item> Supplier<T> registerItem(
            String path,
            Function<Item.Properties, T> factory,
            Supplier<Item.Properties> propertiesSupplier
    ) {
        return ITEMS.register(path, () -> factory.apply(propertiesSupplier.get()));
    }

    @Override
    public Supplier<CreativeModeTab> registerCreativeTab(
            String path, UnaryOperator<CreativeModeTab.Builder> builderOperator
    ) {
        return CREATIVE_MODE_TABS.register(path, () -> builderOperator.apply(CreativeModeTab.builder()).build());
    }
}
//?} else if forge {
/*import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.services.IRegistryHelper;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ForgeRegistryHelper implements IRegistryHelper {

    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, Constants.MOD_ID);
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, Constants.MOD_ID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, Constants.MOD_ID);

    public static void register(IEventBus modBus) {
        DATA_COMPONENTS.register(modBus);
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> Supplier<DataComponentType<T>> registerDataComponent(
            String path,
            UnaryOperator<DataComponentType.Builder<T>> builderOperator
    ) {
        return (Supplier<DataComponentType<T>>) (Supplier<?>) DATA_COMPONENTS.register(
                path,
                () -> builderOperator.apply(DataComponentType.builder()).build()
        );
    }

    @Override
    public <T extends Block> Supplier<T> registerBlock(
            String path,
            Function<BlockBehaviour.Properties, T> factory,
            Supplier<BlockBehaviour.Properties> propertiesSupplier
    ) {
        return BLOCKS.register(path, () -> factory.apply(propertiesSupplier.get()));
    }

    @Override
    public <T extends Item> Supplier<T> registerItem(
            String path,
            Function<Item.Properties, T> factory,
            Supplier<Item.Properties> propertiesSupplier
    ) {
        return ITEMS.register(path, () -> factory.apply(propertiesSupplier.get()));
    }
}
*///?}
