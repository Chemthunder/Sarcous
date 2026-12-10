package xyz.chemthunder.sarcous.core.util.blockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.util.EnergyTier;
import xyz.chemthunder.sarcous.core.util.MachineryUtil;

/**
 * @author Chemthunder
 */
public abstract class PoweredBlockEntity extends BlockEntity {
    protected int delayRerouteTime = 20;
    protected int delay = delayRerouteTime;

    public PoweredBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    public void tickPowerConsumption() {
        if (!this.hasAttached(SarcousAttachmentTypes.FUEL)) {
            this.setAttached(SarcousAttachmentTypes.FUEL, 0);
        }

        int f = this.getAttachedOrCreate(SarcousAttachmentTypes.FUEL);

        if (!this.isLocked()) {
            if (this.delay > 0) {
                this.delay--;
                if (this.delay <= 0) {
                    this.delay = this.delayRerouteTime;

                    if (!MachineryUtil.isInf(this)) {
                        this.setAttached(SarcousAttachmentTypes.FUEL, f - 1);
                    }

                    if (this.level != null) {
                        if (this.getBlockState().getValue(EnergyTier.PROPERTY) == EnergyTier.COALBURNER) {
                            MachineryUtil.pollute(worldPosition, level);
                        }
                    }

                    this.finishTick();
                    this.setChanged();
                }
            }
        }

        if (this.level != null) {
            BlockState state = level.getBlockState(worldPosition);

            if (state.getValue(EnergyTier.PROPERTY) == EnergyTier.COALBURNER) {
                if (level.getBlockState(worldPosition.above()).propagatesSkylightDown()) {
                    level.addParticle(
                            ParticleTypes.LARGE_SMOKE,
                            worldPosition.getCenter().x(),
                            worldPosition.getCenter().y(),
                            worldPosition.getCenter().z(),
                            0,
                            0.06F,
                            0
                    );
                }
            }
        }
    }

    public void finishTick() {}

    public boolean isLocked() {
        return this.getAttachedOrElse(SarcousAttachmentTypes.LOCKED, false);
    }

    protected void loadAdditional(ValueInput view) {
        this.delay = view.getIntOr("Delay", this.delayRerouteTime);
    }

    protected void saveAdditional(ValueOutput view) {
        view.putInt("Delay", this.delay);
    }

    public int getFuel() {
        return this.getAttachedOrCreate(SarcousAttachmentTypes.FUEL);
    }

    public boolean isPowered() {
        if (this.isLocked()) {
            return false;
        }
        return this.getAttachedOrCreate(SarcousAttachmentTypes.FUEL) > 0;
    }
}




