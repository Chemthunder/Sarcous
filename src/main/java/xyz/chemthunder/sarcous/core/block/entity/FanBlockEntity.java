package xyz.chemthunder.sarcous.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import xyz.chemthunder.sarcous.core.cca.entity.ItemDriftComponent;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;
import xyz.chemthunder.sarcous.core.util.MachineryUtil;

/**
 * @author Chemthunder
 */
public class FanBlockEntity extends BlockEntity {
    public FanBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(SarcousBlockEntityTypes.FAN, blockPos, blockState);
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if (!this.hasAttached(SarcousAttachmentTypes.LOCKED)) {
            ChunkAccess chunk = level.getChunk(pos);

            double pollution = chunk.getAttachedOrCreate(SarcousAttachmentTypes.POLLUTION_LEVEL);

            if (pollution < 0) {
                chunk.setAttached(SarcousAttachmentTypes.POLLUTION_LEVEL, 0.0);
            }

            if (pollution > 0) {
                if (level.random.nextInt(1, 12) == 2) {
                    double subtract = 0.5;

                    if (this.getAttachedOrElse(SarcousAttachmentTypes.OVERCLOCKED, false)) {
                        subtract = 1.5;
                        MachineryUtil.tickOverclocks(this);
                    }
                    chunk.setAttached(SarcousAttachmentTypes.POLLUTION_LEVEL, pollution - subtract);
                }
            }

            Direction dir = state.getValueOrElse(BlockStateProperties.FACING, Direction.NORTH);

            final float size = 0.3F;

            BlockPos pushPos = pos.relative(dir);

            AABB hitAABB = new AABB(pushPos.getCenter(), pushPos.getCenter()).inflate(size);

            for (ItemEntity item : level.getEntitiesOfClass(ItemEntity.class, hitAABB)) {
                item.getComponent(ItemDriftComponent.KEY).push();

                item.setDeltaMovement(state.getValueOrElse(BlockStateProperties.FACING, Direction.NORTH).getUnitVec3()
                        .scale(0.2F));
            }

            for (Player player : level.getEntitiesOfClass(Player.class, hitAABB)) {
                if (!player.getAbilities().flying && !player.isShiftKeyDown()) {
                    Vec3 additional = state.getValueOrElse(BlockStateProperties.FACING, Direction.NORTH).getUnitVec3()
                            .scale(0.05F)
                            .add(player.getLookAngle().scale(0.05F))
                            .add(0, dir == Direction.DOWN ? 0.0F : 0.6F, 0);

                    player.setDeltaMovement(player.getDeltaMovement().x, additional.y, player.getDeltaMovement().z);
                }
            }
        }
    }
}
