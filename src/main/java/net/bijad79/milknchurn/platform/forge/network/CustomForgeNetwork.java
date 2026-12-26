package net.bijad79.milknchurn.platform.forge.network;

//? if forge {
/*import net.bijad79.milknchurn.Constants;
import net.bijad79.milknchurn.recipe.cache.ClientMilkMixingRecipes;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.network.CustomPayloadEvent;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;

public final class CustomForgeNetwork {
    private static final int PROTOCOL_VERSION = 1;
    
    public static final SimpleChannel CHANNEL = ChannelBuilder
            .named(Constants.id("main"))
            .networkProtocolVersion(PROTOCOL_VERSION)
            .simpleChannel()
            .play()
            .clientbound()
            .add(SyncMilkMixingRecipesPacket.class, SyncMilkMixingRecipesPacket.STREAM_CODEC, CustomForgeNetwork::handleSync)
            .build();
    
    public static void init() {}
    
    private static void handleSync(SyncMilkMixingRecipesPacket packet, CustomPayloadEvent.Context context) {
        context.enqueueWork(() -> ClientMilkMixingRecipes.update(packet.recipes()));
        context.setPacketHandled(true);
    }
    
    public static void sendToPlayer(ServerPlayer player, SyncMilkMixingRecipesPacket packet) {
        CHANNEL.send(packet, PacketDistributor.PLAYER.with(player));
    }
    
    public static void sendToAll(SyncMilkMixingRecipesPacket packet) {
        CHANNEL.send(packet, PacketDistributor.ALL.noArg());
    }
}
*///?}