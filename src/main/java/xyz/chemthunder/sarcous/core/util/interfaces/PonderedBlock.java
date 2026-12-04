package xyz.chemthunder.sarcous.core.util.interfaces;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

/**
 * @author Chemthunder
 */
public interface PonderedBlock {
    List<Component> getPonderedText(BlockState state, BlockPos pos, Level world, Player viewer);
}
