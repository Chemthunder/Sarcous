package xyz.chemthunder.sarcous.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import xyz.chemthunder.sarcous.datagen.providers.client.SarcousLanguageProvider;
import xyz.chemthunder.sarcous.datagen.providers.client.SarcousModelProvider;
import xyz.chemthunder.sarcous.datagen.providers.client.SarcousSoundsProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.SarcousAdvancementProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.machinery.DrillOutputProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.machinery.FuelInputProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.tag.SarcousBlockEntityTypeTagProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.tag.SarcousBlockTagProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.tag.SarcousItemTagProvider;

/**
 * @author Chemthunder
 */
public class SarcousDataGenerator implements DataGeneratorEntrypoint {
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		/// CLIENT ===
		pack.addProvider(SarcousModelProvider::new);
		pack.addProvider(SarcousLanguageProvider::new);
		pack.addProvider(SarcousSoundsProvider::new);

		/// SERVER ===
		pack.addProvider(FuelInputProvider::new);
		pack.addProvider(DrillOutputProvider::new);

		pack.addProvider(SarcousAdvancementProvider::new);

		pack.addProvider(SarcousBlockEntityTypeTagProvider::new);
		pack.addProvider(SarcousBlockTagProvider::new);
		pack.addProvider(SarcousItemTagProvider::new);
	}
}
