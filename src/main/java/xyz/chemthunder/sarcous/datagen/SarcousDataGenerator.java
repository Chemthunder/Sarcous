package xyz.chemthunder.sarcous.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import xyz.chemthunder.sarcous.core.index.data.SarcousDamageTypes;
import xyz.chemthunder.sarcous.datagen.providers.client.SarcousLanguageProvider;
import xyz.chemthunder.sarcous.datagen.providers.client.SarcousModelProvider;
import xyz.chemthunder.sarcous.datagen.providers.client.SarcousParticleProvider;
import xyz.chemthunder.sarcous.datagen.providers.client.SarcousSoundsProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.SarcousAdvancementProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.SarcousBlockLootTableProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.SarcousDynamicRegistryProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.SarcousRecipeProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.machinery.ExtruderOutputProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.machinery.FuelInputProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.machinery.HarvestOutputProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.tag.SarcousBlockTagProvider;
import xyz.chemthunder.sarcous.datagen.providers.server.tag.SarcousItemTagProvider;

/**
 * @author Chemthunder
 */
public class SarcousDataGenerator implements DataGeneratorEntrypoint {
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		var pack = fabricDataGenerator.createPack();

		/// CLIENT ===
		pack.addProvider(SarcousLanguageProvider::new);
		pack.addProvider(SarcousModelProvider::new);
		pack.addProvider(SarcousParticleProvider::new);
		pack.addProvider(SarcousSoundsProvider::new);

		/// SERVER ===
		pack.addProvider(ExtruderOutputProvider::new);
		pack.addProvider(FuelInputProvider::new);
		pack.addProvider(HarvestOutputProvider::new);

		pack.addProvider(SarcousAdvancementProvider::new);
        pack.addProvider(SarcousBlockLootTableProvider::new);
		pack.addProvider(SarcousDynamicRegistryProvider::new);
		pack.addProvider(SarcousRecipeProvider::new);

		pack.addProvider(SarcousBlockTagProvider::new);
		pack.addProvider(SarcousItemTagProvider::new);
	}

	public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.DAMAGE_TYPE, SarcousDamageTypes.key::bootstrap);
	}
}
