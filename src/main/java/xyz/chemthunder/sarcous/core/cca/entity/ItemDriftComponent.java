package xyz.chemthunder.sarcous.core.cca.entity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.ladysnake.cca.api.v3.component.ComponentKey;
import org.ladysnake.cca.api.v3.component.ComponentRegistry;
import org.ladysnake.cca.api.v3.component.sync.AutoSyncedComponent;
import org.ladysnake.cca.api.v3.component.tick.CommonTickingComponent;
import xyz.chemthunder.sarcous.core.Sarcous;

/**
 * @author Chemthunder
 */
public class ItemDriftComponent implements AutoSyncedComponent, CommonTickingComponent {
    public static final ComponentKey<ItemDriftComponent> KEY = ComponentRegistry.getOrCreate(
            Sarcous.id("item_drift"),
            ItemDriftComponent.class
    );
    private final ItemEntity itemEntity;

    public static final int DURATION = 40;

    private int duration = 0;

    public ItemDriftComponent(ItemEntity itemEntity) {
        this.itemEntity = itemEntity;
    }

    public void tick() {
        if (this.duration > 0) {
            if (!this.itemEntity.isNoGravity()) {
                this.itemEntity.setNoGravity(true);
            }

            this.duration--;
            if (this.duration <= 0) {
                this.itemEntity.setNoGravity(false);
                this.sync();
            }
        }
    }

    public void sync() {
        KEY.sync(itemEntity);
    }

    public void push() {
        duration = DURATION;
        sync();
    }

    public void readData(ValueInput key) {
        duration = key.getIntOr("Duration", 0);
    }

    public void writeData(ValueOutput key) {
        key.putInt("Duration", duration);
    }
}
