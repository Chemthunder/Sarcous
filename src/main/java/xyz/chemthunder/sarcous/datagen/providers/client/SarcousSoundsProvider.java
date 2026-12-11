package xyz.chemthunder.sarcous.datagen.providers.client;

import net.fabricmc.fabric.api.client.datagen.v1.builder.SoundTypeBuilder;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricSoundsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.index.SarcousSoundEvents;

import java.util.concurrent.CompletableFuture;

/**
 * @author Chemthunder
 */
public class SarcousSoundsProvider extends FabricSoundsProvider {
    public SarcousSoundsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    protected void configure(HolderLookup.Provider registryLookup, SoundExporter exporter) {
        exporter.add(
                SarcousSoundEvents.PING,
                SoundTypeBuilder.of()
                        .sound(
                                SoundTypeBuilder.EntryBuilder.ofFile(
                                        Sarcous.id("item/geolocate")
                                )
                        )
                        .subtitle("sounds.sarcous.item.geolocate")
        );
    }

    public String getName() {
        return "Sounds";
    }
}
