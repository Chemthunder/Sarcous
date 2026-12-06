package xyz.chemthunder.sarcous.core.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.ChunkAccess;
import org.jetbrains.annotations.ApiStatus;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;

import java.util.Random;

/**
 * @author Chemthunder
 */
@ApiStatus.NonExtendable
public abstract class MachineryUtil {
    public static void tickOverclocks(BlockEntity be) {
        if (be.getAttachedOrElse(SarcousAttachmentTypes.OVERCLOCKED, false)) {
            int ticks = be.getAttachedOrCreate(SarcousAttachmentTypes.OVERCLOCKED_USAGES);

            if (ticks > 0) {
                be.setAttached(SarcousAttachmentTypes.OVERCLOCKED_USAGES, ticks - 1);
            } else {
                be.removeAttached(SarcousAttachmentTypes.OVERCLOCKED);
                be.removeAttached(SarcousAttachmentTypes.OVERCLOCKED_USAGES);
            }
        }
    }

    public static void pollute(BlockPos pos, Level level) {
        if (new Random().nextInt(1, 3) == 2) {
            ChunkAccess chunk = level.getChunk(pos);
            double pollution = chunk.getAttachedOrCreate(SarcousAttachmentTypes.POLLUTION_LEVEL);
            chunk.setAttached(SarcousAttachmentTypes.POLLUTION_LEVEL, pollution + 1);
        }
    }

    public static boolean isInf(BlockEntity blockEntity) {
        return blockEntity.hasAttached(SarcousAttachmentTypes.INFINITE_FUEL);
    }
}
