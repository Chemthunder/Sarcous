package xyz.chemthunder.sarcous.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Chemthunder
 */
public class SplitterBlockEntity extends BlockEntity {
    public SplitterBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(SarcousBlockEntityTypes.SPLITTER, blockPos, blockState);
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        Direction facing = blockState.getValueOrElse(BlockStateProperties.FACING, Direction.NORTH);

        if (this.hasAttached(SarcousAttachmentTypes.FUEL)) {
            int myFuel = this.getAttachedOrCreate(SarcousAttachmentTypes.FUEL);

            if (myFuel > 0) {
                List<Direction> possibleDirections = new ArrayList<>();

                for (Direction dir : Direction.values()) {
                    possibleDirections.add(dir);

                    BlockPos relative = blockPos.relative(dir);

                    if (level.getBlockState(relative).isAir()) {
                        level.addParticle(
                                new DustParticleOptions(0xFF03fc39, 1.2F),
                                relative.getCenter().x,
                                relative.getCenter().y,
                                relative.getCenter().z,
                                0,
                                0,
                                0
                        );
                    }
                }

                if (level.getGameTime() % (possibleDirections.size() * 5L) == 0) {
                    for (Direction dir : possibleDirections) {
                        BlockPos rel = blockPos.relative(dir);

                        if (rel != blockPos) {
                            BlockEntity be = level.getBlockEntity(rel);

                            if (be != null) {
                                int targetFuel = be.getAttachedOrCreate(SarcousAttachmentTypes.FUEL);
                                int toAdd = (myFuel / possibleDirections.size()) / 4;

                                be.setAttached(SarcousAttachmentTypes.FUEL, targetFuel + (toAdd));
                                this.setAttached(SarcousAttachmentTypes.FUEL, myFuel - (toAdd * 4));

                                be.setChanged();
                                this.setChanged();
                            }
                        }
                    }
                }
            }
        }
    }
}
