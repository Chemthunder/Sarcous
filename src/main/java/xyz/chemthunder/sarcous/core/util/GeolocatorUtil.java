package xyz.chemthunder.sarcous.core.util;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Chemthunder
 */
public abstract class GeolocatorUtil {
    public static boolean has(Level level, BlockPos pos) {
        for (BlockPos pos1 : level.getAttachedOrCreate(SarcousAttachmentTypes.DEPOSITS)) {
            if (pos.equals(pos1) || pos.closerThan(pos1, 4)) {
                return true;
            }
        }
        return false;
    }

    public static void push(Level level, BlockPos pos) {
        List<BlockPos> deposits = new ArrayList<>(level.getAttachedOrCreate(SarcousAttachmentTypes.DEPOSITS));
        deposits.add(pos);
        level.setAttached(SarcousAttachmentTypes.DEPOSITS, deposits);
    }

    public static void pop(Level level, BlockPos pos) {
        List<BlockPos> deposits = new ArrayList<>(level.getAttachedOrCreate(SarcousAttachmentTypes.DEPOSITS));
        deposits.remove(pos);
        level.setAttached(SarcousAttachmentTypes.DEPOSITS, deposits);
    }
}

