package xyz.chemthunder.sarcous.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import xyz.chemthunder.sarcous.api.block.entity.PoweredBlockEntity;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;

/**
 * @author Chemthunder
 */
public class TestMachineBlockEntity extends PoweredBlockEntity {
    public TestMachineBlockEntity(BlockPos pos, BlockState state) {
        super(SarcousBlockEntityTypes.TEST_MACHINE, pos, state);
    }
}
