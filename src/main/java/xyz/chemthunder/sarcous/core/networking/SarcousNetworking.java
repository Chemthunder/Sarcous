package xyz.chemthunder.sarcous.core.networking;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import xyz.chemthunder.sarcous.core.networking.clientbound.GeolocatorPingPayload;
import xyz.chemthunder.sarcous.core.networking.clientbound.SyncDepositsPayload;
import xyz.chemthunder.sarcous.core.networking.clientbound.SyncOverclockedPayload;

/**
 * @author Chemthunder
 */
public interface SarcousNetworking {
    static void typePayloads() {
        PayloadTypeRegistry.playS2C().register(GeolocatorPingPayload.TYPE, GeolocatorPingPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(SyncDepositsPayload.TYPE, SyncDepositsPayload.CODEC);
        PayloadTypeRegistry.playS2C().register(SyncOverclockedPayload.TYPE, SyncOverclockedPayload.CODEC);
    }

    @Environment(EnvType.CLIENT)
    static void clientbound() {
        ClientPlayNetworking.registerGlobalReceiver(GeolocatorPingPayload.TYPE, new GeolocatorPingPayload.Receiver());
        ClientPlayNetworking.registerGlobalReceiver(SyncDepositsPayload.TYPE, new SyncDepositsPayload.Receiver());
        ClientPlayNetworking.registerGlobalReceiver(SyncOverclockedPayload.TYPE, new SyncOverclockedPayload.Reciever());
    }

    static void serverbound() {

    }
}
