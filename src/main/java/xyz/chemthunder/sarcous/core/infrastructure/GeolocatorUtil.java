package xyz.chemthunder.sarcous.core.infrastructure;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.networking.clientbound.SyncDepositsPayload;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Chemthunder
 */
public abstract class GeolocatorUtil {
    public static boolean has(Level level, BlockPos pos) {
        for (BlockPos pos1 : level.getAttachedOrCreate(SarcousAttachmentTypes.DEPOSITS)) {
            if (pos.equals(pos1) || pos.closerThan(pos1, 4)) {
                return true;
            }
        }
        return false;
    }

    public static void push(Level level, BlockPos pos) {
        List<BlockPos> deposits = new ArrayList<>(level.getAttachedOrCreate(SarcousAttachmentTypes.DEPOSITS));
        deposits.add(pos);
        level.setAttached(SarcousAttachmentTypes.DEPOSITS, deposits);
//
//        if (!level.isClientSide()) {
//            for (Player player : level.players()) {
//                if (player instanceof ServerPlayer serverPlayer) {
//                    ServerPlayNetworking.send(serverPlayer, new SyncDepositsPayload(deposits));
//                }
//            }
//        }
    }

    public static void pop(Level level, BlockPos pos) {
        List<BlockPos> deposits = new ArrayList<>(level.getAttachedOrCreate(SarcousAttachmentTypes.DEPOSITS));
        deposits.remove(pos);
        level.setAttached(SarcousAttachmentTypes.DEPOSITS, deposits);


    }
}

