package xyz.chemthunder.sarcous.datagen.providers.client;

import net.acoyt.acornlib.api.util.DataUtils;
import net.acoyt.acornlib.api.util.MiscUtils;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.SarcousItems;
import xyz.chemthunder.sarcous.core.index.SarcousMobEffects;
import xyz.chemthunder.sarcous.core.index.data.SarcousDamageTypes;
import xyz.chemthunder.sarcous.core.util.EnergyTier;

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
        translationBuilder.add(SarcousItems.ROLLIE, "Rollie");
        translationBuilder.add(SarcousItems.ASHTRAY, "Ashtray");
        translationBuilder.add(SarcousItems.GEOLOCATOR, "Geolocator");
        translationBuilder.add(SarcousItems.AMELIORATE, "Ameliorate");
        translationBuilder.add(SarcousItems.WRENCH, "Wrench");
        translationBuilder.add(SarcousItems.OPERATOR_WRENCH, "Operator Wrench");

        translationBuilder.add(SarcousItems.MELTED_RESIN, "Melted Resin");
        translationBuilder.add(SarcousItems.RUBBER, "Rubber");

        translationBuilder.add(SarcousItems.RAW_SARKITE, "Raw Sarkite");
        translationBuilder.add(SarcousItems.RAW_SARKITE_NUGGET, "Raw Sarkite Nugget");
        translationBuilder.add(SarcousItems.SARKITE_INGOT, "Sarkite Ingot");
        translationBuilder.add(SarcousItems.SARKITE_NUGGET, "Sarkite Nugget");

        translationBuilder.add(SarcousItems.COAL_LUMP, "Coal Lump");
        translationBuilder.add(SarcousItems.LAPIS_CHUNK, "Lapis Chunk");
        translationBuilder.add(SarcousItems.RAW_COPPER_NUGGET, "Raw Copper Nugget");
        translationBuilder.add(SarcousItems.RAW_GOLD_NUGGET, "Raw Gold Nugget");
        translationBuilder.add(SarcousItems.RAW_IRON_NUGGET, "Raw Iron Nugget");
        translationBuilder.add(SarcousItems.REDSTONE_SPECK, "Redstone Speck");

        translationBuilder.add(SarcousMobEffects.HYPOVOLEMIA.value(), "Hypovolemia");

        translationBuilder.add(SarcousBlocks.SARKITE_DEPOSIT, "Sarkite Deposit");
        translationBuilder.add(SarcousBlocks.COAL_DEPOSIT, "Coal Deposit");
        translationBuilder.add(SarcousBlocks.COPPER_DEPOSIT, "Copper Deposit");
        translationBuilder.add(SarcousBlocks.GOLD_DEPOSIT, "Gold Deposit");
        translationBuilder.add(SarcousBlocks.IRON_DEPOSIT, "Iron Deposit");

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

        translationBuilder.add(SarcousBlocks.SCHIST, "Schist");
        translationBuilder.add(SarcousBlocks.SCHIST_SLAB, "Schist Slab");
        translationBuilder.add(SarcousBlocks.SCHIST_STAIRS, "Schist Stairs");
        translationBuilder.add(SarcousBlocks.SCHIST_WALL, "Schist Wall");

        translationBuilder.add(SarcousBlocks.SCHIST_TILES, "Schist Tiles");
        translationBuilder.add(SarcousBlocks.SCHIST_TILE_SLAB, "Schist Tile Slab");
        translationBuilder.add(SarcousBlocks.SCHIST_TILE_STAIRS, "Schist Tile Stairs");
        translationBuilder.add(SarcousBlocks.SCHIST_TILE_WALL, "Schist Tile Wall");

        translationBuilder.add(SarcousBlocks.SCHIST_BRICKS, "Schist Bricks");
        translationBuilder.add(SarcousBlocks.SCHIST_BRICK_SLAB, "Schist Brick Slab");
        translationBuilder.add(SarcousBlocks.SCHIST_BRICK_STAIRS, "Schist Brick Stairs");
        translationBuilder.add(SarcousBlocks.SCHIST_BRICK_WALL, "Schist Brick Wall");

        translationBuilder.add(SarcousBlocks.POLISHED_SCHIST, "Polished Schist");
        translationBuilder.add(SarcousBlocks.POLISHED_SCHIST_SLAB, "Polished Schist Slab");
        translationBuilder.add(SarcousBlocks.POLISHED_SCHIST_STAIRS, "Polished Schist Stairs");
        translationBuilder.add(SarcousBlocks.POLISHED_SCHIST_WALL, "Polished Schist Wall");

        translationBuilder.add(SarcousBlocks.RAW_SARKITE_BLOCK, "Block of Raw Sarkite");

        translationBuilder.add(SarcousBlocks.SARKITE_BLOCK, "Block of Sarkite");
        translationBuilder.add(SarcousBlocks.SARKITE_SLAB, "Sarkite Slab");
        translationBuilder.add(SarcousBlocks.SARKITE_STAIRS, "Sarkite Stairs");
        translationBuilder.add(SarcousBlocks.SARKITE_WALL, "Sarkite Wall");

        translationBuilder.add(SarcousBlocks.CUT_SARKITE_BLOCK, "Cut Sarkite Block");
        translationBuilder.add(SarcousBlocks.CUT_SARKITE_SLAB, "Cut Sarkite Slab");
        translationBuilder.add(SarcousBlocks.CUT_SARKITE_STAIRS, "Cut Sarkite Stairs");
        translationBuilder.add(SarcousBlocks.CUT_SARKITE_WALL, "Cut Sarkite Wall");

        translationBuilder.add(SarcousBlocks.SARKITE_TORCH, "Sarkite Torch");
        translationBuilder.add(SarcousBlocks.SARKITE_LANTERN, "Sarkite Lantern");
        translationBuilder.add(SarcousBlocks.SARKITE_CHAIN, "Sarkite Chains");
        translationBuilder.add(SarcousBlocks.SARKITE_BARS, "Sarkite Bars");
        translationBuilder.add(SarcousBlocks.SARKITE_GRATE, "Sarkite Grate");

        translationBuilder.add(SarcousBlocks.PIPE, "Pipe");
        translationBuilder.add(SarcousBlocks.SPLITTER, "Splitter");
        translationBuilder.add(SarcousBlocks.BATTERY, "Battery");

        translationBuilder.add(SarcousBlocks.RUBBER_BLOCK, "Block of Rubber");

        translationBuilder.add(SarcousItems.DEADBOLT, "Deadbolt");

        translateTiered(translationBuilder, "Harvester", SarcousBlocks.HARVESTERS);
        translateTiered(translationBuilder, "Stockpile", SarcousBlocks.STOCKPILES);
        translateTiered(translationBuilder, "Extruder", SarcousBlocks.EXTRUDERS);
        translateTiered(translationBuilder, "Shrivel", SarcousBlocks.SHRIVELS);

        translateTiered(translationBuilder, "Fan", SarcousBlocks.FANS, true);
        translateTiered(translationBuilder, "Generator", SarcousBlocks.GENERATORS, true);

        DataUtils.registerDamageType(
                translationBuilder,
                SarcousDamageTypes.SHRIVELS,
                "%1$s was consumed by a shrivel",
                "%1$s was consumed by %2$s's shrivel",
                "%1$s was consumed by %2$s's shrivel"
        );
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
