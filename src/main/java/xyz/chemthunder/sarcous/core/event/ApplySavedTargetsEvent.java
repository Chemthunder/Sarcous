package xyz.chemthunder.sarcous.core.event;

import com.mojang.authlib.GameProfile;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import org.jspecify.annotations.Nullable;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.index.SarcousDataComponentTypes;
import xyz.chemthunder.sarcous.core.index.tag.SarcousItemTags;

import java.util.ArrayList;
import java.util.List;

/**
 * @author Chemthunder
 */
public class ApplySavedTargetsEvent implements AttackEntityCallback {
    public InteractionResult interact(Player player, Level level, InteractionHand hand, Entity entity, @Nullable EntityHitResult hitResult) {
        if (entity instanceof Player target) {
            ItemStack off = player.getOffhandItem();
            if (player.getMainHandItem().is(ItemTags.SWORDS)) {

                if (off.is(SarcousItemTags.DATA_HOLDERS)) {
                    List<GameProfile> profiles = new ArrayList<>(off.getOrDefault(SarcousDataComponentTypes.SAVED_TARGETS, new ArrayList<>()));
                    if (!profiles.contains(target.getGameProfile())) {
                        profiles.add(target.getGameProfile());
                        off.set(SarcousDataComponentTypes.SAVED_TARGETS, profiles);
                    }
                }
            }
        }

        return InteractionResult.PASS;
    }
}

