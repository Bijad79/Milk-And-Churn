package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.platform.Services;
import net.bijad79.milknchurn.platform.block.MilkMixerBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.List;
import java.util.function.Supplier;

public final class ModBlockEntities {
    public static final Supplier<BlockEntityType<MilkMixerBlockEntity>> MILK_MIXER =
            Services.REGISTRY.registerBlockEntity(ModIds.MILK_MIXER.block().identifier().getPath(), MilkMixerBlockEntity::new, List.of(ModBlocks.MILK_MIXER)
            );

    private ModBlockEntities() {}

    public static void init() {}
}