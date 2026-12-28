package net.bijad79.milknchurn.block.plant;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.InsideBlockEffectApplier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.function.Supplier;

public class BerryBushBlock extends SweetBerryBushBlock {
    private final Supplier<Item> berryItem;
    public static final VoxelShape[] BLUEBERRY_SHAPES = new VoxelShape[]{
            Block.box(4.0, 0.0, 4.0, 12.0, 8.0, 12.0),
            Block.box(3.0, 0.0, 3.0, 13.0, 10.0, 13.0),
            Block.box(2.0, 0.0, 2.0, 15.0, 15.0, 15.0),
            Block.box(1.0, 0.0, 1.0, 15.0, 16.0, 15.0)
    };
    public static final VoxelShape[] STRAWBERRY_SHAPES = new VoxelShape[]{
            Block.box(4.0, 0.0, 4.0, 12.0, 7.0, 12.0),
            Block.box(2.0, 0.0, 2.0, 14.0, 8.0, 14.0),
            Block.box(2.0, 0.0, 2.0, 14.0, 8.0, 14.0),
            Block.box(1.0, 0.0, 1.0, 15.0, 10.0, 15.0)
    };
    
    private final VoxelShape[] shapes;
    
    public BerryBushBlock(Properties properties, Supplier<Item> berryItem, VoxelShape[] shapes) {
        super(properties);
        this.berryItem = berryItem;
        this.shapes = shapes;
    }
    
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shapes[state.getValue(AGE)];
    }
    
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (state.getValue(AGE) <= 1) return InteractionResult.PASS;
        
        if (!level.isClientSide()) {
            int count = 1 + level.getRandom().nextInt(2) + (state.getValue(AGE) == 3 ? 1 : 0);
            player.getInventory().placeItemBackInInventory(new ItemStack(berryItem.get(), count), Prediction.SERVER_ONLY);
            level.playSound(null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1.0F, 0.8F + level.getRandom().nextFloat() * 0.4F);
            BlockState regrown = state.setValue(AGE, 1);
            level.setBlock(pos, regrown, UPDATE_CLIENTS);
            level.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, regrown));
        }
        
        return InteractionResult.SUCCESS;
    }
    
    @Override
    protected ItemStack getCloneItemStack(LevelReader level, BlockPos pos, BlockState state, boolean includeData) {
        return new ItemStack(berryItem.get());
    }
    
    @Override
    protected void entityInside(BlockState state, Level level, BlockPos pos, Entity entity, InsideBlockEffectApplier effectApplier, boolean isPrecise) {
        if (entity instanceof LivingEntity && !entity.is(EntityTypes.FOX) && !entity.is(EntityTypes.BEE)) {
            entity.makeStuckInBlock(state, new Vec3(0.8F, 0.75, 0.8F));
        }
    }
}