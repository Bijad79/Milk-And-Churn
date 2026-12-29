package net.bijad79.milknchurn.platform.neoforge.datagen.worldgen;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.registry.ModBlocks;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.*;

import static net.bijad79.milknchurn.registry.keys.ModWorldgenKeys.*;

public final class ModPlacedFeaturesProvider {
    public static void bootstrap(BootstrapContext<PlacedFeature> context) {
        HolderGetter<Feature> features = context.lookup(Registries.FEATURE);
        
        PlacementUtils.register(
                context,
                BLUEBERRY_BUSH_PLACED,
                features.getOrThrow(BLUEBERRY_BUSH),
                RarityFilter.onAverageOnceEvery(20),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP_NO_LEAVES,
                BiomeFilter.biome(),
                CountPlacement.of(32),
                OffsetPlacement.ofTriangle(5, 2),
                bushFilter(ModBlocks.BLUEBERRY_BUSH.get()));
        
        PlacementUtils.register(
                context,
                STRAWBERRY_PLANT_PLACED,
                features.getOrThrow(STRAWBERRY_PLANT),
                RarityFilter.onAverageOnceEvery(16),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP_NO_LEAVES,
                BiomeFilter.biome(),
                CountPlacement.of(32),
                OffsetPlacement.ofTriangle(5, 2),
                bushFilter(ModBlocks.STRAWBERRY_PLANT.get()));
        
        PlacementUtils.register(
                context,
                BANANA_BUNCH_PLACED,
                features.getOrThrow(BANANA_BUNCH),
                CountPlacement.of(18),
                InSquarePlacement.spread(),
                HeightmapPlacement.onHeightmap(Heightmap.Types.WORLD_SURFACE),
                BiomeFilter.biome());
    }
    
    private static BlockPredicateFilter bushFilter(Block bush) {
        return BlockPredicateFilter.forPredicate(BlockPredicate.allOf(
                BlockPredicate.anyOf(BlockPredicate.ONLY_IN_AIR_PREDICATE, BlockPredicate.matchesBlocks(Blocks.SHORT_GRASS, Blocks.FERN)),
                BlockPredicate.wouldSurvive(bush)));
    }
}
//?}