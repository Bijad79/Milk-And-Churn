package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && <26.4 {
import net.bijad79.milknchurn.platform.neoforge.NeoForgeRegistryHelper;
import net.bijad79.milknchurn.registry.ModBlocks;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {
    public ModBlockLootTableProvider(LootTableSubProvider.Context output) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.WOODEN_MILK_MIXER.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return NeoForgeRegistryHelper.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
//?}