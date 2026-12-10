package xyz.chemthunder.sarcous.core.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;
import xyz.chemthunder.sarcous.core.block.entity.BatteryBlockEntity;
import xyz.chemthunder.sarcous.core.util.interfaces.Ponderable;

import java.util.List;

/**
 * @author Chemthunder
 */
public class BatteryBlock extends BaseEntityBlock implements Ponderable {
    public BatteryBlock(Properties properties) {
        super(properties);
    }

    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(BatteryBlock::new);
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new BatteryBlockEntity(blockPos, blockState);
    }

    public List<Component> getPonderedText(BlockState state, BlockPos pos, Level level, Player viewer) {
        return List.of(
                Component.literal("Simple block for holding fuel.")
        );
    }
}
