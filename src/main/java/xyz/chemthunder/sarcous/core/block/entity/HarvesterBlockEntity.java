package xyz.chemthunder.sarcous.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;
import xyz.chemthunder.sarcous.core.util.EnergyTier;
import xyz.chemthunder.sarcous.core.util.MachineryUtil;
import xyz.chemthunder.sarcous.core.util.blockEntity.PoweredBlockEntity;
import xyz.chemthunder.sarcous.core.util.collection.HarvestOutputCollector;
import xyz.chemthunder.sarcous.core.util.data.HarvestOutput;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * @author Chemthunder
 */
public class HarvesterBlockEntity extends PoweredBlockEntity {
    private static final int REROUTE = (10 * 20);
    private int delay = REROUTE;

    public HarvesterBlockEntity(BlockPos pos, BlockState state) {
        super(SarcousBlockEntityTypes.HARVESTER, pos, state);
    }

    public void tick(BlockState state, BlockPos pos, Level level, HarvesterBlockEntity entity) {
        if (state.hasProperty(EnergyTier.PROPERTY)) {
            EnergyTier tier = state.getValue(EnergyTier.PROPERTY);

            if (this.isPowered()) {
                if (tier == EnergyTier.COALBURNER) {
                    if (level.getBlockState(pos.above()).propagatesSkylightDown()) {
                        level.addParticle(
                                ParticleTypes.LARGE_SMOKE,
                                pos.getCenter().x(),
                                pos.getCenter().y(),
                                pos.getCenter().z(),
                                0,
                                0.06F,
                                0
                        );
                    }
                }

                if (!MachineryUtil.isInf(this)) {
                    if (delay % 10 == 0) {
                        if (level.random.nextInt(1, 4) == 1) {
                            int fuel = this.getFuel();
                            this.setAttached(SarcousAttachmentTypes.FUEL, fuel - 1);
                        }
                    }
                }

                if (delay > 0) {
                    delay--;
                    this.setChanged();

                    if (delay == 0) {
                        BlockPos t = pos.relative(state.getValueOrElse(BlockStateProperties.FACING, Direction.NORTH));
                        BlockState tState = level.getBlockState(t);

                        for (HarvestOutput output : HarvestOutputCollector.LOADED_DATA.values()) {
                            if (tState.getBlock() == output.block()) {
                                Containers.dropItemStack(
                                        level,
                                        t.getCenter().x,
                                        t.getCenter().y,
                                        t.getCenter().z,
                                        new ItemStack(output.output().get(new Random().nextInt(0, output.output().size())))
                                );

                                level.addDestroyBlockEffect(t, tState);

                                level.playSound(
                                        null,
                                        pos.getX(),
                                        pos.getY(),
                                        pos.getZ(),
                                        output.sound(),
                                        SoundSource.BLOCKS,
                                        1,
                                        1
                                );

                                MachineryUtil.tickOverclocks(this);

                                break;
                            }
                        }

                        delay = this.getAttachedOrElse(SarcousAttachmentTypes.OVERCLOCKED, false) ? REROUTE / 2 : REROUTE;
                        this.setChanged();
                        MachineryUtil.pollute(pos, level);
                    }
                }
            }
        }
    }

    private static BlockPos getOffsettedPos(BlockPos pos, Direction direction) {
        return switch (direction) {
            case DOWN -> pos.below(2);
            case UP -> pos.above(2);
            case NORTH -> pos.north(2);
            case SOUTH -> pos.south(2);
            case WEST -> pos.west(2);
            case EAST -> pos.east(2);
        };
    }

    private static List<BlockPos> getTargetedPositions(BlockPos center) {
        List<BlockPos> list = new ArrayList<>();
        list.add(center.above());
        list.add(center.below());
        list.add(center.east());
        list.add(center.north());
        list.add(center.south());
        list.add(center.west());
        return list;
    }

    protected void loadAdditional(ValueInput view) {
        delay = view.getIntOr("HarvesterDelay", REROUTE);
    }

    protected void saveAdditional(ValueOutput view) {
        view.putInt("HarvesterDelay", delay);
    }
}



