package xyz.chemthunder.sarcous.core.event;

import com.mojang.authlib.GameProfile;
import net.acoyt.acornlib.api.event.BetterItemTooltipEvent;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import xyz.chemthunder.sarcous.core.index.SarcousDataComponentTypes;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * @author Chemthunder
 */
public class MiscTooltipsEvent implements BetterItemTooltipEvent {
    public void getTooltip(ItemStack stack, Item.TooltipContext tooltipContext, TooltipFlag tooltipFlag, Consumer<Component> lines) {
        if (stack.has(SarcousDataComponentTypes.DEADBOLTS)) {
            List<BlockPos> blockPosList = new ArrayList<>(stack.getOrDefault(SarcousDataComponentTypes.DEADBOLTS, new ArrayList<>()));

            for (BlockPos pos : blockPosList) {
                lines.accept(Component.empty()
                        .append(Component.literal("- ").withStyle(ChatFormatting.DARK_GRAY))
                        .append(Component.literal(pos.toShortString()).withStyle(ChatFormatting.RED))
                );
            }
        }
    }
}
