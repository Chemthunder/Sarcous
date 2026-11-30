package xyz.chemthunder.sarcous.core.networking.clientbound;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.client.event.GeolocatorPingEvents;

/**
 * @author Chemthunder
 */
public record GeolocatorPingPayload() implements CustomPacketPayload {
    public static final Type<GeolocatorPingPayload> TYPE = new Type<>(Sarcous.id("geolocator_ping"));

    public static final StreamCodec<RegistryFriendlyByteBuf, GeolocatorPingPayload> CODEC = StreamCodec.unit(new GeolocatorPingPayload());

    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static class Receiver implements ClientPlayNetworking.PlayPayloadHandler<GeolocatorPingPayload> {
        public void receive(GeolocatorPingPayload payload, ClientPlayNetworking.Context context) {
            GeolocatorPingEvents.ping();
        }
    }
}
