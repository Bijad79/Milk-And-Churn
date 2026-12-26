package net.bijad79.milknchurn.block;

import net.bijad79.milknchurn.block.entity.WoodenMilkMixerBlockEntity;
import net.bijad79.milknchurn.registry.ModBlockEntities;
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
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jspecify.annotations.Nullable;

import java.util.Map;

public class WoodenMilkMixerBlock extends HorizontalDirectionalBlock implements EntityBlock {
    private static final Map<Direction, VoxelShape> SHAPES = Shapes.rotateHorizontal(Shapes.or(
            Block.box(2, 0, 2, 14, 10, 14),
            Block.box(2, 10, 6, 14, 15, 10)));

    public WoodenMilkMixerBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new WoodenMilkMixerBlockEntity(blockPos, blockState);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection());
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPES.get(state.getValue(FACING));
    }
    
    @Override
    protected boolean triggerEvent(BlockState state, Level level, BlockPos pos, int b0, int b1) {
        super.triggerEvent(state, level, pos, b0, b1);
        return level.getBlockEntity(pos) instanceof WoodenMilkMixerBlockEntity mixer && mixer.triggerEvent(b0, b1);
    }
    
    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide() && type == ModBlockEntities.WOODEN_MILK_MIXER.get()) {
            return (_, _, _, be) -> ((WoodenMilkMixerBlockEntity) be).tickCrank();
        }
        return null;
    }
    
    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof WoodenMilkMixerBlockEntity mixer)) return InteractionResult.TRY_WITH_EMPTY_HAND;
        
        boolean toReturn;
        
        if (stack.isEmpty()) return InteractionResult.TRY_WITH_EMPTY_HAND;
        
        if (player.isShiftKeyDown()) {
            if (level.isClientSide()) {
                toReturn = mixer.canExtract();
            } else {
                toReturn = mixer.tryExtract(player);
            }
            
            if (toReturn) return InteractionResult.SUCCESS;
        }
        
        if (level.isClientSide()) {
            toReturn = mixer.canInsert(stack);
        } else {
            toReturn = mixer.tryInsert(stack, player.isCreative());
        }
        
        if (toReturn) return InteractionResult.SUCCESS;
        
        if (mixer.resolveTargetSlot(stack) != -1) return InteractionResult.CONSUME;
        
        return InteractionResult.PASS;
    }
    
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof WoodenMilkMixerBlockEntity mixer)) return InteractionResult.PASS;
        
        boolean toReturn;
        
        if (player.isShiftKeyDown()) {
            if (level.isClientSide()) {
                toReturn = mixer.canExtract();
            } else {
                toReturn = mixer.tryExtract(player);
            }
            
            if (toReturn) return InteractionResult.SUCCESS;
            
            return InteractionResult.PASS;
        }
        
        if (level.isClientSide()) {
            toReturn = mixer.canCrank();
        } else {
            toReturn = mixer.tryCrank(player);
        }
        
        if (toReturn) return InteractionResult.SUCCESS;
        
        return InteractionResult.PASS;
    }
}