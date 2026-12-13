package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.platform.Services;
import net.bijad79.milknchurn.block.WoodenMilkMixerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.List;
import java.util.function.Supplier;

public final class ModBlockEntities {
    public static final Supplier<BlockEntityType<WoodenMilkMixerBlockEntity>> WOODEN_MILK_MIXER =
            Services.REGISTRY.registerBlockEntity(ModIds.WOODEN_MILK_MIXER.block().identifier().getPath(), WoodenMilkMixerBlockEntity::new, List.of(ModBlocks.WOODEN_MILK_MIXER)
            );

    private ModBlockEntities() {}

    public static void init() {}
}