package xyz.chemthunder.sarcous.core.event;

import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import xyz.chemthunder.sarcous.core.block.entity.StockpileBlockEntity;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousItems;
import xyz.chemthunder.sarcous.core.util.EnergyTier;
import xyz.chemthunder.sarcous.core.util.blockEntity.PoweredBlockEntity;
import xyz.chemthunder.sarcous.core.util.collection.FuelInputCollector;
import xyz.chemthunder.sarcous.core.util.data.FuelInput;
import xyz.chemthunder.sarcous.core.util.interfaces.TierHolder;
import xyz.chemthunder.sarcous.core.util.interfaces.Unpowerable;

import java.util.Random;

/**
 * @author Chemthunder
 */
public class PoweredBlockEntityInteractionEvents {
    public static void init() {
        UseBlockCallback.EVENT.register(new InputFuel());
        UseBlockCallback.EVENT.register(new FilterStockpile());
    }

    public static class FilterStockpile implements UseBlockCallback {
        public InteractionResult interact(Player player, Level world, InteractionHand hand, BlockHitResult hitResult) {
            BlockPos pos = hitResult.getBlockPos();
            ItemStack stack = player.getItemInHand(hand);

            if (!stack.is(SarcousItems.WRENCH) && !stack.is(SarcousItems.AMELIORATE)) {
                if (player.isShiftKeyDown() && hand == InteractionHand.MAIN_HAND) {
                    if (world.getBlockEntity(pos) instanceof StockpileBlockEntity stockpile) {
                        ItemStack filter = stockpile.getAttached(SarcousAttachmentTypes.STOCKPILE_FILTER);

                        if (stack.isEmpty()) {
                            if (filter != null) { // remove filtered item
                                player.setItemSlot(hand.asEquipmentSlot(), filter);
                                stockpile.setAttached(SarcousAttachmentTypes.STOCKPILE_FILTER, null);
                                playBlockSound(
                                        SoundEvents.IRON_TRAPDOOR_CLOSE,
                                        world,
                                        pos
                                );
                                return InteractionResult.SUCCESS;
                            }
                        } else {
                            if (filter == null) { // input filter
                                stockpile.setAttached(SarcousAttachmentTypes.STOCKPILE_FILTER, stack.split(1));
                                playBlockSound(
                                        SoundEvents.IRON_TRAPDOOR_OPEN,
                                        world,
                                        pos
                                );
                                return InteractionResult.SUCCESS;
                            }
                        }
                    }
                }
            }
            return InteractionResult.PASS;
        }
    }

    public static class InputFuel implements UseBlockCallback {
        public InteractionResult interact(Player player, Level world, InteractionHand hand, BlockHitResult hitResult) {
            BlockPos pos = hitResult.getBlockPos();
            ItemStack stack = player.getItemInHand(hand);
            BlockState state = world.getBlockState(pos);

            if (!(state.getBlock() instanceof Unpowerable)) {
                if (FuelInputCollector.isAcceptable(stack.getItem())) {
                    BlockEntity target = world.getBlockEntity(pos);

                    if (target != null && !target.hasAttached(SarcousAttachmentTypes.LOCKED)) {
                        if (target instanceof PoweredBlockEntity || state.getBlock() instanceof TierHolder) {
                            if (state.hasProperty(EnergyTier.PROPERTY)) {
                                EnergyTier tier = state.getValue(EnergyTier.PROPERTY);

                                int fuel = target.getAttachedOrCreate(SarcousAttachmentTypes.FUEL);

                                for (FuelInput compat : FuelInputCollector.LOADED_DATA.values()) {
                                    if (tier == compat.tier()) {
                                        if (compat.ingredient() == stack.getItem()) {
                                            target.setAttached(SarcousAttachmentTypes.FUEL, fuel + compat.value());
                                            stack.shrink(1);
                                            playBlockSound(
                                                    SoundEvents.IRON_DOOR_CLOSE,
                                                    world,
                                                    pos
                                            );
                                            playBlockSound(
                                                    compat.event(),
                                                    world,
                                                    pos
                                            );
                                            return InteractionResult.SUCCESS;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return InteractionResult.PASS;
        }
    }

    private static void playBlockSound(SoundEvent event, Level world, BlockPos pos) {
        world.playSound(
                null,
                pos.getCenter().x,
                pos.getCenter().y,
                pos.getCenter().z,
                event,
                SoundSource.BLOCKS,
                (float) 1,
                new Random().nextFloat(0.3F, 0.6F)
        );
    }
}
