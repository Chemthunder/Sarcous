package xyz.chemthunder.sarcous.core.item;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousDataComponentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousPlayerTriggers;
import xyz.chemthunder.sarcous.core.index.data.SarcousDamageTypes;
import xyz.chemthunder.sarcous.core.util.blockEntity.PoweredBlockEntity;
import xyz.chemthunder.sarcous.core.util.interfaces.TierHolder;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Chemthunder
 */
public class DeadboltItem extends Item {
    public DeadboltItem(Properties properties) {
        super(properties);
    }

    public InteractionResult use(Level level, Player player, InteractionHand interactionHand) {
        ItemStack itemStack = player.getItemInHand(interactionHand);

        if (itemStack.has(SarcousDataComponentTypes.DEADBOLTS)) {
            List<BlockPos> blockPosList = new ArrayList<>(itemStack.getOrDefault(SarcousDataComponentTypes.DEADBOLTS, new ArrayList<>()));

            if (!blockPosList.isEmpty()) {
                for (BlockPos blockPos : blockPosList) {
                    BlockEntity blockEntity = level.getBlockEntity(blockPos);

                    if (blockEntity != null) {
                        if (blockEntity.hasAttached(SarcousAttachmentTypes.LOCKED)) {
                            blockEntity.removeAttached(SarcousAttachmentTypes.LOCKED);
                        }
                    }
                }

                itemStack.remove(SarcousDataComponentTypes.DEADBOLTS);

                if (player instanceof ServerPlayer serverPlayer) {
                    SarcousPlayerTriggers.TRIGGER_DEADBOLT.trigger(serverPlayer);
                }

                return InteractionResult.SUCCESS;
            }
        }

        return super.use(level, player, interactionHand);
    }

    public InteractionResult useOn(UseOnContext useOnContext) {
        Level level = useOnContext.getLevel();
        BlockPos blockPos = useOnContext.getClickedPos();
        ItemStack itemStack = useOnContext.getItemInHand();

        BlockState blockState = level.getBlockState(blockPos);

        BlockEntity blockEntity = level.getBlockEntity(blockPos);

        if (blockEntity != null) {
            if (blockState.getBlock() instanceof TierHolder || blockEntity instanceof PoweredBlockEntity) {
                List<BlockPos> blockPosList = new ArrayList<>(itemStack.getOrDefault(SarcousDataComponentTypes.DEADBOLTS, new ArrayList<>()));
                blockPosList.add(blockPos);
                itemStack.set(SarcousDataComponentTypes.DEADBOLTS, blockPosList);

                blockEntity.setAttached(SarcousAttachmentTypes.LOCKED, true);
                return InteractionResult.SUCCESS;
            }
        }
        return super.useOn(useOnContext);
    }
}

