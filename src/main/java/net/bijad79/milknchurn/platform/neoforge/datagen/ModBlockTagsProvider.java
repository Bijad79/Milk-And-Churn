package net.bijad79.milknchurn.platform.neoforge.datagen;

//? if neoforge && <26.4 {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.registry.ModIds;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, Constants.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(BlockTags.MINEABLE_WITH_AXE).add(ModIds.WOODEN_MILK_MIXER.block());
    }
}
//?}