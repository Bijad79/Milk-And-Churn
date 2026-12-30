package net.bijad79.milknchurn.mixin;

import net.bijad79.milknchurn.registry.ModItems;
import net.bijad79.milknchurn.registry.keys.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.LayeredCauldronBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockBehaviour.class)
public class WaterCauldronEvaporationMixin {
    
    @Inject(method = "isRandomlyTicking", at = @At(value = "HEAD"), cancellable = true)
    private void milk_and_churn$enableWaterCauldronRandomTick(BlockState state, CallbackInfoReturnable<Boolean> cir) {
        if (state.is(Blocks.WATER_CAULDRON)) cir.setReturnValue(true);
    }
    
    @Inject(method = "randomTick", at = @At(value = "HEAD"))
    private void milk_and_churn$evaporateWaterCauldron(BlockState state, ServerLevel level, BlockPos pos, RandomSource random, CallbackInfo ci) {
        if (!state.is(Blocks.WATER_CAULDRON)) return;
        
        BlockState belowState = level.getBlockState(pos.below());
        if (belowState.is(ModTags.Blocks.CAULDRON_HEAT_SOURCES) && (!belowState.is(BlockTags.CAMPFIRES) || CampfireBlock.isLitCampfire(belowState))) {
            if (random.nextFloat() < 0.25f) {
                LayeredCauldronBlock.lowerFillLevel(state, level, pos);
                Block.popResource(level, pos.above(), new ItemStack(ModItems.SALT.get()));
                level.playSound(null, pos, SoundEvents.FIRE_EXTINGUISH, SoundSource.BLOCKS, 0.35F, 1.4F + random.nextFloat() * 0.3F);
                level.sendParticles(ParticleTypes.CLOUD, pos.getX() + 0.5, pos.getY() + 0.9, pos.getZ() + 0.5, 4, 0.15, 0.05, 0.15, 0.02);
            }
        }
    }
}