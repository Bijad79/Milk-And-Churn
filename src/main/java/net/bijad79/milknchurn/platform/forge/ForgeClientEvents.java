package net.bijad79.milknchurn.platform.forge;

//? if forge {
/*import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.block.renderer.WoodenMilkMixerRenderer;
import net.bijad79.milknchurn.recipe.cache.ClientMilkMixingRecipes;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
//? if >=26.4 {
import net.bijad79.milknchurn.block.entity.WoodenMilkMixerBlockEntity;
import net.bijad79.milknchurn.registry.keys.ModIds;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraftforge.registries.RegisterEvent;
//?} else {
/^import net.bijad79.milknchurn.registry.ModBlockEntities;
 ^///?}

@Mod.EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public final class ForgeClientEvents {
    @SubscribeEvent
    public static void onLoggingOut(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientMilkMixingRecipes.clear();
    }
    
    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(WoodenMilkMixerRenderer.LAYER_LOCATION, WoodenMilkMixerRenderer::createBodyLayer);
    }
    
    //? if >=26.4 {
    @SubscribeEvent
    public static void onRegisterClient(RegisterEvent event) {
        BlockEntityRendererProvider<WoodenMilkMixerBlockEntity, WoodenMilkMixerRenderer.WoodenMilkMixerRendererState> provider = WoodenMilkMixerRenderer::new;
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, ModIds.WOODEN_MILK_MIXER.block().identifier(), () -> provider);
    }
    //?} else {
    /^@SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.WOODEN_MILK_MIXER.get(), WoodenMilkMixerRenderer::new);
    }
    ^///?}
}
*///?}