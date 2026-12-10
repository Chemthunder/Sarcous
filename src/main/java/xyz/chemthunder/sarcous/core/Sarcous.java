package xyz.chemthunder.sarcous.core;

import moth.butterflyapi.mod.ModContext;
import net.acoyt.acornlib.api.event.BetterItemTooltipEvent;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.fabricmc.fabric.api.event.player.BlockEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import xyz.chemthunder.sarcous.core.event.*;
import xyz.chemthunder.sarcous.core.index.*;
import xyz.chemthunder.sarcous.core.networking.SarcousNetworking;
import xyz.chemthunder.sarcous.core.util.EnergyTier;
import xyz.chemthunder.sarcous.core.util.collection.ExtruderOutputCollector;
import xyz.chemthunder.sarcous.core.util.collection.FuelInputCollector;
import xyz.chemthunder.sarcous.core.util.collection.HarvestOutputCollector;

import java.util.List;

/**
 * @author Chemthunder
 */
public class Sarcous implements ModInitializer {
	public static final String MOD_ID = "sarcous";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final List<EnergyTier> ALLOWED_TIERS = List.of(EnergyTier.COALBURNER);

	public static final ModContext MOD = ModContext.of(MOD_ID);

	public void onInitialize() {
		SarcousNetworking.typePayloads();
		SarcousNetworking.serverbound();

		SarcousItems.init();
		SarcousBlocks.init();
		SarcousBlockEntityTypes.init();
		SarcousCreativeModeTabs.init();
		SarcousAttachmentTypes.init();
		SarcousMobEffects.init();
		SarcousDataComponentTypes.init();
		SarcousPlayerTriggers.init();
		SarcousSoundEvents.init();
		SarcousParticleTypes.init();

		PoweredBlockEntityInteractionEvents.init();

		PlayerBlockBreakEvents.AFTER.register(new PopDepositEvent());

		BlockEvents.USE_ITEM_ON.register(new MeltedResinInteractionEvent());

		AttackEntityCallback.EVENT.register(new ApplySavedTargetsEvent());

		BetterItemTooltipEvent.EVENT.register(new SavedTooltipEvent());
		BetterItemTooltipEvent.EVENT.register(new MiscTooltipsEvent());

		ResourceLoader.get(PackType.SERVER_DATA).registerReloader(id(FuelInputCollector.path), new FuelInputCollector());
		ResourceLoader.get(PackType.SERVER_DATA).registerReloader(id(HarvestOutputCollector.path), new HarvestOutputCollector());
		ResourceLoader.get(PackType.SERVER_DATA).registerReloader(id(ExtruderOutputCollector.path), new ExtruderOutputCollector());
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
