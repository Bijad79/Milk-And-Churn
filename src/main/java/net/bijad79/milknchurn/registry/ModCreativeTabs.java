package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.Services;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

import java.util.function.Supplier;

public final class ModCreativeTabs {

    public static final Supplier<CreativeModeTab> MAIN_TAB = Services.REGISTRY.registerCreativeTab(
            "main",
            builder -> builder
                    .title(Component.translatable("itemGroup." + Constants.MOD_ID + ".main"))
                    .icon(() -> new ItemStack(Items.MILK_BUCKET))
                    .displayItems((params, output) -> {
                        // Phase 2+ items and blocks will be added here
                    })
    );

    private ModCreativeTabs() {
    }

    public static void init() {
        Constants.LOG.debug("Registered creative tabs for {}", Constants.MOD_ID);
    }
}