package net.bijad79.milknchurn.block.plant;

import net.bijad79.milknchurn.registry.ModItems;
import net.bijad79.milknchurn.registry.keys.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Prediction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CocoaBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;
import java.util.Map;

public class BananaBunchBlock extends CocoaBlock {
    private static final List<Map<Direction, VoxelShape>> SHAPES_BY_AGE = List.of(
            Shapes.rotateHorizontal(Block.box(5.5, -7.5, 0.0, 9.5, 12.5, 9.0)),
            Shapes.rotateHorizontal(Block.box(4.0, -15.5, 0.0, 11.5, 12.5, 10.0)),
            Shapes.rotateHorizontal(Block.box(1.0, -16.0, 0.0, 14.0, 12.5, 13.0))
    );
    
    public BananaBunchBlock(Properties properties) {
        super(properties);
    }
    
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES_BY_AGE.get(state.getValue(AGE)).get(state.getValue(FACING));
    }
    
    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos, Direction directionToNeighbour, BlockPos neighbourPos, BlockState neighbourState, RandomSource random) {
        if (directionToNeighbour == Direction.DOWN && !state.canSurvive(level, pos)) return Blocks.AIR.defaultBlockState();
        
        return super.updateShape(state, level, ticks, pos, directionToNeighbour, neighbourPos, neighbourState, random);
    }
    
    @Override
    protected boolean canSurvive(BlockState state, LevelReader level, BlockPos pos) {
        BlockState supportState = level.getBlockState(pos.relative(state.getValue(FACING)));
        if (!supportState.is(ModTags.Blocks.BANANA_LOGS)) return false;
        
        BlockState belowState = level.getBlockState(pos.below());
        return belowState.is(BlockTags.REPLACEABLE) && belowState.getFluidState().isEmpty();
    }
    
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (state.getValue(AGE) < MAX_AGE) return InteractionResult.PASS;
        
        if (!level.isClientSide()) {
            int count = 4 + level.getRandom().nextInt(3);
            player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.BANANA.get(), count), Prediction.SERVER_ONLY);
            
            level.playSound(null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0f, 0.8f);
            BlockState regrown = state.setValue(AGE, 0);
            level.setBlock(pos, regrown, Block.UPDATE_CLIENTS);
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, regrown));
        }
        
        return InteractionResult.SUCCESS;
    }
}
