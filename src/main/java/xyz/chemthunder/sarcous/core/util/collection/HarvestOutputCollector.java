package xyz.chemthunder.sarcous.core.util.collection;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.util.data.HarvestOutput;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Chemthunder
 */
public class HarvestOutputCollector extends SimpleJsonResourceReloadListener<HarvestOutput> {
    public static final Map<Identifier, HarvestOutput> LOADED_DATA = new HashMap<>();
    public static final String path = "machinery/harvest_output";

    public HarvestOutputCollector() {
        super(HarvestOutput.CODEC, FileToIdConverter.json(path));
    }

    protected void apply(Map<Identifier, HarvestOutput> preparations, ResourceManager manager, ProfilerFiller profiler) {
        LOADED_DATA.clear();
        LOADED_DATA.putAll(preparations);

        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            Sarcous.LOGGER.info("Applied data: {}", Arrays.toString(LOADED_DATA.keySet().toArray()));
        }
    }
}
