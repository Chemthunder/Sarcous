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
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.tag.SarcousBlockTags;
import xyz.chemthunder.sarcous.core.util.EnergyTier;

/**
 * @author Chemthunder
 */
public class PipeBlockEntity extends BlockEntity {
    public PipeBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(SarcousBlockEntityTypes.PIPE, blockPos, blockState);
    }

    public void tick(Level level, BlockPos blockPos, BlockState blockState) {
        BlockPos nextPipePos = blockPos.relative(blockState.getValueOrElse(BlockStateProperties.FACING, Direction.NORTH));
        BlockState nextPipeState = level.getBlockState(nextPipePos);

        if (level.getDayTime() % 5 == 0) {
            if (nextPipeState.is(SarcousBlocks.PIPE) && level.getBlockEntity(nextPipePos) instanceof PipeBlockEntity nextPipe) {
                if (nextPipeState.getValue(BlockStateProperties.FACING) == blockState.getValue(BlockStateProperties.FACING)) {
                    if (this.hasAttached(SarcousAttachmentTypes.FUEL) && !nextPipe.hasAttached(SarcousAttachmentTypes.FUEL)) {
                        nextPipe.setAttached(SarcousAttachmentTypes.FUEL, this.getAttachedOrCreate(SarcousAttachmentTypes.FUEL));
                        this.removeAttached(SarcousAttachmentTypes.FUEL);

                        this.setChanged();
                        return;
                    }

                    if (this.isSource(level, blockPos, blockState) && !this.hasAttached(SarcousAttachmentTypes.FUEL)) {
                        this.setChanged();
                    }
                }
            } else if ((nextPipeState.hasProperty(EnergyTier.PROPERTY) || nextPipeState.is(SarcousBlockTags.PIPE_ACCESSORS)) && this.hasAttached(SarcousAttachmentTypes.FUEL)) {
                if (level.getBlockEntity(nextPipePos) != null) {
                    BlockEntity be = level.getBlockEntity(nextPipePos);

                    if (be != null) {
                        int targetFuel = be.getAttachedOrCreate(SarcousAttachmentTypes.FUEL);
                        int myFuel = this.getAttachedOrCreate(SarcousAttachmentTypes.FUEL);

                        be.setAttached(SarcousAttachmentTypes.FUEL, targetFuel + myFuel);
                        this.removeAttached(SarcousAttachmentTypes.FUEL);
                    }
                }
            }
        }

        if (level.getBlockState(nextPipePos).isAir()) {
            level.addParticle(
                    new DustParticleOptions(0xFF03fc39, 1.2F),
                    nextPipePos.getCenter().x,
                    nextPipePos.getCenter().y,
                    nextPipePos.getCenter().z,
                    0,
                    0,
                    0
            );
        }
    }

    private boolean isSource(Level level, BlockPos blockPos, BlockState blockState) {
        Direction sourcedDirection = blockState.getValueOrElse(BlockStateProperties.FACING, Direction.NORTH).getOpposite();
        BlockPos sourcePos = blockPos.relative(sourcedDirection);
        BlockState sourceState = level.getBlockState(sourcePos);

        BlockEntity source = level.getBlockEntity(sourcePos);

        if (source != null && !sourceState.is(SarcousBlocks.PIPE) && !sourceState.is(SarcousBlockTags.PIPE_ACCESSORS)) {
            if (source.hasAttached(SarcousAttachmentTypes.FUEL)) {
                int fuel = source.getAttachedOrCreate(SarcousAttachmentTypes.FUEL);

                if (fuel > 0) {
                    this.setAttached(SarcousAttachmentTypes.FUEL, fuel);
                    source.setAttached(SarcousAttachmentTypes.FUEL, 0);
                    return true;
                }
            }
        }

        return false;
    }
}
