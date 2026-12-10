package xyz.chemthunder.sarcous.core.block;

import com.mojang.authlib.GameProfile;
import com.mojang.serialization.MapCodec;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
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
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.block.entity.ShrivelBlockEntity;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousDataComponentTypes;
import xyz.chemthunder.sarcous.core.index.tag.SarcousItemTags;
import xyz.chemthunder.sarcous.core.util.EnergyTier;
import xyz.chemthunder.sarcous.core.util.interfaces.Ponderable;
import xyz.chemthunder.sarcous.core.util.interfaces.TierHolder;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Chemthunder
 */
@SuppressWarnings("CommentedOutCode")
public class ShrivelBlock extends BaseEntityBlock implements Ponderable, TierHolder {
    private final EnergyTier tier;

    public ShrivelBlock(Properties properties, EnergyTier tier) {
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

    protected MapCodec<? extends BaseEntityBlock> codec() {
        return simpleCodec(impl -> new ShrivelBlock(impl, tier));
    }

    public void setPlacedBy(Level level, BlockPos blockPos, BlockState blockState, @Nullable LivingEntity livingEntity, ItemStack itemStack) {
        super.setPlacedBy(level, blockPos, blockState, livingEntity, itemStack);

        if (livingEntity instanceof Player player) {
            if (level.getBlockEntity(blockPos) instanceof ShrivelBlockEntity shrivel) {
                shrivel.load(player.getGameProfile());
            }
        }
    }

    @Nullable
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new ShrivelBlockEntity(blockPos, blockState);
    }

    public EnergyTier tier() {
        return this.tier;
    }

    protected InteractionResult useItemOn(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (itemStack.is(SarcousItemTags.DATA_HOLDERS) && itemStack.has(SarcousDataComponentTypes.SAVED_TARGETS)) {
            if (level.getBlockEntity(blockPos) instanceof ShrivelBlockEntity shrivel) {
                List<GameProfile> itemCache = itemStack.getOrDefault(SarcousDataComponentTypes.SAVED_TARGETS, new ArrayList<>());

                for (GameProfile profile : itemCache) {
                    shrivel.load(profile);
                }
                itemStack.shrink(1);

                level.playSound(
                        null,
                        blockPos.getCenter().x,
                        blockPos.getCenter().y,
                        blockPos.getCenter().z,
                        SoundEvents.LODESTONE_COMPASS_LOCK,
                        SoundSource.BLOCKS,
                        1,
                        1
                );

                return InteractionResult.SUCCESS;
            }
        }

        return super.useItemOn(itemStack, blockState, level, blockPos, player, interactionHand, blockHitResult);
    }

    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level a, BlockState b, BlockEntityType<T> blockEntityType) {
        return ((level, blockPos, blockState, blockEntity) -> {
            if (blockEntity instanceof ShrivelBlockEntity shrivel) {
                shrivel.tick(level, blockPos, blockState);
            }
        });
    }

    public List<Component> getPonderedText(BlockState state, BlockPos pos, Level level, Player viewer) {
        List<Component> components = new ArrayList<>();
        components.add(Component.literal("Attacks nearby entities over time."));

        if (level.getBlockEntity(pos) instanceof ShrivelBlockEntity shrivel) {
            List<GameProfile> cache = shrivel.fetch();

            if (!cache.isEmpty()) {
                components.add(Component.literal("Trusts:").withStyle(ChatFormatting.DARK_GRAY));

                for (GameProfile profile : cache) {
                    components.add(Component.empty()
                            .append(Component.literal("- ").withStyle(ChatFormatting.DARK_GRAY))
                            .append(Component.literal(profile.name()).withStyle(ChatFormatting.RED))
                    );
                }
            }
        }

        return components;
    }
}
