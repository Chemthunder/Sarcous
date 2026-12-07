package xyz.chemthunder.sarcous.core.util;

import net.minecraft.util.ARGB;
import net.minecraft.world.item.ItemStack;
import xyz.chemthunder.sarcous.core.index.SarcousDataComponentTypes;
import xyz.chemthunder.sarcous.core.util.collection.ExtruderOutputCollector;

/**
 * @author Chemthunder
 */
public abstract class ExtruderUtil {
    public static boolean isBarVisible(ItemStack stack) {
        return stack.has(SarcousDataComponentTypes.COOK_LEVEL);
    }

    public static int barColor(ItemStack stack) {
        if (stack.has(SarcousDataComponentTypes.COOK_LEVEL)) {
            int level = stack.getOrDefault(SarcousDataComponentTypes.COOK_LEVEL, 0);
            int ending = ExtruderOutputCollector.getPassReference(stack.getItem());

            return ARGB.linearLerp((float) level / ending, 0xFFffffff, 0xFFff0000);
        }

        return -1;
    }

    public static int barLevel(ItemStack stack) {
        if (stack.has(SarcousDataComponentTypes.COOK_LEVEL)) {
            int level = stack.getOrDefault(SarcousDataComponentTypes.COOK_LEVEL, 0);

            return Math.clamp(Math.round((float) level / ExtruderOutputCollector.getPassReference(stack.getItem()) * 13), 0, 13);
        }

        return -1;
    }

    public static void tick(ItemStack stack) {
        if (stack.getEntityRepresentation() != null) {
            stack.remove(SarcousDataComponentTypes.COOK_LEVEL);
        }
    }
}

