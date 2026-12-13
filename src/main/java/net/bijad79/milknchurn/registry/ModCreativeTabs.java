package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.Services;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

import java.util.function.Supplier;

import static net.bijad79.milknchurn.registry.ModItems.*;
import static net.bijad79.milknchurn.registry.ModBlocks.*;

public final class ModCreativeTabs {
    public static final Supplier<CreativeModeTab> MAIN_TAB = Services.REGISTRY.registerCreativeTab(
            "main",
            builder -> builder
                    .title(Component.translatable("itemGroup." + Constants.MOD_ID + ".main"))
                    .icon(() -> new ItemStack(BOTTLED_WHOLE_MILK.get()))
                    .displayItems((params, output) -> {
                        output.accept(BOTTLED_WHOLE_MILK.get());
                        output.accept(RICH_HIGHLAND_MILK.get());
                        output.accept(FRESH_GOAT_MILK.get());
                        output.accept(CHOCOLATE_MILK.get());
                        output.accept(BLUEBERRY_MILK.get());
                        output.accept(STRAWBERRY_MILK.get());
                        output.accept(BANANA_MILK.get());
                        output.accept(BLUEBERRY.get());
                        output.accept(STRAWBERRY.get());
                        output.accept(BANANA.get());
                        output.accept(WOODEN_MILK_MIXER.get().asItem());
                    })
    );

    private ModCreativeTabs() {}

    public static void init() {}
}