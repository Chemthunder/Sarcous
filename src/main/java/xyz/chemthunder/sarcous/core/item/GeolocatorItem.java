package xyz.chemthunder.sarcous.core.item;

import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import xyz.chemthunder.sarcous.core.index.SarcousPlayerTriggers;
import xyz.chemthunder.sarcous.core.index.SarcousSoundEvents;
import xyz.chemthunder.sarcous.core.networking.clientbound.GeolocatorPingPayload;

/**
 * @author Chemthunder
 */
public class GeolocatorItem extends Item {
    public GeolocatorItem(Properties properties) {
        super(properties);
    }

    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        if (player instanceof ServerPlayer serverPlayer) {
            ServerPlayNetworking.send(serverPlayer, new GeolocatorPingPayload());

            SarcousPlayerTriggers.PING.trigger(serverPlayer );
        }
        level.playLocalSound(player.blockPosition(), SarcousSoundEvents.PING, SoundSource.PLAYERS, 1, 1, true);
        player.getCooldowns().addCooldown(player.getItemInHand(interactionHand), (2 * 20));
        return InteractionResult.SUCCESS;
    }
}
