package xyz.chemthunder.sarcous.core.networking.clientbound;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;

import java.util.List;

/**
 * @author Chemthunder
 */
public record SyncDepositsPayload(List<BlockPos> uploaded) implements CustomPacketPayload {
    public static final Type<SyncDepositsPayload> TYPE = new Type<>(Sarcous.id("sync_deposits"));

    public static final StreamCodec<RegistryFriendlyByteBuf, SyncDepositsPayload> CODEC = StreamCodec.composite(
            ByteBufCodecs.fromCodec(BlockPos.CODEC.listOf()), SyncDepositsPayload::uploaded,
            SyncDepositsPayload::new
    );

    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static class Receiver implements ClientPlayNetworking.PlayPayloadHandler<SyncDepositsPayload> {
        public void receive(SyncDepositsPayload payload, ClientPlayNetworking.Context context) {
            Level localLevel = context.client().level;

            if (localLevel != null) {
                localLevel.setAttached(SarcousAttachmentTypes.DEPOSITS, payload.uploaded);
            }
        }
    }
}
