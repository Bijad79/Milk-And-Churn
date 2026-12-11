package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.platform.Services;
import net.bijad79.milknchurn.platform.block.MilkMixerBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;
import java.util.function.Supplier;

public final class ModBlocks {
    public static final Supplier<Block> MILK_MIXER = registerBlock(
            ModIds.MILK_MIXER,
            MilkMixerBlock::new,
            () -> BlockBehaviour.Properties.of().setId(ModIds.MILK_MIXER.block()).strength(2.5F).sound(SoundType.WOOD).noOcclusion());

    private static <T extends Block> Supplier<T> registerBlock(ModIds.BlockItem id, Function<BlockBehaviour.Properties, T> function, Supplier<BlockBehaviour.Properties> properties) {
        Supplier<T> block = Services.REGISTRY.registerBlock(id.block().identifier().getPath(), function, () -> properties.get().setId(id.block()));
        Services.REGISTRY.registerItem(id.item().identifier().getPath(), props -> new BlockItem(block.get(), props), () -> new Item.Properties().setId(id.item()).useBlockDescriptionPrefix());
        return block;
    }

    private ModBlocks() {}

    public static void init() {}
}
