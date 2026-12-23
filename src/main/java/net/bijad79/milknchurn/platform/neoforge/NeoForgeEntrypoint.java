package net.bijad79.milknchurn.platform.neoforge;

//? if neoforge {
import net.bijad79.milknchurn.CommonClass;
import net.bijad79.milknchurn.Constants;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(Constants.MOD_ID)
public class NeoForgeEntrypoint {
    public NeoForgeEntrypoint(IEventBus eventBus) {
        CommonClass.init();
        NeoForgeRegistryHelper.register(eventBus);
    }
}
//?}