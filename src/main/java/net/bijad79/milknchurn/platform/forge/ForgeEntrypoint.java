package net.bijad79.milknchurn.platform.forge;

//? if forge && >=1.21.10 {
import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.event.MilkInteractionHandler;
import net.minecraft.world.InteractionResult;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;

@Mod(Constants.MOD_ID)
public class ForgeEntrypoint {
    public ForgeEntrypoint(FMLJavaModLoadingContext context) {
        Constants.LOG.info("Hello Forge world!");
        CommonClass.init();

        ForgeRegistryHelper.register(context.getModBusGroup());
        PlayerInteractEvent.EntityInteractSpecific.BUS.addListener(ForgeEntrypoint::onEntityInteract);

        //? if >=26.1 {
        if (FMLEnvironment.dist.isClient()) {
            ForgeClientEvents.register();
        }
        //?}
    }

    public static boolean onEntityInteract(PlayerInteractEvent.EntityInteractSpecific event) {
        InteractionResult result = MilkInteractionHandler.tryBottleMilk(event.getEntity(), event.getHand(), event.getTarget());

        if (result.consumesAction()) {
            event.setCancellationResult(result);
            return true;
        }
        return false;
    }
}
//?} else if forge && >=1.21.6 {
/*import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.registry.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Constants.MOD_ID)
public class ForgeEntrypoint {

    public ForgeEntrypoint(FMLJavaModLoadingContext context) {
        Constants.LOG.info("Hello Forge world!");
        CommonClass.init();
        var modBusGroup = context.getModBusGroup();
        ForgeRegistryHelper.register(modBusGroup);
        BuildCreativeModeTabContentsEvent.getBus(modBusGroup).addListener(ForgeEntrypoint::addCreative);
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
                        event.accept(ModItems.SAMPLE_BLOCK_ITEM.get());
                                    event.accept(ModItems.CHARGED_TOKEN.get());
                    }
    }
}
*///?} else if forge {
/*import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.registry.ModItems;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Constants.MOD_ID)
public class ForgeEntrypoint {

    public ForgeEntrypoint(FMLJavaModLoadingContext context) {
        Constants.LOG.info("Hello Forge world!");
        CommonClass.init();
        var modBus = context.getModEventBus();
        ForgeRegistryHelper.register(modBus);
        modBus.addListener(ForgeEntrypoint::addCreative);
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.INGREDIENTS) {
                        event.accept(ModItems.SAMPLE_BLOCK_ITEM.get());
                                    event.accept(ModItems.CHARGED_TOKEN.get());
                    }
    }
}
*///?}
