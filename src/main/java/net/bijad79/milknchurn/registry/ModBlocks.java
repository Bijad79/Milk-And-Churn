package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.Services;
//? if >=1.21.2 {
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
//?}
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Supplier;

public final class ModBlocks {

//    public static final Supplier<Block> SAMPLE_BLOCK = Services.REGISTRY.registerBlock(
//            "sample_block",
//            Block::new,
//            //? if >=1.21.2 {
//            () -> BlockBehaviour.Properties.of()
//                    .setId(ResourceKey.create(Registries.BLOCK, Constants.id("sample_block")))
//                    .strength(2.0F)
//            //?} else {
//            /*() -> BlockBehaviour.Properties.of().strength(2.0F)
//            *///?}
//    );

    private ModBlocks() {
    }

    public static void init() {
        Constants.LOG.debug("Registered common blocks for {}", Constants.MOD_ID);
    }
}
