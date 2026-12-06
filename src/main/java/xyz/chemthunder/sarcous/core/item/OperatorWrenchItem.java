package xyz.chemthunder.sarcous.core.item;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;
import xyz.chemthunder.sarcous.core.util.blockEntity.PoweredBlockEntity;

/**
 * @author Chemthunder
 */
public class OperatorWrenchItem extends Item {
    public OperatorWrenchItem(Properties properties) {
        super(properties);
    }

    public boolean isFoil(ItemStack itemStack) {
        return true;
    }

    public InteractionResult useOn(UseOnContext useOnContext) {
        BlockPos pos = useOnContext.getClickedPos();
        Level level = useOnContext.getLevel();
        Player player = useOnContext.getPlayer();

        if (player != null) {
            if (level.getBlockEntity(pos) instanceof PoweredBlockEntity power) {
                if (power.hasAttached(SarcousAttachmentTypes.INFINITE_FUEL)) {
                    power.removeAttached(SarcousAttachmentTypes.INFINITE_FUEL);
                } else {
                    power.setAttached(SarcousAttachmentTypes.INFINITE_FUEL, true);
                }
                return InteractionResult.SUCCESS;
            }
        }
        return super.useOn(useOnContext);
    }
}
