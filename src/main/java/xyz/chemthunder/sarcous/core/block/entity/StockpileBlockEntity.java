package xyz.chemthunder.sarcous.core.block.entity;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;
import xyz.chemthunder.sarcous.core.util.blockEntity.PoweredBlockEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * @author Chemthunder
 */
public class StockpileBlockEntity extends PoweredBlockEntity {
    public StockpileBlockEntity(BlockPos pos, BlockState state) {
        super(SarcousBlockEntityTypes.STOCKPILE, pos, state);
        this.delayRerouteTime = (3 * 20);
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if (this.isPowered()) {
            AABB detect = new AABB(pos).inflate(4);

            this.tickPowerConsumption();

            List<ItemEntity> droppedItems = new ArrayList<>(level.getEntitiesOfClass(ItemEntity.class, detect));
            List<ItemEntity> filtered = new ArrayList<>(droppedItems);

            if (this.hasAttached(SarcousAttachmentTypes.STOCKPILE_FILTER)) {
                ItemStack filter = this.getAttached(SarcousAttachmentTypes.STOCKPILE_FILTER);

                if (filter != null) {
                    List<ItemEntity> toRemove = new ArrayList<>();

                    for (ItemEntity itemEntity : filtered) {
                        if (!itemEntity.getItem().is(filter.getItem())) {
                            toRemove.add(itemEntity);
                        }
                    }

                    filtered.removeAll(toRemove);
                }
            }

            for (ItemEntity item : filtered) {
                if (level.getBlockEntity(pos.below()) instanceof HopperBlockEntity container) {
                    for (int i = 0; i < container.getContainerSize(); i++) {
                        ItemStack slot = container.getItem(i);

                        if (slot.isEmpty()) {
                            absorb(container, level, item, i);
                            break;
                        }
                    }
                } else {
                    if (item.getBlockX() != pos.getX() || item.getBlockY() != pos.getY()) {
                        item.setPos(pos.below().getCenter());
                    }
                }
            }
        }
    }

    private static void absorb(RandomizableContainerBlockEntity container, Level world, ItemEntity droppedItem, int slot) {
        container.setItem(slot, droppedItem.getItem());

        world.playSound(
                null,
                droppedItem.blockPosition(),
                SoundEvents.ITEM_PICKUP,
                SoundSource.BLOCKS,
                1,
                new Random().nextFloat(0.5F, 0.8F)
        );

        if (world instanceof ServerLevel serverWorld) {
            droppedItem.kill(serverWorld);
        }
    }
}

