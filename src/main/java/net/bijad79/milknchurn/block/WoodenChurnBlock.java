package net.bijad79.milknchurn.block;

import net.bijad79.milknchurn.block.entity.WoodenChurnBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

public class WoodenChurnBlock extends HorizontalDirectionalBlock implements EntityBlock {
    public static final BooleanProperty PLUNGER_UP = BooleanProperty.create("plunger_up");
    private static final VoxelShape SHAPE = Block.box(2.0, 0.0, 2.0, 14.0, 16.0, 14.0);
    
    public WoodenChurnBlock(Properties properties) {
        super(properties);
        registerDefaultState(stateDefinition.any().setValue(PLUNGER_UP, false).setValue(FACING, Direction.NORTH));
    }
    
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos worldPosition, BlockState blockState) {
        return new WoodenChurnBlockEntity(worldPosition, blockState);
    }
    
    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, PLUNGER_UP);
    }
    
    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite());
    }
    
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }
    
    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof WoodenChurnBlockEntity churn)) return InteractionResult.TRY_WITH_EMPTY_HAND;
        
        boolean toReturn;
        
        if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
        
        if (player.isShiftKeyDown()) {
            if (level.isClientSide()) {
                toReturn = churn.hasInputItem();
            } else {
                toReturn = churn.tryExtract(player);
            }
            
            if (toReturn) return InteractionResult.SUCCESS;
            return InteractionResult.PASS;
        }
        
        if (level.isClientSide()) {
            toReturn = churn.canInsert(stack);
        } else {
            toReturn = churn.tryInsert(stack, player.isCreative());
        }
        
        if (toReturn) return InteractionResult.SUCCESS;
        
        if (churn.resolveTargetSlot(stack) != -1) return InteractionResult.CONSUME;
        
        return InteractionResult.PASS;
    }
    
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof WoodenChurnBlockEntity churn)) return InteractionResult.PASS;
        
        boolean toReturn;
        
        if (player.isShiftKeyDown()) {
            if (level.isClientSide()) {
                toReturn = churn.hasInputItem();
            } else {
                toReturn = churn.tryExtract(player);
            }
            
            if (toReturn) return InteractionResult.SUCCESS;
            
            return InteractionResult.PASS;
        }
        
        if (level.isClientSide()) {
            toReturn = churn.hasInputItem();
        } else {
            toReturn = churn.tryPlunge(player);
        }
        
        if (toReturn) return InteractionResult.SUCCESS;
        
        return InteractionResult.PASS;
    }
}
