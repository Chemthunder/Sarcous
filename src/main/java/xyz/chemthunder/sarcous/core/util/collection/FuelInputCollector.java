package xyz.chemthunder.sarcous.core.util.collection;

import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.util.data.FuelInput;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * @author Chemthunder
 */
public class FuelInputCollector extends SimpleJsonResourceReloadListener<FuelInput> {
    public static final Map<Identifier, FuelInput> LOADED_DATA = new HashMap<>();
    public static final String path = "machinery/fuel_input";

    public FuelInputCollector() {
        super(FuelInput.CODEC, FileToIdConverter.json(path));
    }

    protected void apply(Map<Identifier, FuelInput> preparations, ResourceManager manager, ProfilerFiller profiler) {
        LOADED_DATA.clear();
        LOADED_DATA.putAll(preparations);

        Sarcous.LOGGER.info("Applied data: {}", Arrays.toString(LOADED_DATA.keySet().toArray()));
    }
}
