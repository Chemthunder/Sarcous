package xyz.chemthunder.sarcous.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.chemthunder.sarcous.core.index.tag.SarcousBlockTags;
import xyz.chemthunder.sarcous.core.infrastructure.GeolocatorUtil;

/**
 * @author Chemthunder
 */
@Mixin(value = Block.class)
public abstract class BlockMixin {
    @Inject(method = "setPlacedBy", at = @At(value = "HEAD"))
    private void sarcous$pushDepositPlacements(Level level, BlockPos blockPos, BlockState blockState, LivingEntity livingEntity, ItemStack itemStack, CallbackInfo ci) {
        if (blockState.is(SarcousBlockTags.DEPOSITS)) {
            GeolocatorUtil.push(level, blockPos);
        }
    }
}
