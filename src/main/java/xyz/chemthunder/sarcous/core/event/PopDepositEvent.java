package xyz.chemthunder.sarcous.core.event;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.infrastructure.GeolocatorUtil;
import xyz.chemthunder.sarcous.core.networking.clientbound.SyncDepositsPayload;

/**
 * @author Chemthunder
 */
public class PopDepositEvent implements PlayerBlockBreakEvents.After {
    public void afterBlockBreak(Level world, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity) {
        if (GeolocatorUtil.has(world, pos)) {
            GeolocatorUtil.pop(world, pos);

            if (!world.isClientSide()) {
                for (Player splayer : world.players()) {
                    if (player instanceof ServerPlayer serverPlayer) {
                        ServerPlayNetworking.send(serverPlayer, new SyncDepositsPayload(world.getAttached(SarcousAttachmentTypes.DEPOSITS)));
                    }
                }
            }
        }
    }
}
