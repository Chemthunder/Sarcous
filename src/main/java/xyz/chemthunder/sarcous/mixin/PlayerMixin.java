package xyz.chemthunder.sarcous.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Avatar;
import net.minecraft.world.entity.ContainerUser;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.ChunkAccess;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousPlayerTriggers;

/**
 * @author Chemthunder
 */
@Mixin(value = Player.class)
public abstract class PlayerMixin extends Avatar implements ContainerUser {
    protected PlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(method = "tick", at = @At(value = "TAIL"))
    private void sarcous$climateChange(CallbackInfo ci) {
        BlockPos blockPos = this.blockPosition();
        Level level = this.level();

        ChunkAccess chunk = level.getChunk(blockPos);

        if (chunk.getAttachedOrCreate(SarcousAttachmentTypes.POLLUTION_LEVEL) >= 20) {
            if ((Object) this instanceof ServerPlayer serverPlayer) {
                SarcousPlayerTriggers.POLLUTED_CHUNK.trigger(serverPlayer);
            }
        }
    }
}
