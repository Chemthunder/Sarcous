package xyz.chemthunder.sarcous.core.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;
import xyz.chemthunder.sarcous.core.block.entity.ExtruderBlockEntity;
import xyz.chemthunder.sarcous.core.block.entity.GeneratorBlockEntity;
import xyz.chemthunder.sarcous.core.util.EnergyTier;
import xyz.chemthunder.sarcous.core.util.interfaces.Ponderable;
import xyz.chemthunder.sarcous.core.util.interfaces.TierHolder;

import java.util.List;

import static net.minecraft.world.level.block.state.properties.BlockStateProperties.FACING;

/**
 * @author Chemthunder
 */
public class ExtruderBlock extends BaseEntityBlock implements Ponderable, TierHolder {
    private final EnergyTier tier;

    public ExtruderBlock(Properties properties, EnergyTier tier) {
        super(properties);
        this.tier = tier;

        this.registerDefaultState(this.defaultBlockState()
                .setValue(EnergyTier.PROPERTY, tier)
        );
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(EnergyTier.PROPERTY);
    }

    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult blockHitResult) {
        if (!player.isShiftKeyDown()) {
            BlockEntity blockEntity = level.getBlockEntity(blockPos);

            if (blockEntity instanceof ExtruderBlockEntity extruder) {
                player.openMenu(extruder);
                return InteractionResult.SUCCESS;
            }
        }
        return super.useWithoutItem(blockState, level, blockPos, player, blockHitResult);
    }

    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(impl -> new ExtruderBlock(impl, tier));
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new ExtruderBlockEntity(blockPos, blockState);
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level a, BlockState b, BlockEntityType<T> blockEntityType) {
        return ((level, blockPos, blockState, blockEntity) -> {
            if (blockEntity instanceof ExtruderBlockEntity extruder) {
                extruder.tick(level, blockPos, blockState);
            }
        });
    }

    public List<Component> getPonderedText(BlockState state, BlockPos pos, Level world, Player viewer) {
        return List.of(
                Component.literal("More efficiently smelts blocks,"),
                Component.literal("as well as being used for more complex"),
                Component.literal("processes.")
        );
    }

    public EnergyTier tier() {
        return this.tier;
    }
}
