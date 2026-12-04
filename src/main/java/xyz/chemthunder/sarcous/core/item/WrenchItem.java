package xyz.chemthunder.sarcous.core.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import xyz.chemthunder.sarcous.core.util.EnergyTier;

import java.util.Arrays;
import java.util.List;

/**
 * @author Chemthunder
 */
public class WrenchItem extends Item {
    public WrenchItem(Properties properties) {
        super(properties);
    }

    public InteractionResult useOn(UseOnContext useOnContext) {
        BlockPos pos = useOnContext.getClickedPos();
        Level level = useOnContext.getLevel();

        Player player = useOnContext.getPlayer();

        BlockState state = useOnContext.getLevel().getBlockState(pos);

        if (player != null) {
            if (!player.isShiftKeyDown()) {
                if (state.hasProperty(BlockStateProperties.FACING)) {
                    List<Direction> dirs = Arrays.stream(Direction.values()).toList();

                    Direction dir = state.getValue(BlockStateProperties.FACING);

                    int dirIndex = dirs.indexOf(dir);

                    if (dirIndex < Direction.values().length - 1) {
                        level.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.FACING, Direction.values()[dirIndex + 1]));
                    } else {
                        level.setBlockAndUpdate(pos, state.setValue(BlockStateProperties.FACING, Direction.values()[0]));
                    }

                    player.swing(useOnContext.getHand());
                }
            } else {
                if (state.hasProperty(EnergyTier.PROPERTY)) {
                    if (!player.isCreative()) {
                        player.addItem(state.getBlock().asItem().getDefaultInstance());
                    }
                    level.destroyBlock(pos, false);
                    player.swing(useOnContext.getHand());
                }
            }
        }
        return super.useOn(useOnContext);
    }
}

