package net.bijad79.milknchurn.platform.neoforge;

//? if neoforge && >=26.1 {
import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.client.renderer.WoodenMilkMixerRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
//? if >=26.4 {
/*import net.bijad79.milknchurn.block.WoodenMilkMixerBlockEntity;
import net.bijad79.milknchurn.registry.ModIds;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.neoforged.neoforge.registries.RegisterEvent;
*///?} else {
import net.bijad79.milknchurn.registry.ModBlockEntities;
//?}

@EventBusSubscriber(modid = Constants.MOD_ID, value = Dist.CLIENT)
public final class NeoForgeClientEvents {
    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(WoodenMilkMixerRenderer.LAYER_LOCATION, WoodenMilkMixerRenderer::createLayerDefinition);
    }

    //? if >=26.4 {
    /*@SubscribeEvent
    public static void onRegisterClient(RegisterEvent event) {
        BlockEntityRendererProvider<WoodenMilkMixerBlockEntity, WoodenMilkMixerRenderer.State> provider = WoodenMilkMixerRenderer::new;
        event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, ModIds.WOODEN_MILK_MIXER.block().identifier(), () -> provider);
    }
    *///?} else {
    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.WOODEN_MILK_MIXER.get(), WoodenMilkMixerRenderer::new);
    }
    //?}

    private NeoForgeClientEvents() {}
}
//?}
