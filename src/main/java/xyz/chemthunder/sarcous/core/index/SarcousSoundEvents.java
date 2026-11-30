package xyz.chemthunder.sarcous.core.index;

import net.acoyt.acornlib.api.registrants.SoundEventRegistrant;
import net.minecraft.sounds.SoundEvent;
import xyz.chemthunder.sarcous.core.Sarcous;

/**
 * @author Chemthunder
 */
public interface SarcousSoundEvents {
    SoundEventRegistrant plugin = new SoundEventRegistrant(Sarcous.MOD_ID);

    SoundEvent PING = plugin.register("item.geolocate");

    static void init() {}
}
