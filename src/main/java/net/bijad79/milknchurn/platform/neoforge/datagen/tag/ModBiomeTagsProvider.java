package net.bijad79.milknchurn.platform.neoforge.datagen.tag;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.registry.keys.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biomes;

import java.util.concurrent.CompletableFuture;

public class ModBiomeTagsProvider extends BiomeTagsProvider {
    public ModBiomeTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }
    
    @Override
    protected void addTags(HolderLookup.Provider registries) {
        tag(ModTags.Biomes.HAS_BLUEBERRY_BUSH)
                .add(Biomes.TAIGA)
                .add(Biomes.OLD_GROWTH_PINE_TAIGA)
                .add(Biomes.OLD_GROWTH_SPRUCE_TAIGA)
                .add(Biomes.BIRCH_FOREST)
                .add(Biomes.OLD_GROWTH_BIRCH_FOREST)
                .add(Biomes.FOREST);
        
        tag(ModTags.Biomes.HAS_STRAWBERRY_PLANT)
                .add(Biomes.PLAINS)
                .add(Biomes.SUNFLOWER_PLAINS)
                .add(Biomes.MEADOW)
                .add(Biomes.FLOWER_FOREST)
                .add(Biomes.DARK_FOREST);
        
        tag(ModTags.Biomes.HAS_BANANA_BUNCH)
                .addTag(BiomeTags.IS_JUNGLE);
    }
}
//?}