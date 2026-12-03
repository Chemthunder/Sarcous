package xyz.chemthunder.sarcous.core.infrastructure;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.chunk.ChunkAccess;
import org.jetbrains.annotations.ApiStatus;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * @author Chemthunder
 */
@ApiStatus.NonExtendable
public abstract class MachineryUtil {
    public static String removeTieredPrefix(String input) {
        EnergyTier marked = null;
        String output;

        for (EnergyTier tier : EnergyTier.values()) {
            if (input.contains(tier.getSerializedName())) {
                marked = tier;
                break;
            }
        }

        if (marked != null) {
            output = input.replaceAll(marked.getSerializedName(), "");

            return output;
        }
        return input;
    }

    public static List<BlockPos> getDirectionalized(BlockPos center) {
        List<BlockPos> list = new ArrayList<>();

        for (Direction dir : Direction.values()) {
            list.add(center.relative(dir));
        }

        return list;
    }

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
}
