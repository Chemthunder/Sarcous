package xyz.chemthunder.sarcous.core.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.jspecify.annotations.Nullable;
import xyz.chemthunder.sarcous.core.block.entity.FanBlockEntity;
import xyz.chemthunder.sarcous.core.util.EnergyTier;
import xyz.chemthunder.sarcous.core.util.interfaces.Ponderable;
import xyz.chemthunder.sarcous.core.util.interfaces.TierHolder;

import java.util.List;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING;

/**
 * @author Chemthunder
 */
public class FanBlock extends BaseEntityBlock implements Ponderable, TierHolder {
    private final EnergyTier tier;

    public FanBlock(Properties properties, EnergyTier energyTier) {
        super(properties);
        this.tier = energyTier;

        this.registerDefaultState(this.defaultBlockState()
                .setValue(EnergyTier.PROPERTY, tier)
                .setValue(FACING, Direction.NORTH)
        );
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(EnergyTier.PROPERTY);
        builder.add(FACING);
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext blockPlaceContext) {
        if (blockPlaceContext.getPlayer() != null && blockPlaceContext.getPlayer().isShiftKeyDown()) {
            return this.defaultBlockState().setValue(FACING, blockPlaceContext.getNearestLookingDirection());
        } else {
            return this.defaultBlockState().setValue(FACING, blockPlaceContext.getNearestLookingDirection().getOpposite());
        }
    }

    protected BlockState rotate(BlockState blockState, Rotation rotation) {
        return blockState.setValue(FACING, rotation.rotate(blockState.getValue(FACING)));
    }

    protected BlockState mirror(BlockState blockState, Mirror mirror) {
        return blockState.rotate(mirror.getRotation(blockState.getValue(FACING)));
    }

    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(impl -> new FanBlock(impl, tier));
    }

    protected RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.MODEL;
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new FanBlockEntity(blockPos, blockState);
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level w, BlockState s, BlockEntityType<T> type) {
        return ((world, pos, state, blockEntity) -> {
            if (blockEntity instanceof FanBlockEntity b) {
                b.tick(world, pos, state);
            }
        });
    }

    public List<Component> getPonderedText(BlockState state, BlockPos pos, Level world, Player viewer) {
        return List.of(
                Component.literal("Cleans the hosted chunk of pollution,"),
                Component.literal("as well as pushing dropped items.")
        );
    }

    public EnergyTier tier() {
        return this.tier;
    }
}

