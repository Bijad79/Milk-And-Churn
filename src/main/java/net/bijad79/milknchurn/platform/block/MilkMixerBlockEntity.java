package net.bijad79.milknchurn.platform.block;

import net.bijad79.milknchurn.recipe.MilkMixingRecipe;
import net.bijad79.milknchurn.recipe.MilkMixingRecipeInput;
import net.bijad79.milknchurn.registry.ModBlockEntities;
import net.bijad79.milknchurn.registry.ModRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

import java.util.Optional;

public class MilkMixerBlockEntity extends BlockEntity {
    private final int MAX_BATCH = 4;
    private final int MAX_CRANKS = 3;
    private final int MILK_SLOT = 0;
    private final int FLAVOR_SLOT = 1;

    private final NonNullList<ItemStack> items = NonNullList.withSize(2, ItemStack.EMPTY);
    private int cranks = 0;

    public MilkMixerBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(ModBlockEntities.MILK_MIXER.get(), blockPos, blockState);
    }

    @Override
    protected void saveAdditional(ValueOutput output) {
        super.saveAdditional(output);
        ContainerHelper.saveAllItems(output, this.items, true);
        output.putInt("cranks", this.cranks);
    }

    @Override
    protected void loadAdditional(ValueInput input) {
        super.loadAdditional(input);
        this.items.clear();
        ContainerHelper.loadAllItems(input, this.items);
        this.cranks = input.getIntOr("cranks", this.cranks);
    }

    @Override
    public void preRemoveSideEffects(BlockPos pos, BlockState state) {
        if (this.level != null) {
            Containers.dropContents(this.level, pos, this.items);
        }
    }

    public boolean tryInsert(ServerLevel level, ItemStack stack, boolean creative) {
        if (stack.isEmpty()) {
            return false;
        }

        int targetSlot = -1;
        for (RecipeHolder<?> holder : level.recipeAccess().getRecipes()) {
            if (holder.value() instanceof MilkMixingRecipe recipe) {
                if (recipe.milk().test(stack)) {
                    targetSlot = MILK_SLOT;
                    break;
                }
                if (recipe.flavor().test(stack)) {
                    targetSlot = FLAVOR_SLOT;
                    break;
                }
            }
        }

        if (targetSlot == -1) {
            return false;
        }

        ItemStack existing = this.items.get(targetSlot);
        if (existing.isEmpty()) {
            this.items.set(targetSlot, stack.copyWithCount(1));
        } else if (existing.getCount() < MAX_BATCH && existing.getCount() < existing.getMaxStackSize() && ItemStack.isSameItemSameComponents(existing, stack)) {
            existing.grow(1);
        } else {
            return false;
        }

        if (!creative) {
            stack.shrink(1);
        }
        this.cranks = 0;
        setChanged();
        level.playSound(null, this.worldPosition, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5F, 1.0F);
        return true;
    }

    public boolean tryExtract(Player player) {
        int slot;

        if (!this.items.get(FLAVOR_SLOT).isEmpty()) {
            slot = FLAVOR_SLOT;
        } else if (!this.items.get(MILK_SLOT).isEmpty()) {
            slot = MILK_SLOT;
        } else {
            slot = -1;
        }

        if (slot == -1) {
            return false;
        }

        ItemStack extracted = this.items.get(slot);
        this.items.set(slot, ItemStack.EMPTY);
        this.cranks = 0;
        setChanged();

        player.getInventory().placeItemBackInInventory(extracted, Prediction.SERVER_ONLY);
        assert this.level != null;
        this.level.playSound(null, this.worldPosition, SoundEvents.ITEM_PICKUP, SoundSource.BLOCKS, 0.5F, 0.85F);

        return true;
    }

    public boolean tryCrank(ServerLevel level, Player player) {
        ItemStack milk = this.items.get(MILK_SLOT);
        ItemStack flavor = this.items.get(FLAVOR_SLOT);
        if (milk.isEmpty() || flavor.isEmpty()) {
            return false;
        }

        MilkMixingRecipeInput input = new MilkMixingRecipeInput(milk, flavor);
        Optional<RecipeHolder<MilkMixingRecipe>> match = level.recipeAccess().getRecipeFor(ModRecipes.MILK_MIXING_TYPE.get(), input, level);

        if (match.isEmpty()) {
            return false;
        }

        this.cranks++;
        if (this.cranks < MAX_CRANKS) {
            setChanged();
            level.playSound(null, this.worldPosition, SoundEvents.GENERIC_SPLASH, SoundSource.BLOCKS, 0.6F, 1.0F + this.cranks * 0.15F);
            level.sendParticles(ParticleTypes.SPLASH, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 0.9, this.worldPosition.getZ() + 0.5,
                    6, 0.2, 0.1, 0.2, 0.02);
            return true;
        }

        MilkMixingRecipe recipe = match.get().value();
        int batch = Math.min(milk.getCount(), flavor.getCount());

        milk.shrink(batch);
        flavor.shrink(batch);
        if (milk.isEmpty()) {
            this.items.set(MILK_SLOT, ItemStack.EMPTY);
        }
        if (flavor.isEmpty()) {
            this.items.set(FLAVOR_SLOT, ItemStack.EMPTY);
        }

        this.cranks = 0;
        setChanged();

        for (int i = 0; i < batch; i++) {
            ItemStack result = recipe.assemble(input);
            if (!player.addItem(result)) {
                Containers.dropItemStack(level, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 1.0, this.worldPosition.getZ() + 0.5, result);
            }
        }

        level.playSound(null, this.worldPosition, SoundEvents.BOTTLE_FILL, SoundSource.BLOCKS, 0.8F, 1.0F);
        level.sendParticles(ParticleTypes.HAPPY_VILLAGER, this.worldPosition.getX() + 0.5, this.worldPosition.getY() + 1.0, this.worldPosition.getZ() + 0.5,
                5, 0.25, 0.15, 0.25, 0.0);
        return true;
    }
}
