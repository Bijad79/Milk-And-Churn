package net.bijad79.milknchurn.platform.forge;

//? if forge && >=26.1 {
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

        var modBusGroup = context.getModBusGroup();
        ForgeRegistryHelper.register(modBusGroup);
        PlayerInteractEvent.EntityInteractSpecific.BUS.addListener(ForgeEntrypoint::onEntityInteract);

        //? if >=26.4 {
        if (FMLEnvironment.dist.isClient()) {
            ForgeClientEvents.register(modBusGroup);
        }
        //?} else if >=26.1 {
        /*if (FMLEnvironment.dist.isClient()) {
            ForgeClientEvents.register();
        }
        *///?}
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
//?}