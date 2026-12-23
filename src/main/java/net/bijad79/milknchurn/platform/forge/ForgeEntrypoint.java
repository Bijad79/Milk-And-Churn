package net.bijad79.milknchurn.platform.forge;

//? if forge {
import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(Constants.MOD_ID)
public class ForgeEntrypoint {
    public ForgeEntrypoint(FMLJavaModLoadingContext context) {
        CommonClass.init();
        var modBusGroup = context.getModBusGroup();
        ForgeRegistryHelper.register(modBusGroup);
    }
}
//?}