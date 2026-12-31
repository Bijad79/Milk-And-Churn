package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.services.Services;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;

import java.util.function.Supplier;

import static net.bijad79.milknchurn.registry.ModItems.*;

public class ModCreativeTabs {

    public static final Supplier<CreativeModeTab> MAIN_TAB = Services.REGISTRY.registerCreativeTab("main", builder -> builder
            .title(Component.translatable("itemGroup." + Constants.MOD_ID + ".main"))
            .icon(() -> BOTTLED_WHOLE_MILK.get().getDefaultInstance())
            .displayItems((_, output) -> {
                output.accept(BOTTLED_WHOLE_MILK.get());
                output.accept(RICH_HIGHLAND_MILK.get());
                output.accept(FRESH_GOAT_MILK.get());
                output.accept(SKIM_MILK.get());
                output.accept(BUTTERMILK.get());
                output.accept(CHOCOLATE_MILK.get());
                output.accept(BLUEBERRY_MILK.get());
                output.accept(STRAWBERRY_MILK.get());
                output.accept(BANANA_MILK.get());
                output.accept(BLUEBERRY.get());
                output.accept(STRAWBERRY.get());
                output.accept(BANANA.get());
                output.accept(SALT.get());
                output.accept(UNSALTED_BUTTER.get());
                output.accept(SALTED_FARMHOUSE_BUTTER.get());
                output.accept(SWEET_CREAM.get());
                output.accept(ModBlocks.WOODEN_MILK_MIXER.get());
                output.accept(ModBlocks.WOODEN_CHURN.get());
            }));

    public static void init(){}
}