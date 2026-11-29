package xyz.chemthunder.sarcous.core.event;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.MinecraftServer;
import xyz.chemthunder.sarcous.api.data.FuelInput;
import xyz.chemthunder.sarcous.core.infrastructure.data.FuelInputCollector;

import java.util.Map;

/**
 * @author Chemthunder
 */
public class DataLoggingEvent implements ServerLifecycleEvents.ServerStarted {
    public void onServerStarted(MinecraftServer server) {
        for (Map.Entry<Identifier, FuelInput> entry : FuelInputCollector.LOADED_DATA.entrySet()) {
            server.getPlayerList().broadcastSystemMessage(Component.nullToEmpty("Loaded data: " + entry.getKey()), false);
        }
        server.getPlayerList().broadcastSystemMessage(Component.nullToEmpty("Loaded Sarcous data successfully!"), false);
    }
}
