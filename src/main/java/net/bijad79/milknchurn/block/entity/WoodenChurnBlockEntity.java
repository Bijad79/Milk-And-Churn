package net.bijad79.milknchurn.block.entity;

import net.bijad79.milknchurn.block.WoodenChurnBlock;
import net.bijad79.milknchurn.registry.ModBlockEntities;
import net.bijad79.milknchurn.registry.ModItems;
import net.minecraft.core.BlockPos;
//? if <= 26.3 {
/*import net.minecraft.core.HolderLookup;
 *///?} else {
import net.minecraft.core.HolderGetter;
//?}
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ListBackedContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

public class WoodenChurnBlockEntity extends BlockEntity implements ListBackedContainer {
    public static final int CREAM_SLOT = 0;
    public static final int MAX_BATCH = 4;
    public static final int MAX_PLUNGES = 5;
    
    private final NonNullList<ItemStack> items = NonNullList.withSize(1, ItemStack.EMPTY);
    private int plunges = 0;
    
    public WoodenChurnBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.WOODEN_CHURN.get(), pos, state);
    }
    
    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, items);
        output.putInt("Plunges", plunges);
    }
    
    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        items.set(CREAM_SLOT, ItemStack.EMPTY);
        ContainerHelper.loadAllItems(input, items);
        plunges = input.getIntOr("Plunges", 0);
    }
    
    @Override
    public @Nullable Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
    
    @Override
    //? if <= 26.3
    //public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
    //? else
    public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
        return saveCustomOnly(registries);
    }
    
    @Override
    public NonNullList<ItemStack> getItems() {
        return items;
    }
    
    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }
    
    @Override
    public int getMaxStackSize() {
        return MAX_BATCH;
    }
    
    private void sync() {
        if (level != null && !level.isClientSide()) {
            setChanged();
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
        }
    }
    
    public boolean tryInsert(ItemStack stack, boolean creative) {
        if (!canInsert(stack)) return false;
        
        int slot = resolveTargetSlot(stack);
        ItemStack existing = items.get(slot);
        
        if (existing.isEmpty()) {
            items.set(slot, stack.copyWithCount(1));
            plunges = 0;
        } else {
            existing.grow(1);
        }
        
        if (!creative) stack.shrink(1);
        
        if (level != null) {
            BlockState state = getBlockState();
            if (!state.getValue(WoodenChurnBlock.PLUNGER_UP)) {
                level.setBlock(worldPosition, state.setValue(WoodenChurnBlock.PLUNGER_UP, true), Block.UPDATE_ALL);
            }
        }
        
        sync();
        return true;
    }
    
    public boolean canInsert(ItemStack stack) {
        if (stack.isEmpty() || (plunges > 0 && !items.getFirst().isEmpty())) return false;
        
        int slot = resolveTargetSlot(stack);
        if (slot == -1) return false;
        
        ItemStack existing = items.get(slot);
        if (!existing.isEmpty() && !ItemStack.isSameItemSameComponents(existing, stack)) return false;
        
        return existing.isEmpty() || (existing.getCount() < MAX_BATCH && existing.getCount() < existing.getMaxStackSize());
    }
    
    public int resolveTargetSlot(ItemStack stack) {
        if (level == null || stack.isEmpty()) return -1;
        
        if (stack.is(ModItems.SWEET_CREAM.get())) return CREAM_SLOT;
        
        return -1;
    }
    
    public boolean tryExtract(Player player) {
        if (!hasInputItem()) return false;
        
        ItemStack extracted = items.getFirst();
        items.set(CREAM_SLOT, ItemStack.EMPTY);
        plunges = 0;
        
        if (level != null) {
            BlockState state = getBlockState();
            if (state.getValue(WoodenChurnBlock.PLUNGER_UP)) {
                level.setBlock(worldPosition, state.setValue(WoodenChurnBlock.PLUNGER_UP, false), Block.UPDATE_ALL);
            }
            level.playSound(null, worldPosition, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5f, 0.85f);
        }
        
        sync();
        player.getInventory().placeItemBackInInventory(extracted, Prediction.SERVER_ONLY);
        return true;
    }
    
    public boolean tryPlunge(Player player) {
        if (!hasInputItem()) return false;
        
        ItemStack sweetCream = items.getFirst();
        if (!sweetCream.is(ModItems.SWEET_CREAM.get())) return false;
        
        plunges++;
        
        if (level != null) {
            BlockState state = getBlockState();
            level.setBlock(worldPosition, state.setValue(WoodenChurnBlock.PLUNGER_UP, !state.getValue(WoodenChurnBlock.PLUNGER_UP)), Block.UPDATE_ALL);
        }
        
        if (plunges < MAX_PLUNGES) {
            if (level != null) level.playSound(null, worldPosition, SoundEvents.BOAT_PADDLE_WATER, SoundSource.BLOCKS, 1.0f, 0.85f + plunges * 0.08f);
            sync();
            return true;
        }
        
        int batchSize = sweetCream.getCount();
        items.set(CREAM_SLOT, ItemStack.EMPTY);
        plunges = 0;
        
        if (level != null) level.playSound(null, worldPosition, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 0.6f, 1.0f);
        
        player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.UNSALTED_BUTTER.get(), batchSize), Prediction.SERVER_ONLY);
        player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.BUTTERMILK.get(), batchSize), Prediction.SERVER_ONLY);
        sync();
        return true;
    }
    
    public boolean hasInputItem() {
        return !items.getFirst().isEmpty();
    }
}