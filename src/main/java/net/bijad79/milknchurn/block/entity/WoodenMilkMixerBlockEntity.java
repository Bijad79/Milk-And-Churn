package net.bijad79.milknchurn.block.entity;

import net.bijad79.milknchurn.registry.ModBlockEntities;
import net.bijad79.milknchurn.registry.ModItems;
import net.minecraft.core.BlockPos;
//? if <= 26.3
//import net.minecraft.core.HolderLookup;
//? else
import net.minecraft.core.HolderGetter;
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

public class WoodenMilkMixerBlockEntity extends BlockEntity implements ListBackedContainer {
    private static final int MAX_BATCH = 4;
    private static final int MAX_CRANKS = 4;
    private static final int MILK_SLOT = 0;
    private static final int FLAVOR_SLOT = 1;
    private static final int CRANK_EVENT_ID = 1;
    private static final int RESET_CRANK_EVENT_ID = 2;
    
    private final NonNullList<ItemStack> items = NonNullList.withSize(2, ItemStack.EMPTY);
    private int cranks = 0;
    
    public WoodenMilkMixerBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntities.WOODEN_MILK_MIXER.get(), blockPos, blockState);
    }
    
    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, items);
        output.putInt("cranks", cranks);
    }
    
    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        items.clear();
        ContainerHelper.loadAllItems(input, items);
        cranks = Math.clamp(input.getIntOr("cranks", 0), 0, MAX_CRANKS);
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
    
    private void sync() {
        if (level != null && !level.isClientSide()) {
            setChanged();
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_ALL);
        }
    }
    
    @Override
    public boolean triggerEvent(int b0, int b1) {
        if (b0 == CRANK_EVENT_ID) {
            return true;
        }
        
        if (b0 == RESET_CRANK_EVENT_ID) {
            return true;
        }
        
        return super.triggerEvent(b0, b1);
    }
    
    @Override
    public int getMaxStackSize() {
        return MAX_BATCH;
    }
    
    @Override
    public NonNullList<ItemStack> getItems() {
        return items;
    }
    
    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }
    
    public boolean tryInsert(ItemStack stack, boolean creative) {
        if (!canInsert(stack)) return false;
        
        int slot = resolveTargetSlot(stack);
        ItemStack existing = items.get(slot);
        
        if (existing.isEmpty()) {
            items.set(slot, stack.copyWithCount(1));
        } else {
            existing.grow(1);
        }
        
        if (!creative) {
            stack.shrink(1);
        }
        
        sync();
        if (level != null) {
            level.playSound(null, worldPosition, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.75f, 0.9f);
        }
        return true;
    }
    
    public boolean canInsert(ItemStack stack) {
        if (stack.isEmpty() || cranks > 0) return false;
        
        int slot = resolveTargetSlot(stack);
        if (slot == -1) return false;
        
        ItemStack existing = items.get(slot);
        if (!existing.isEmpty() && !ItemStack.isSameItemSameComponents(existing, stack)) return false;
        
        return existing.isEmpty() || (existing.getCount() < MAX_BATCH && existing.getCount() < existing.getMaxStackSize());
    }
    
    public int resolveTargetSlot(ItemStack stack) {
        if (stack.is(ModItems.BOTTLED_WHOLE_MILK.get())) {
            return MILK_SLOT;
        } else if (stack.is(ModItems.BLUEBERRY.get())) {
            return FLAVOR_SLOT;
        }
        
        return -1;
    }
    
    public boolean tryExtract(Player player) {
        if (!canExtract()) return false;
        
        int slot = resolveExtractSlot();
        ItemStack extracted = items.get(slot);
        
        items.set(slot, ItemStack.EMPTY);
        
        cranks = 0;
        sync();
        if (level != null) {
            level.playSound(null, worldPosition, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5f, 0.85f);
        }
        
        player.getInventory().placeItemBackInInventory(extracted, Prediction.SERVER_ONLY);
        return true;
    }
    
    public boolean canExtract() {
        return resolveExtractSlot() != -1;
    }
    
    private int resolveExtractSlot() {
        if (!items.get(FLAVOR_SLOT).isEmpty()) {
            return FLAVOR_SLOT;
        } else if (!items.get(MILK_SLOT).isEmpty()) {
            return MILK_SLOT;
        }
        
        return -1;
    }
    
    public boolean tryCrank(Player player) {
        if (!canCrank()) return false;
        
        ItemStack milkItem = items.get(MILK_SLOT);
        ItemStack flavorItem = items.get(FLAVOR_SLOT);
        
        cranks++;
        
        if (cranks < MAX_CRANKS) {
            sync();
            if (level != null) {
                level.playSound(null, worldPosition, SoundEvents.BARREL_OPEN, SoundSource.BLOCKS, 0.6f, 1.0f);
            }
            return true;
        }
        
        int batchSize = Math.min(milkItem.count(), flavorItem.count());
        milkItem.shrink(batchSize);
        flavorItem.shrink(batchSize);
        
        if (milkItem.isEmpty()) {
            items.set(MILK_SLOT, ItemStack.EMPTY);
        }
        if (flavorItem.isEmpty()) {
            items.set(FLAVOR_SLOT, ItemStack.EMPTY);
        }
        
        cranks = 0;
        player.getInventory().placeItemBackInInventory(new ItemStack(ModItems.BLUEBERRY_MILK.get(), batchSize), Prediction.SERVER_ONLY);
        sync();
        if (level != null) {
            level.playSound(null, worldPosition, SoundEvents.BARREL_OPEN, SoundSource.BLOCKS, 0.6f, 1.0f);
        }
        return true;
    }
    
    public boolean canCrank() {
        ItemStack milkItem = items.get(MILK_SLOT);
        ItemStack flavorItem = items.get(FLAVOR_SLOT);
        
        return !milkItem.isEmpty() && !flavorItem.isEmpty();
    }
}