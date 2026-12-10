package xyz.chemthunder.sarcous.core.block.entity;

import com.mojang.authlib.GameProfile;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;
import xyz.chemthunder.sarcous.core.index.data.SarcousDamageTypes;
import xyz.chemthunder.sarcous.core.util.blockEntity.PoweredBlockEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Chemthunder
 */
public class ShrivelBlockEntity extends PoweredBlockEntity {
    public ShrivelBlockEntity(BlockPos pos, BlockState state) {
        super(SarcousBlockEntityTypes.SHRIVEL, pos, state);
        this.delayRerouteTime = (5 * 20);
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        if (this.isPowered()) {
            this.tickPowerConsumption();
        }
    }

    public void finishTick() {
        if (this.level != null) {
            AABB detect = new AABB(this.worldPosition).inflate(7);

            List<LivingEntity> cycle = new ArrayList<>(this.level.getEntitiesOfClass(LivingEntity.class, detect));

            List<GameProfile> cachedProfiles = new ArrayList<>(this.getAttachedOrCreate(SarcousAttachmentTypes.SHRIVEL_TRUST_DATA));

            if (!cachedProfiles.isEmpty()) {
                Entity probableOwner = level.getEntityInAnyDimension(cachedProfiles.getFirst().id());

                for (LivingEntity living : cycle) {
                    boolean shouldHit = shouldApply(living, cachedProfiles);

                    if (shouldHit) {
                        if (level instanceof ServerLevel serverLevel) {
                            serverLevel.sendParticles(
                                    new DustParticleOptions(0xFFff0000, 1.8F),
                                    living.position().x,
                                    living.position().y + 0.5F,
                                    living.position().z,
                                    0,
                                    0,
                                    0,
                                    14,
                                    0.02F
                            );

                            living.hurtServer(
                                    serverLevel,
                                    living.damageSources().source(
                                            SarcousDamageTypes.SHRIVELS,
                                            probableOwner
                                    ),
                                    2.0F
                            );
                        }
                    }
                }
            }
        }
    }

    private static boolean shouldApply(LivingEntity living, List<GameProfile> cachedProfiles) {
        boolean shouldHit = true;

        if (living instanceof Player player) {
            for (GameProfile profile : cachedProfiles) {
                if (profile.name().equals(player.getGameProfile().name())) {
                    shouldHit = false;
                    break;
                }
            }

            if (cachedProfiles.contains(player.getGameProfile())) {
                shouldHit = false;
            }
        }
        return shouldHit;
    }

    public List<GameProfile> fetch() {
        return this.getAttachedOrCreate(SarcousAttachmentTypes.SHRIVEL_TRUST_DATA);
    }

    public void load(GameProfile profile) {
        List<GameProfile> existing = new ArrayList<>(this.fetch());
        if (!existing.contains(profile)) {
            existing.add(profile);
        }
        this.setAttached(SarcousAttachmentTypes.SHRIVEL_TRUST_DATA, existing);
    }
}

