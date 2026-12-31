package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.block.WoodenChurnBlock;
import net.bijad79.milknchurn.block.WoodenMilkMixerBlock;
import net.bijad79.milknchurn.block.plant.BananaBunchBlock;
import net.bijad79.milknchurn.block.plant.BerryBushBlock;
import net.bijad79.milknchurn.platform.services.Services;
import net.bijad79.milknchurn.registry.keys.ModIds;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Function;
import java.util.function.Supplier;

public class ModBlocks {
    public static final Supplier<Block> WOODEN_MILK_MIXER = registerBlock(ModIds.WOODEN_MILK_MIXER, WoodenMilkMixerBlock::new, () -> BlockBehaviour.Properties.of()
            .strength(2.5F).sound(BlockSoundSets.WOOD).ignitedByLava().noOcclusion());
    
    public static final Supplier<Block> WOODEN_CHURN = registerBlock(ModIds.WOODEN_CHURN, WoodenChurnBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(ModBlocks.WOODEN_MILK_MIXER.get()));
    
    public static final Supplier<Block> BLUEBERRY_BUSH = registerBlockOnly(ModIds.BLUEBERRY_BUSH, properties -> new BerryBushBlock(properties, () -> ModItems.BLUEBERRY.get(), BerryBushBlock.BLUEBERRY_SHAPES),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH));
    public static final Supplier<Block> STRAWBERRY_PLANT = registerBlockOnly(ModIds.STRAWBERRY_PLANT, properties -> new BerryBushBlock(properties, () -> ModItems.STRAWBERRY.get(), BerryBushBlock.STRAWBERRY_SHAPES),
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.SWEET_BERRY_BUSH));
    public static final Supplier<Block> BANANA_BUNCH = registerBlockOnly(ModIds.BANANA_BUNCH, BananaBunchBlock::new,
            () -> BlockBehaviour.Properties.ofFullCopy(Blocks.COCOA).strength(0.4f, 3.0f));

    private static <T extends Block> Supplier<T> registerBlock(ModIds.BlockItem id, Function<BlockBehaviour.Properties, T> function, Supplier<BlockBehaviour.Properties> properties) {
        Supplier<T> block = Services.REGISTRY.registerBlock(id.block().identifier().getPath(), function, () -> properties.get().setId(id.block()));
        Services.REGISTRY.registerItem(id.item().identifier().getPath(), props -> new BlockItem(block.get(), props), () -> new Item.Properties()
                .setId(id.item()).useBlockDescriptionPrefix());
        return block;
    }
    
    private static <T extends Block> Supplier<T> registerBlockOnly(ResourceKey<Block> id, Function<BlockBehaviour.Properties, T> function, Supplier<BlockBehaviour.Properties> properties) {
        return Services.REGISTRY.registerBlock(id.identifier().getPath(), function, () -> properties.get().setId(id));
    }

    public static void init() {}
}