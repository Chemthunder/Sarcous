package xyz.chemthunder.sarcous.core.util.collection;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.resources.FileToIdConverter;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.SimpleJsonResourceReloadListener;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jspecify.annotations.Nullable;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.util.data.ExtruderOutput;

import java.util.*;

/**
 * @author Chemthunder
 */
public class ExtruderOutputCollector extends SimpleJsonResourceReloadListener<ExtruderOutput> {
    public static final Map<Identifier, ExtruderOutput> LOADED_DATA = new HashMap<>();
    public static final String path = "machinery/extruder";

    public ExtruderOutputCollector() {
        super(ExtruderOutput.CODEC, FileToIdConverter.json(path));
    }

    protected void apply(Map<Identifier, ExtruderOutput> preparations, ResourceManager manager, ProfilerFiller profiler) {
        LOADED_DATA.clear();
        LOADED_DATA.putAll(preparations);

        if (FabricLoader.getInstance().isDevelopmentEnvironment()) {
            Sarcous.LOGGER.info("Applied data: {}", Arrays.toString(LOADED_DATA.keySet().toArray()));
        }
    }

    public static int getPassReference(ItemLike itemLike) {
        Item item = itemLike.asItem();
        List<ExtruderOutput> v = new ArrayList<>(LOADED_DATA.values());

        for (ExtruderOutput e : v) {
            if (e.input() == item) {
                return e.passes();
            }
        }

        return ExtruderOutput.DEFAULT_PASSES;
    }

    public static boolean extrudable(ItemLike itemLike) {
        Item item = itemLike.asItem();
        List<ExtruderOutput> v = new ArrayList<>(LOADED_DATA.values());

        for (ExtruderOutput e : v) {
            if (e.input() == item) {
                return true;
            }
        }

        return false;
    }

    @Nullable
    public static ItemStack getExtrusionOutput(ItemLike itemLike) {
        Item item = itemLike.asItem();
        List<ExtruderOutput> v = new ArrayList<>(LOADED_DATA.values());

        for (ExtruderOutput e : v) {
            if (e.input() == item) {
                return e.output();
            }
        }

        return null;
    }
}
