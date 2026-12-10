package xyz.chemthunder.sarcous.core.event;

import net.fabricmc.fabric.api.event.player.BlockEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jspecify.annotations.Nullable;
import xyz.chemthunder.sarcous.core.index.SarcousItems;

import java.util.Random;

/**
 * @author Chemthunder
 */
public class MeltedResinInteractionEvent implements BlockEvents.UseItemOnCallback {
    @Nullable
    public InteractionResult useItemOn(ItemStack itemStack, BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (itemStack.is(SarcousItems.MELTED_RESIN)) {
            itemStack.shrink(1);
            player.addItem(SarcousItems.RUBBER.getDefaultInstance());
            level.playSound(
                    null,
                    blockPos.getCenter().x,
                    blockPos.getCenter().y,
                    blockPos.getCenter().z,
                    SoundEvents.GENERIC_EXTINGUISH_FIRE,
                    SoundSource.BLOCKS,
                    1,
                    new Random().nextFloat(0.3F, 0.9F)
            );

            player.swing(interactionHand);
            return InteractionResult.SUCCESS;
        }

        return null;
    }
}

