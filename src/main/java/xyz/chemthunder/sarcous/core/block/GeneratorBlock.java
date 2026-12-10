package xyz.chemthunder.sarcous.core.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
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
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;
import xyz.chemthunder.sarcous.core.block.entity.GeneratorBlockEntity;
import xyz.chemthunder.sarcous.core.util.EnergyTier;
import xyz.chemthunder.sarcous.core.util.interfaces.Ponderable;
import xyz.chemthunder.sarcous.core.util.interfaces.TierHolder;
import xyz.chemthunder.sarcous.core.util.interfaces.Unpowerable;

import java.util.List;

/**
 * @author Chemthunder
 */
public class GeneratorBlock extends BaseEntityBlock implements Ponderable, TierHolder, Unpowerable {
    public static final BooleanProperty FIRING = BooleanProperty.create("firing");

    private final EnergyTier tier;

    public GeneratorBlock(Properties properties, EnergyTier tier) {
        super(properties);
        this.tier = tier;

        this.registerDefaultState(this.defaultBlockState()
                .setValue(EnergyTier.PROPERTY, tier)
                .setValue(FIRING, false)
        );
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(EnergyTier.PROPERTY);
        builder.add(FIRING);
    }

    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(impl -> new GeneratorBlock(impl, tier));
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new GeneratorBlockEntity(blockPos, blockState);
    }

    protected InteractionResult useWithoutItem(BlockState blockState, Level level, BlockPos blockPos, Player player, BlockHitResult blockHitResult) {
        if (!player.isShiftKeyDown()) {
            BlockEntity blockEntity = level.getBlockEntity(blockPos);

            if (blockEntity instanceof GeneratorBlockEntity compressor) {
                player.openMenu(compressor);
                return InteractionResult.SUCCESS;
            }
        }
        return super.useWithoutItem(blockState, level, blockPos, player, blockHitResult);
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level a, BlockState b, BlockEntityType<T> blockEntityType) {
        return ((level, blockPos, blockState, blockEntity) -> {
            if (blockEntity instanceof GeneratorBlockEntity e) {
                e.tick(level, blockPos, blockState);

                if (e.isEmpty()) {
                    level.setBlockAndUpdate(blockPos, blockState.setValue(GeneratorBlock.FIRING, false));
                } else {
                    level.setBlockAndUpdate(blockPos, blockState.setValue(GeneratorBlock.FIRING, true));
                }
            }
        });
    }

    public List<Component> getPonderedText(BlockState state, BlockPos pos, Level level, Player viewer) {
        return List.of(
                Component.literal("Converts specific items into"),
                Component.literal("energy, which then can be transported"),
                Component.literal("elsewhere.")
        );
    }

    public EnergyTier tier() {
        return this.tier;
    }
}

