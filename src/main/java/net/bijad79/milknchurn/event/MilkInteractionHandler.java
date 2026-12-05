package net.bijad79.milknchurn.event;

import net.bijad79.milknchurn.registry.ModItems;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;

public class MilkInteractionHandler {

    private MilkInteractionHandler() {}

    public static InteractionResult tryBottleMilk(Player player, InteractionHand hand, Entity entity) {
        if (player.isSpectator()) {
            return InteractionResult.PASS;
        }

        ItemStack itemStack = player.getItemInHand(hand);
        if (!itemStack.is(Items.GLASS_BOTTLE)) {
            return InteractionResult.PASS;
        }
        if (!(entity instanceof LivingEntity livingEntity) || livingEntity.isBaby()) {
            return InteractionResult.PASS;
        }

        Item milkItem;
        SoundEvent soundEvent;

        if (entity.is(EntityTypes.COW)) {
            milkItem = ModItems.BOTTLED_WHOLE_MILK.get();
            soundEvent = SoundEvents.COW_MILK;
        } else if (entity.is(EntityTypes.GOAT)) {
            milkItem = ModItems.FRESH_GOAT_MILK.get();
            soundEvent = SoundEvents.GOAT_MILK;
        } else {
            return InteractionResult.PASS;
        }

        if (!player.level().isClientSide()) {
            player.level().playSound(null, entity.blockPosition(), soundEvent, SoundSource.PLAYERS, 1.0F, 1.0F);
            player.setItemInHand(hand, ItemUtils.createFilledResult(itemStack, player, new ItemStack(milkItem)));
        }

        return InteractionResult.SUCCESS;
    }
}