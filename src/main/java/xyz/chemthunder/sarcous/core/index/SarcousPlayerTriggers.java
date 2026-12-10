package xyz.chemthunder.sarcous.core.index;

import net.acoyt.acornlib.api.registrants.CriterionTriggerRegistrant;
import net.minecraft.advancements.criterion.PlayerTrigger;
import xyz.chemthunder.sarcous.core.Sarcous;

/**
 * @author Chemthunder
 */
public interface SarcousPlayerTriggers {
    CriterionTriggerRegistrant plugin = new CriterionTriggerRegistrant(Sarcous.MOD_ID);

    PlayerTrigger FULL_SMOKE = plugin.register("full_smoke", new PlayerTrigger());
    PlayerTrigger PING = plugin.register("geolocator_ping", new PlayerTrigger());
    PlayerTrigger POLLUTED_CHUNK = plugin.register("polluted_chunk", new PlayerTrigger());
    PlayerTrigger TRIGGER_DEADBOLT = plugin.register("trigger_deadbolt", new PlayerTrigger());

    static void init() {}
}
