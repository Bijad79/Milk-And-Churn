package net.bijad79.milknchurn.block;

import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.bijad79.milknchurn.recipe.MilkMixingRecipeInput;
import net.bijad79.milknchurn.registry.ModBlockEntities;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.minecraft.core.BlockPos;
//? if >=26.4 {
/*import net.minecraft.core.HolderGetter;
*///?} else {
import net.minecraft.core.HolderLookup;
//?}
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.Prediction;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;

public class WoodenMilkMixerBlockEntity extends BlockEntity {
    public static final int BASE_MILK_COLOR = 0xFFFFFFFF;
    private static final int MAX_BATCH = 4;
    private static final int MAX_CRANKS = 4;
    private static final int MILK_SLOT = 0;
    private static final int FLAVOR_SLOT = 1;
    private static final int CRANK_EVENT_ID = 1;
    private static final int RESET_CRANK_EVENT_ID = 2;

    private static final RecipeManager.CachedCheck<MilkMixingRecipeInput, MilkMixingRecipe> RECIPE_CHECK =
            RecipeManager.createCheck(ModRecipes.MILK_MIXING_TYPE.get());

    private final NonNullList<ItemStack> items = NonNullList.withSize(2, ItemStack.EMPTY);
    private int cranks = 0;
    private int targetLiquidColor = MilkMixingRecipe.DEFAULT_LIQUID_COLOR;
    private float prevAnimAngle;
    private float animAngle;
    private float targetAnimAngle;

    public WoodenMilkMixerBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntities.WOODEN_MILK_MIXER.get(), blockPos, blockState);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.items, true);
        output.putInt("cranks", this.cranks);
        output.putInt("target_liquid_color", this.targetLiquidColor);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.items.clear();
        ContainerHelper.loadAllItems(input, this.items);
        this.cranks = input.getIntOr("cranks", 0);
        this.targetLiquidColor = input.getIntOr("target_liquid_color", MilkMixingRecipe.DEFAULT_LIQUID_COLOR);
    }

    @Override
    //? if >=26.4 {
    /*public CompoundTag getUpdateTag(HolderGetter.Provider registries) {
    *///?} else {
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
    //?}
        return this.saveCustomOnly(registries);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        if (this.level != null) {
            Containers.dropContents(this.level, pos, this.items);
        }
    }

    public boolean tryInsert(ServerLevel level, ItemStack stack, boolean creative) {
        if (stack.isEmpty() || this.cranks > 0) {
            return false;
        }

        int targetSlot = resolveTargetSlot(level, stack);
        if (targetSlot == -1) {
            return false;
        }
        insertIntoSlot(targetSlot, stack);

        if (!creative) {
            stack.shrink(1);
        }
        sync();
        level.playSound(null, this.worldPosition, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5F, 1.0F);
        return true;
    }

    public boolean tryExtract(ServerLevel level, Player player) {
        int slot;
        if (!this.items.get(FLAVOR_SLOT).isEmpty()) {
            slot = FLAVOR_SLOT;
        } else if (!this.items.get(MILK_SLOT).isEmpty()) {
            slot = MILK_SLOT;
        } else {
            return false;
        }

        ItemStack extracted = this.items.get(slot);
        this.items.set(slot, ItemStack.EMPTY);

        boolean wasCranked = this.cranks > 0;
        resetProgress();
        sync();

        if (wasCranked) {
            level.blockEvent(this.worldPosition, this.getBlockState().getBlock(), RESET_CRANK_EVENT_ID, 0);
        }

        player.getInventory().placeItemBackInInventory(extracted, Prediction.SERVER_ONLY);
        level.playSound(null, this.worldPosition, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5F, 0.85F);
        return true;
    }

    public boolean tryCrank(ServerLevel level, Player player) {
        ItemStack milk = this.items.get(MILK_SLOT);
        ItemStack flavor = this.items.get(FLAVOR_SLOT);
        if (milk.isEmpty() || flavor.isEmpty()) {
            return false;
        }

        MilkMixingRecipeInput input = new MilkMixingRecipeInput(milk, flavor);
        Optional<RecipeHolder<MilkMixingRecipe>> match = RECIPE_CHECK.getRecipeFor(input, level);
        if (match.isEmpty()) {
            return false;
        }

        MilkMixingRecipe recipe = match.get().value();
        this.targetLiquidColor = recipe.liquidColor();
        this.cranks++;
        level.blockEvent(this.worldPosition, getBlockState().getBlock(), CRANK_EVENT_ID, 0);

        if (this.cranks < MAX_CRANKS) {
            sync();
            level.playSound(null, this.worldPosition, SoundEvents.GENERIC_SPLASH, SoundSource.BLOCKS, 0.6F, 1.0F + this.cranks * 0.15F);
            level.sendParticles(ParticleTypes.SPLASH,
                    this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.9, this.worldPosition.getZ() + 0.5,
                    6, 0.2, 0.1, 0.2, 0.02);
            return true;
        }

        completeBatch(level, player, recipe, input);
        return true;
    }

    @Override
    public boolean triggerEvent(int id, int param) {
        if (id == CRANK_EVENT_ID) {
            this.targetAnimAngle += 90.0f;
            return true;
        }
        if (id == RESET_CRANK_EVENT_ID) {
            this.targetAnimAngle = Mth.floor(this.targetAnimAngle / 360.0f) * 360.0f;
            return true;
        }
        return super.triggerEvent(id, param);
    }

    public void tickClient() {
        this.prevAnimAngle = this.animAngle;
        this.animAngle += (this.targetAnimAngle - this.animAngle) * 0.35f;

        if (Math.abs(this.targetAnimAngle - this.animAngle) < 0.01f && this.targetAnimAngle >= 360.0f) {
            float fullTurns = Mth.floor(this.targetAnimAngle / 360.0f) * 360.0f;
            this.targetAnimAngle -= fullTurns;
            this.animAngle -= fullTurns;
            this.prevAnimAngle -= fullTurns;
        }
    }

    public float getInterpolatedAngle(float partialTick) {
        return Mth.lerp(partialTick, this.prevAnimAngle, this.animAngle);
    }

    public float getFillProgress() {
        return Math.clamp((float) this.items.get(MILK_SLOT).getCount() / MAX_BATCH, 0.0f, 1.0f);
    }

    public boolean hasItems() {
        return !this.items.get(MILK_SLOT).isEmpty() || !this.items.get(FLAVOR_SLOT).isEmpty();
    }

    public boolean canCrank() {
        return this.cranks < MAX_CRANKS && !this.items.get(MILK_SLOT).isEmpty() && !this.items.get(FLAVOR_SLOT).isEmpty();
    }

    public boolean canAcceptAnyMore() {
        return this.cranks == 0 && (!isSlotFull(MILK_SLOT) || !isSlotFull(FLAVOR_SLOT));
    }

    public int getLiquidColor() {
        if (this.items.get(FLAVOR_SLOT).isEmpty() || this.cranks == 0) {
            return BASE_MILK_COLOR;
        }

        return ARGB.linearLerp((float) this.cranks / MAX_CRANKS, BASE_MILK_COLOR, this.targetLiquidColor);
    }

    private void sync() {
        setChanged();
        if (this.level != null && !this.level.isClientSide()) {
            BlockState state = getBlockState();
            this.level.sendBlockUpdated(this.worldPosition, state, state, Block.UPDATE_CLIENTS);
        }
    }

    private void resetProgress() {
        this.cranks = 0;
        this.targetLiquidColor = MilkMixingRecipe.DEFAULT_LIQUID_COLOR;
    }

    private int resolveTargetSlot(ServerLevel level, ItemStack stack) {
        ItemStack currentMilk = this.items.get(MILK_SLOT);
        ItemStack currentFlavor = this.items.get(FLAVOR_SLOT);

        for (RecipeHolder<?> holder : level.recipeAccess().getRecipes()) {
            if (!(holder.value() instanceof MilkMixingRecipe recipe)) {
                continue;
            }
            if (recipe.milk().test(stack) && (currentFlavor.isEmpty() || recipe.flavor().test(currentFlavor)) && canAcceptInSlot(MILK_SLOT, stack)) {
                return MILK_SLOT;
            }
            if (recipe.flavor().test(stack) && (currentMilk.isEmpty() || recipe.milk().test(currentMilk)) && canAcceptInSlot(FLAVOR_SLOT, stack)) {
                return FLAVOR_SLOT;
            }
        }
        return -1;
    }

    private boolean isSlotFull(int slot) {
        ItemStack existing = this.items.get(slot);
        return !existing.isEmpty() && (existing.getCount() >= MAX_BATCH || existing.getCount() >= existing.getMaxStackSize());
    }

    private boolean canAcceptInSlot(int slot, ItemStack stack) {
        ItemStack existing = this.items.get(slot);
        return existing.isEmpty() || (existing.getCount() < MAX_BATCH && existing.getCount() < existing.getMaxStackSize() && ItemStack.isSameItemSameComponents(existing, stack));
    }

    private void insertIntoSlot(int slot, ItemStack stack) {
        ItemStack existing = this.items.get(slot);
        if (existing.isEmpty()) {
            this.items.set(slot, stack.copyWithCount(1));
        } else {
            existing.grow(1);
        }
    }

    private void completeBatch(ServerLevel level, Player player, MilkMixingRecipe recipe, MilkMixingRecipeInput input) {
        int batch = Math.min(this.items.get(MILK_SLOT).getCount(), this.items.get(FLAVOR_SLOT).getCount());

        consumeFromSlot(MILK_SLOT, batch);
        consumeFromSlot(FLAVOR_SLOT, batch);
        resetProgress();
        sync();

        for (int i = 0; i < batch; i++) {
            ItemStack result = recipe.assemble(input);
            if (!player.addItem(result)) {
                Containers.dropItemStack(level,
                        this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 1.0, this.worldPosition.getZ() + 0.5,
                        result);
            }
        }

        level.playSound(null, this.worldPosition, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 0.8F, 1.0F);
        level.sendParticles(ParticleTypes.HAPPY_VILLAGER,
                this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 1.0, this.worldPosition.getZ() + 0.5,
                5, 0.25, 0.15, 0.25, 0.0);
    }

    private void consumeFromSlot(int slot, int count) {
        ItemStack stack = this.items.get(slot);
        stack.shrink(count);
        if (stack.isEmpty()) {
            this.items.set(slot, ItemStack.EMPTY);
        }
    }
}
