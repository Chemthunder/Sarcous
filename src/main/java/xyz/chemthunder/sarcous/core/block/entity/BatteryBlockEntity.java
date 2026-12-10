package xyz.chemthunder.sarcous.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;

/**
 * @author Chemthunder
 */
public class BatteryBlockEntity extends BlockEntity {
    public BatteryBlockEntity(BlockPos blockPos, BlockState blockState) {
        super(SarcousBlockEntityTypes.BATTERY, blockPos, blockState);
    }
}
