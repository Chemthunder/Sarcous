package xyz.chemthunder.sarcous.core;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.RenderStateDataKey;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.color.item.ItemTintSources;
import xyz.chemthunder.sarcous.core.client.event.BarometricPollutionEvent;
import xyz.chemthunder.sarcous.core.client.event.GeolocatorPingEvents;
import xyz.chemthunder.sarcous.core.client.event.PollutionFadeInEvent;
import xyz.chemthunder.sarcous.core.client.event.PonderEvents;
import xyz.chemthunder.sarcous.core.client.item.RollieBlackeningSource;
import xyz.chemthunder.sarcous.core.index.SarcousBlockEntityTypes;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.SarcousParticleTypes;
import xyz.chemthunder.sarcous.core.networking.SarcousNetworking;

/**
 * @author Chemthunder
 */
@Environment(EnvType.CLIENT)
public class SarcousClient implements ClientModInitializer {
    public static final RenderStateDataKey<Boolean> OVERCLOCKED = RenderStateDataKey.create();

    public void onInitializeClient() {
        SarcousNetworking.clientbound();

        PonderEvents.init();
        GeolocatorPingEvents.init();

        SarcousBlockEntityTypes.clinit();
        SarcousBlocks.clinit();
        SarcousParticleTypes.clinit();

        HudElementRegistry.addFirst(Sarcous.id("pollution"), new BarometricPollutionEvent());

        ClientTickEvents.START_CLIENT_TICK.register(new PollutionFadeInEvent());

        ItemTintSources.ID_MAPPER.put(RollieBlackeningSource.ID, RollieBlackeningSource.CODEC);
    }
}
