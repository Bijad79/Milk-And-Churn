package net.bijad79.milknchurn.platform.neoforge;

//? if neoforge {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.services.IRegistryHelper;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class NeoForgeRegistryHelper implements IRegistryHelper {

    public static final DeferredRegister.DataComponents DATA_COMPONENTS =
            DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, Constants.MOD_ID);
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(Registries.BLOCK, Constants.MOD_ID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(Registries.ITEM, Constants.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Constants.MOD_ID);

    public static void register(IEventBus eventBus) {
        DATA_COMPONENTS.register(eventBus);
        BLOCKS.register(eventBus);
        ITEMS.register(eventBus);
        CREATIVE_MODE_TABS.register(eventBus);
    }

    @Override
    public <T> Supplier<DataComponentType<T>> registerDataComponent(
            String path,
            UnaryOperator<DataComponentType.Builder<T>> builderOperator
    ) {
        return DATA_COMPONENTS.registerComponentType(path, builderOperator);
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
//?}
