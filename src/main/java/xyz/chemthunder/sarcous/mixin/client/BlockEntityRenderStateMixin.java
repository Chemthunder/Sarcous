package xyz.chemthunder.sarcous.mixin.client;

import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.chemthunder.sarcous.core.SarcousClient;
import xyz.chemthunder.sarcous.core.index.SarcousAttachmentTypes;

/**
 * @author Chemthunder
 */
@Mixin(value = BlockEntityRenderState.class)
public abstract class BlockEntityRenderStateMixin {
    @Inject(method = "extractBase", at = @At(value = "TAIL"))
    private static void sarcous$updateKey(BlockEntity blockEntity, BlockEntityRenderState state, ModelFeatureRenderer.CrumblingOverlay crumblingOverlay, CallbackInfo ci) {
        if (blockEntity.hasAttached(SarcousAttachmentTypes.OVERCLOCKED)) {
            state.setData(SarcousClient.OVERCLOCKED, true);
        }
    }
}
