package xyz.chemthunder.sarcous.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.chemthunder.sarcous.core.index.SarcousDataComponentTypes;
import xyz.chemthunder.sarcous.core.util.ExtruderUtil;

/**
 * @author Chemthunder
 */
@Mixin(value = ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow private @Nullable Entity entityRepresentation;

    @WrapMethod(method = "isBarVisible")
    private boolean sarcous$isBarVisibleExtruder(Operation<Boolean> original) {
        return ExtruderUtil.isBarVisible((ItemStack) (Object) this) || original.call();
    }

    @WrapMethod(method = "getBarWidth")
    private int sarcous$getBarWidthExtruder(Operation<Integer> original) {
        int level = ExtruderUtil.barLevel((ItemStack) (Object) this);
        return level == -1 ? original.call() : level;
    }

    @WrapMethod(method = "getBarColor")
    private int sarcous$getBarColorExtruder(Operation<Integer> original) {
        int level = ExtruderUtil.barColor((ItemStack) (Object) this);
        return level == -1 ? original.call() : level;
    }

    @Inject(method = "inventoryTick", at = @At(value = "TAIL"))
    private void sarcous$tick(Level level, Entity entity, EquipmentSlot equipmentSlot, CallbackInfo ci) {
        this.entityRepresentation = entity;

        ExtruderUtil.tick((ItemStack) (Object) this);
    }

    @ModifyReturnValue(method = "hasFoil", at = @At(value = "RETURN"))
    private boolean sarcous$tooltipHoldersHaveFoil(boolean original) {
        ItemStack stack = (ItemStack) (Object) this;

        if (stack.has(SarcousDataComponentTypes.SAVED_TARGETS)) {
            return true;
        }
        return original;
    }
}
