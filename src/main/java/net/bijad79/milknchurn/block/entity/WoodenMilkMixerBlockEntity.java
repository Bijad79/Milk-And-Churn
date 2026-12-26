package net.bijad79.milknchurn.block.entity;

import net.bijad79.milknchurn.platform.services.Services;
import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.bijad79.milknchurn.recipe.MilkMixingRecipeInput;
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
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ListBackedContainer;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Optional;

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
        if (level == null || stack.isEmpty()) return -1;
        
        ItemStack milk = items.get(MILK_SLOT);
        ItemStack flavor = items.get(FLAVOR_SLOT);
        
        for (RecipeHolder<MilkMixingRecipe> holder : getRecipes()) {
            MilkMixingRecipe recipe = holder.value();
            boolean compatibleAsMilk = recipe.milk().test(stack) && (flavor.isEmpty() || recipe.flavor().test(flavor));
            if (compatibleAsMilk) return MILK_SLOT;
            
            boolean compatibleAsFlavor = recipe.flavor().test(stack) && (milk.isEmpty() || recipe.milk().test(milk));
            if (compatibleAsFlavor) return FLAVOR_SLOT;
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
        
        Optional<RecipeHolder<MilkMixingRecipe>> match = findMatchingRecipe(milkItem, flavorItem);
        if (match.isEmpty()) {
            cranks = 0;
            sync();
            return false;
        }
        
        cranks++;
        
        if (cranks < MAX_CRANKS) {
            sync();
            if (level != null) {
                level.playSound(null, worldPosition, SoundEvents.BARREL_OPEN, SoundSource.BLOCKS, 0.6f, 1.0f);
            }
            return true;
        }
        
        int batchSize = Math.min(milkItem.getCount(), flavorItem.getCount());
        MilkMixingRecipeInput input = new MilkMixingRecipeInput(milkItem, flavorItem);
        ItemStack result = match.get().value().assemble(input);
        result.setCount(result.getCount() * batchSize);
        
        milkItem.shrink(batchSize);
        flavorItem.shrink(batchSize);
        
        if (milkItem.isEmpty()) {
            items.set(MILK_SLOT, ItemStack.EMPTY);
        }
        if (flavorItem.isEmpty()) {
            items.set(FLAVOR_SLOT, ItemStack.EMPTY);
        }
        
        cranks = 0;
        player.getInventory().placeItemBackInInventory(result, Prediction.SERVER_ONLY);
        sync();
        if (level != null) {
            level.playSound(null, worldPosition, SoundEvents.BARREL_OPEN, SoundSource.BLOCKS, 0.6f, 1.0f);
        }
        return true;
    }
    
    public boolean canCrank() {
        return findMatchingRecipe(items.get(MILK_SLOT), items.get(FLAVOR_SLOT)).isPresent();
    }
    
    private List<RecipeHolder<MilkMixingRecipe>> getRecipes() {
        if (level == null) return List.of();
        return Services.PLATFORM.getMilkMixingRecipes(level);
    }
    
    private Optional<RecipeHolder<MilkMixingRecipe>> findMatchingRecipe(ItemStack milk, ItemStack flavor) {
        if (level == null || milk.isEmpty() || flavor.isEmpty()) return Optional.empty();
        MilkMixingRecipeInput input = new MilkMixingRecipeInput(milk, flavor);
        for (RecipeHolder<MilkMixingRecipe> holder : getRecipes()) {
            if (holder.value().matches(input, level)) {
                return Optional.of(holder);
            }
        }
        return Optional.empty();
    }
}