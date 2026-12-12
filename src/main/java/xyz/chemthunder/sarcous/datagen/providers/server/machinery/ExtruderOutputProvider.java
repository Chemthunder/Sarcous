package xyz.chemthunder.sarcous.datagen.providers.server.machinery;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricCodecDataProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.index.SarcousItems;
import xyz.chemthunder.sarcous.core.util.collection.ExtruderOutputCollector;
import xyz.chemthunder.sarcous.core.util.data.ExtruderOutput;

import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

/**
 * @author Chemthunder
 */
public class ExtruderOutputProvider extends FabricCodecDataProvider<ExtruderOutput> {
    public ExtruderOutputProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(dataOutput, registriesFuture, PackOutput.Target.DATA_PACK, ExtruderOutputCollector.path, ExtruderOutput.CODEC);
    }

    protected void configure(BiConsumer<Identifier, ExtruderOutput> provider, HolderLookup.Provider lookup) {
        define(
                provider,
                5,
                Items.RESIN_CLUMP,
                SarcousItems.RUBBER.getDefaultInstance()
        );

        define(
                provider,
                1,
                Items.REDSTONE,
                Items.GUNPOWDER.getDefaultInstance()
        );

        define(
                provider,
                ExtruderOutput.DEFAULT_PASSES,
                Items.BLAZE_ROD,
                Items.BLAZE_POWDER.getDefaultInstance(),
                6
        );
    }

    private static void define(BiConsumer<Identifier, ExtruderOutput> provider, int passes, Item input, ItemStack output) {
        provider.accept(
                Sarcous.id(BuiltInRegistries.ITEM.getKey(input).getPath()),
                new ExtruderOutput(
                        passes,
                        input,
                        output
                )
        );
    }

    private static void define(BiConsumer<Identifier, ExtruderOutput> provider, int passes, Item input, ItemStack output, int count) {
        define(provider, passes, input, output.copyWithCount(count));
    }

    public String getName() {
        return "Extruder Data";
    }
}
