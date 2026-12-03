package xyz.chemthunder.sarcous.datagen.providers.client;

import net.acoyt.acornlib.api.util.MiscUtils;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.SarcousItems;
import xyz.chemthunder.sarcous.core.index.SarcousMobEffects;
import xyz.chemthunder.sarcous.core.infrastructure.EnergyTier;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * @author Chemthunder
 */
public class SarcousLanguageProvider extends FabricLanguageProvider {
    public SarcousLanguageProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    public void generateTranslations(HolderLookup.Provider registryLookup, TranslationBuilder translationBuilder) {
        translationBuilder.add(SarcousItems.COLLECTORS_CARVER, "Collector's Carver");
        translationBuilder.add(SarcousItems.ROLLIE, "Rollie");
        translationBuilder.add(SarcousItems.ASHTRAY, "Ashtray");
        translationBuilder.add(SarcousItems.GEOLOCATOR, "Geolocator");
        translationBuilder.add(SarcousItems.AMELIORATE, "Ameliorate");

        translationBuilder.add(SarcousItems.RAW_SARKITE, "Raw Sarkite");
        translationBuilder.add(SarcousItems.SARKITE_NUGGET, "Sarkite Nugget");
        translationBuilder.add(SarcousItems.SARKITE_INGOT, "Sarkite Ingot");

        translationBuilder.add(SarcousMobEffects.HYPOVOLEMIA.value(), "Hypovolemia");

        translationBuilder.add(SarcousBlocks.SARKITE_DEPOSIT, "Sarkite Deposit");

        translationBuilder.add(SarcousBlocks.DUSTSHALE, "Dustshale");
        translationBuilder.add(SarcousBlocks.DUSTSHALE_SLAB, "Dustshale Slab");
        translationBuilder.add(SarcousBlocks.DUSTSHALE_STAIRS, "Dustshale Stairs");
        translationBuilder.add(SarcousBlocks.DUSTSHALE_WALL, "Dustshale Wall");

        translationBuilder.add(SarcousBlocks.DUSTSHALE_BRICKS, "Dustshale Bricks");
        translationBuilder.add(SarcousBlocks.DUSTSHALE_BRICK_SLAB, "Dustshale Brick Slab");
        translationBuilder.add(SarcousBlocks.DUSTSHALE_BRICK_STAIRS, "Dustshale Brick Stairs");
        translationBuilder.add(SarcousBlocks.DUSTSHALE_BRICK_WALL, "Dustshale Brick Wall");

        translationBuilder.add(SarcousBlocks.DUSTSHALE_TILES, "Dustshale Tiles");
        translationBuilder.add(SarcousBlocks.DUSTSHALE_TILE_SLAB, "Dustshale Tile Slab");
        translationBuilder.add(SarcousBlocks.DUSTSHALE_TILE_STAIRS, "Dustshale Tile Stairs");
        translationBuilder.add(SarcousBlocks.DUSTSHALE_TILE_WALL, "Dustshale Tile Wall");

        translationBuilder.add(SarcousBlocks.SARKITE_TORCH, "Sarkite Torch");

        translationBuilder.add(SarcousBlocks.RAW_SARKITE_BLOCK, "Block of Raw Sarkite");

        translateTiered(translationBuilder, "Harvester", SarcousBlocks.HARVESTERS);
        translateTiered(translationBuilder, "Stockpile", SarcousBlocks.STOCKPILES);
        translateTiered(translationBuilder, "Fan", SarcousBlocks.FANS, true);
    }

    public void translateTiered(TranslationBuilder translationBuilder, String suffix, Map<EnergyTier, Block> tiers, boolean useAlternative) {
        for (EnergyTier tier : tiers.keySet()) {
            Block ref = tiers.get(tier);

            if (ref != null) {
                translationBuilder.add(ref, MiscUtils.formatString(useAlternative ? tier.getAlternative() : tier.getSerializedName()) + " " + suffix);
            }
        }
    }

    public void translateTiered(TranslationBuilder translationBuilder, String suffix, Map<EnergyTier, Block> tiers) {
        translateTiered(translationBuilder, suffix, tiers, false);
    }
}
