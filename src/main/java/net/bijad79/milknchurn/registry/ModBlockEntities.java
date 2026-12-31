package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.block.entity.WoodenChurnBlockEntity;
import net.bijad79.milknchurn.block.entity.WoodenMilkMixerBlockEntity;
import net.bijad79.milknchurn.platform.services.Services;
import net.bijad79.milknchurn.registry.keys.ModIds;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.function.Supplier;

@SuppressWarnings("unchecked")
public class ModBlockEntities {
    public static final Supplier<BlockEntityType<WoodenMilkMixerBlockEntity>> WOODEN_MILK_MIXER =
            Services.REGISTRY.registerBlockEntity(ModIds.WOODEN_MILK_MIXER.block().identifier().getPath(), WoodenMilkMixerBlockEntity::new, ModBlocks.WOODEN_MILK_MIXER);
    
    public static final Supplier<BlockEntityType<WoodenChurnBlockEntity>> WOODEN_CHURN =
            Services.REGISTRY.registerBlockEntity(ModIds.WOODEN_CHURN.block().identifier().getPath(), WoodenChurnBlockEntity::new, ModBlocks.WOODEN_CHURN);

    public static void init() {}
}