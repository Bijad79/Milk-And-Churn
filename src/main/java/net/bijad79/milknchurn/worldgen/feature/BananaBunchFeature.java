package net.bijad79.milknchurn.worldgen.feature;

import com.mojang.serialization.MapCodec;
import net.bijad79.milknchurn.block.plant.BananaBunchBlock;
import net.bijad79.milknchurn.registry.ModBlocks;
import net.bijad79.milknchurn.registry.keys.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;

import java.util.List;

public record BananaBunchFeature() implements Feature {
    public static final MapCodec<BananaBunchFeature> CODEC = MapCodec.unit(BananaBunchFeature::new);
    private static final int MAX_SCAN_DEPTH = 32;
    private static final int MIN_TRUNK_HEIGHT = 3;
    
    @Override
    public MapCodec<? extends Feature> codec() {
        return CODEC;
    }
    
    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin) {
        int minY = Math.max(level.getMinY() + 1, origin.getY() - MAX_SCAN_DEPTH);
        BlockPos.MutableBlockPos cursor = origin.mutable();
        
        while (cursor.getY() >= minY) {
            BlockState state = level.getBlockState(cursor);
            
            if (canPlaceAt(level, cursor, state)) {
                List<Direction> directions = Direction.Plane.HORIZONTAL.shuffledCopy(random);
                for (Direction direction : directions) {
                    if (!isValidTrunk(level, cursor.relative(direction))) continue;
                    
                    BlockState bananaState = ModBlocks.BANANA_BUNCH.get().defaultBlockState()
                            .setValue(BananaBunchBlock.FACING, direction)
                            .setValue(BananaBunchBlock.AGE, random.nextInt(BananaBunchBlock.MAX_AGE + 1));
                    level.setBlock(cursor, bananaState, Block.UPDATE_CLIENTS);
                    return true;
                }
            } else if (!state.isAir() && !state.is(Blocks.JUNGLE_LEAVES) && !state.is(Blocks.VINE) && !state.is(BlockTags.REPLACEABLE)) return false;
            
            cursor.move(Direction.DOWN);
        }
        
        return false;
    }
    
    private static boolean canPlaceAt(WorldGenLevel level, BlockPos pos, BlockState state) {
        if (!state.isAir() && !state.is(Blocks.VINE)) return false;
        if (!level.getBlockState(pos.above()).is(Blocks.JUNGLE_LEAVES)) return false;
        
        BlockState below = level.getBlockState(pos.below());
        return below.is(BlockTags.REPLACEABLE) && below.getFluidState().isEmpty();
    }
    
    private static boolean isValidTrunk(WorldGenLevel level, BlockPos logPos) {
        BlockPos.MutableBlockPos check = logPos.mutable();
        for (int i = 0; i < MIN_TRUNK_HEIGHT; i++) {
            if (check.getY() < level.getMinY() || !level.getBlockState(check).is(ModTags.Blocks.BANANA_LOGS)) return false;
            check.move(Direction.DOWN);
        }
        
        return true;
    }
}
