package net.bijad79.milknchurn.platform.neoforge.datagen.tag;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.registry.keys.ModIds;
import net.bijad79.milknchurn.registry.keys.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.references.BlockIds;
import net.minecraft.references.BlockItemIds;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }
    
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModTags.Blocks.BANANA_LOGS).addTag(BlockTags.JUNGLE_LOGS);
        
        tag(ModTags.Blocks.CAULDRON_HEAT_SOURCES)
                .add(BlockIds.FIRE)
                .add(BlockIds.SOUL_FIRE)
                .add(BlockIds.LAVA)
                .add(BlockItemIds.MAGMA_BLOCK.block())
                .addTag(BlockTags.CAMPFIRES);
        
        tag(BlockTags.MINEABLE_WITH_AXE)
                .add(ModIds.WOODEN_MILK_MIXER.block())
                .add(ModIds.WOODEN_CHURN.block());
        
        tag(BlockTags.BEE_GROWABLES)
                .add(ModIds.BLUEBERRY_BUSH)
                .add(ModIds.STRAWBERRY_PLANT);
    }
}
//?}