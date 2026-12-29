package net.bijad79.milknchurn.platform.neoforge.datagen.worldgen;

//? if neoforge && 26.4 {
import net.bijad79.milknchurn.block.plant.BerryBushBlock;
import net.bijad79.milknchurn.registry.ModBlocks;
import net.bijad79.milknchurn.registry.keys.ModWorldgenKeys;
import net.bijad79.milknchurn.worldgen.feature.BananaBunchFeature;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.SimpleBlockFeature;
import net.minecraft.world.level.levelgen.feature.stateproviders.WeightedStateProvider;

public class ModFeaturesProvider {
    public static void bootstrap(BootstrapContext<Feature> context) {
        context.register(ModWorldgenKeys.BLUEBERRY_BUSH, ripeBushFeature(ModBlocks.BLUEBERRY_BUSH.get()));
        context.register(ModWorldgenKeys.STRAWBERRY_PLANT, ripeBushFeature(ModBlocks.STRAWBERRY_PLANT.get()));
        context.register(ModWorldgenKeys.BANANA_BUNCH, new BananaBunchFeature());
    }
    
    private static SimpleBlockFeature ripeBushFeature(Block bush) {
        BlockState defaultState = bush.defaultBlockState();
        return new SimpleBlockFeature(new WeightedStateProvider(
                WeightedList.<BlockState>builder()
                        .add(defaultState.setValue(BerryBushBlock.AGE, 2), 1)
                        .add(defaultState.setValue(BerryBushBlock.AGE, 3), 2)));
    }
}
//?}