package net.bijad79.milknchurn.registry;

import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.platform.Services;
//? if >=1.21.2 {
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
//?}
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public final class ModItems {

//    public static final Supplier<Item> SAMPLE_BLOCK_ITEM = Services.REGISTRY.registerItem(
//            "sample_block",
//            properties -> new BlockItem(ModBlocks.SAMPLE_BLOCK.get(), properties),
//            //? if >=1.21.2 {
//            () -> new Item.Properties()
//                    .setId(ResourceKey.create(Registries.ITEM, Constants.id("sample_block")))
//            //?} else {
//            /*Item.Properties::new
//            *///?}
//    );
//
//    public static final Supplier<Item> CHARGED_TOKEN = Services.REGISTRY.registerItem(
//            "charged_token",
//            ChargedTokenItem::new,
//            //? if >=1.21.2 {
//            () -> new Item.Properties()
//                    .setId(ResourceKey.create(Registries.ITEM, Constants.id("charged_token")))
//                    .stacksTo(1)
//                    .component(ModDataComponents.CHARGE.get(), 0)
//            //?} else {
//            /*() -> new Item.Properties()
//                    .stacksTo(1)
//                    .component(ModDataComponents.CHARGE.get(), 0)
//            *///?}
//    );

    private ModItems() {}

    public static void init() {
        Constants.LOG.debug("Registered common items for {}", Constants.MOD_ID);
    }
}
