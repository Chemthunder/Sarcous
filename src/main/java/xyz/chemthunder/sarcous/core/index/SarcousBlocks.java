package xyz.chemthunder.sarcous.core.index;

import net.acoyt.acornlib.api.registrants.BlockRegistrant;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.block.*;
import xyz.chemthunder.sarcous.core.block.PipeBlock;
import xyz.chemthunder.sarcous.core.util.EnergyTier;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

/**
 * @author Chemthunder
 */
public interface SarcousBlocks {
    BlockRegistrant plugin = new BlockRegistrant(Sarcous.MOD_ID);

    Map<EnergyTier, Block> STOCKPILES = registerTiered("stockpile", StockpileBlock::new);
    Map<EnergyTier, Block> HARVESTERS = registerTiered("harvester", HarvesterBlock::new);
    Map<EnergyTier, Block> EXTRUDERS = registerTiered("extruder", ExtruderBlock::new);
    Map<EnergyTier, Block> SHRIVELS = registerTiered("shrivel", ShrivelBlock::new);

    Map<EnergyTier, Block> FANS = registerTiered("fan", FanBlock::new, true);
    Map<EnergyTier, Block> GENERATORS = registerTiered("generator", GeneratorBlock::new, true);

    // Misc Machines
    Block PIPE = plugin.registerWithItem("pipe",
            PipeBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                    .sound(SoundType.IRON)
                    .dynamicShape()
                    .noOcclusion()
    );

    Block SPLITTER = plugin.registerWithItem("splitter",
            SplitterBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                    .sound(SoundType.IRON)
    );

    Block BATTERY = plugin.registerWithItem("battery",
            BatteryBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                    .sound(SoundType.IRON)
    );

    // Dustshale
    Block SARKITE_DEPOSIT = plugin.registerWithItem("sarkite_deposit",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK)
                    .sound(SoundType.NETHER_GOLD_ORE)
    );

    Block DUSTSHALE = plugin.registerWithItem("dustshale",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE)
                    .sound(SoundType.DEEPSLATE)
    );

    Block DUSTSHALE_SLAB = plugin.registerWithItem("dustshale_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE_SLAB)
                    .sound(SoundType.DEEPSLATE)
    );

    Block DUSTSHALE_STAIRS = plugin.registerWithItem("dustshale_stair",
            (properties -> new StairBlock(DUSTSHALE.defaultBlockState(), properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE_STAIRS)
                    .sound(SoundType.DEEPSLATE)
    );

    Block DUSTSHALE_WALL = plugin.registerWithItem("dustshale_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.COBBLED_DEEPSLATE_WALL)
                    .sound(SoundType.DEEPSLATE)
    );

    // Dustshale Bricks
    Block DUSTSHALE_BRICKS = plugin.registerWithItem("dustshale_bricks",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICKS)
                    .sound(SoundType.DEEPSLATE_BRICKS)
    );

    Block DUSTSHALE_BRICK_SLAB = plugin.registerWithItem("dustshale_brick_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB)
                    .sound(SoundType.DEEPSLATE_BRICKS)
    );

    Block DUSTSHALE_BRICK_STAIRS = plugin.registerWithItem("dustshale_brick_stairs",
            (properties -> new StairBlock(DUSTSHALE_BRICKS.defaultBlockState(), properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_SLAB)
                    .sound(SoundType.DEEPSLATE_BRICKS)
    );

    Block DUSTSHALE_BRICK_WALL = plugin.registerWithItem("dustshale_brick_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_BRICK_WALL)
                    .sound(SoundType.DEEPSLATE)
    );

    // Dustshale Tiles
    Block DUSTSHALE_TILES = plugin.registerWithItem("dustshale_tiles",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILES)
                    .sound(SoundType.DEEPSLATE_TILES)
    );

    Block DUSTSHALE_TILE_SLAB = plugin.registerWithItem("dustshale_tile_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILE_SLAB)
                    .sound(SoundType.DEEPSLATE_TILES)
    );

    Block DUSTSHALE_TILE_STAIRS = plugin.registerWithItem("dustshale_tile_stairs",
            (properties -> new StairBlock(DUSTSHALE_TILES.defaultBlockState(), properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILE_STAIRS)
                    .sound(SoundType.DEEPSLATE_TILES)
    );

    Block DUSTSHALE_TILE_WALL = plugin.registerWithItem("dustshale_tile_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILE_WALL)
                    .sound(SoundType.DEEPSLATE)
    );

    // Schist
    Block IRON_DEPOSIT = plugin.registerWithItem("iron_deposit",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK)
                    .sound(SoundType.NETHER_GOLD_ORE)
    );

    Block SCHIST = plugin.registerWithItem("schist",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF)
                    .sound(SoundType.STONE)
    );

    Block SCHIST_SLAB = plugin.registerWithItem("schist_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF_SLAB)
                    .sound(SoundType.STONE)
    );

    Block SCHIST_STAIRS = plugin.registerWithItem("schist_stairs",
            (properties -> new StairBlock(SCHIST.defaultBlockState(), properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_STAIRS)
                    .sound(SoundType.DEEPSLATE_TILES)
    );

    Block SCHIST_WALL = plugin.registerWithItem("schist_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_WALL)
                    .sound(SoundType.DEEPSLATE)
    );

    Block SCHIST_BRICKS = plugin.registerWithItem("schist_bricks",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE)
                    .sound(SoundType.STONE)
    );

    Block SCHIST_BRICK_SLAB = plugin.registerWithItem("schist_brick_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE)
                    .sound(SoundType.STONE)
    );

    Block SCHIST_BRICK_STAIRS = plugin.registerWithItem("schist_brick_stairs",
            (properties -> new StairBlock(SCHIST_BRICKS.defaultBlockState(), properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_STAIRS)
                    .sound(SoundType.DEEPSLATE_TILES)
    );

    Block SCHIST_BRICK_WALL = plugin.registerWithItem("schist_brick_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_WALL)
                    .sound(SoundType.DEEPSLATE)
    );

    Block SCHIST_TILES = plugin.registerWithItem("schist_tiles",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF_BRICKS)
                    .sound(SoundType.STONE)
    );

    Block SCHIST_TILE_SLAB = plugin.registerWithItem("schist_tile_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE)
                    .sound(SoundType.STONE)
    );

    Block SCHIST_TILE_STAIRS = plugin.registerWithItem("schist_tile_stairs",
            (properties -> new StairBlock(SCHIST_TILES.defaultBlockState(), properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_STAIRS)
                    .sound(SoundType.DEEPSLATE_TILES)
    );

    Block SCHIST_TILE_WALL = plugin.registerWithItem("schist_tile_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_WALL)
                    .sound(SoundType.DEEPSLATE)
    );

    Block POLISHED_SCHIST = plugin.registerWithItem("polished_schist",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.TUFF_BRICKS)
                    .sound(SoundType.STONE)
    );

    Block POLISHED_SCHIST_SLAB = plugin.registerWithItem("polished_schist_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE)
                    .sound(SoundType.STONE)
    );

    Block POLISHED_SCHIST_STAIRS = plugin.registerWithItem("polished_schist_stairs",
            (properties -> new StairBlock(SCHIST_TILES.defaultBlockState(), properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_STAIRS)
                    .sound(SoundType.DEEPSLATE_TILES)
    );

    Block POLISHED_SCHIST_WALL = plugin.registerWithItem("polished_schist_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.POLISHED_DEEPSLATE_WALL)
                    .sound(SoundType.DEEPSLATE)
    );

    // External Deposits
    Block COAL_DEPOSIT = plugin.registerWithItem("coal_deposit",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK)
                    .sound(SoundType.STONE)
    );

    Block COPPER_DEPOSIT = plugin.registerWithItem("copper_deposit",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK)
                    .sound(SoundType.STONE)
    );

    Block GOLD_DEPOSIT = plugin.registerWithItem("gold_deposit",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.BEDROCK)
                    .sound(SoundType.STONE)
    );

    // Sarkite Torch
    Block SARKITE_TORCH = plugin.registerWithItem("sarkite_torch",
            (properties -> new TorchBlock(SarcousParticleTypes.SARKITE_FLAME, properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.TORCH)
                    .sound(SoundType.WOOD)
                    .lightLevel((blockState -> 15))
                    .emissiveRendering((blockState, blockGetter, blockPos) -> true)
                    .instabreak()
    );

    Block SARKITE_WALL_TORCH = plugin.register("sarkite_wall_torch",
            (properties -> new WallTorchBlock(SarcousParticleTypes.SARKITE_FLAME, properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.WALL_TORCH)
                    .sound(SoundType.WOOD)
                    .lightLevel((blockState -> 15))
                    .emissiveRendering((blockState, blockGetter, blockPos) -> true)
                    .instabreak()
    );

    Block SARKITE_GRATE = plugin.registerWithItem("sarkite_grate",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_GRATE)
                    .sound(SoundType.COPPER_GRATE)

    );

    Block SARKITE_BARS = plugin.registerWithItem("sarkite_bars",
            IronBarsBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BARS)
                    .sound(SoundType.IRON)
    );

    Block SARKITE_LANTERN = plugin.registerWithItem("sarkite_lantern",
            LanternBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.LANTERN)
                    .sound(SoundType.IRON)
                    .lightLevel((blockState -> 15))
                    .emissiveRendering((blockState, blockGetter, blockPos) -> true)
    );

    Block SARKITE_CHAIN = plugin.registerWithItem("sarkite_chain",
            ChainBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.COPPER_CHAIN.waxed())
                    .sound(SoundType.COPPER)
                    .noOcclusion()
    );

    // Raw Sarkite Block
    Block RAW_SARKITE_BLOCK = plugin.registerWithItem("raw_sarkite_block",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK)
                    .sound(SoundType.IRON)
    );

    // Sarkite Block
    Block SARKITE_BLOCK = plugin.registerWithItem("sarkite_block",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                    .sound(SoundType.IRON)
    );

    Block SARKITE_SLAB = plugin.registerWithItem("sarkite_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK)
                    .sound(SoundType.IRON)
    );

    Block SARKITE_STAIRS = plugin.registerWithItem("sarkite_stairs",
            (properties -> new StairBlock(SARKITE_BLOCK.defaultBlockState(), properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILE_STAIRS)
                    .sound(SoundType.IRON)
    );

    Block SARKITE_WALL = plugin.registerWithItem("sarkite_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILE_WALL)
                    .sound(SoundType.IRON)
    );

    // Cut Sarkite
    Block CUT_SARKITE_BLOCK = plugin.registerWithItem("cut_sarkite_block",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                    .sound(SoundType.IRON)
    );

    Block CUT_SARKITE_SLAB = plugin.registerWithItem("cut_sarkite_slab",
            SlabBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK)
                    .sound(SoundType.IRON)
    );

    Block CUT_SARKITE_STAIRS = plugin.registerWithItem("cut_sarkite_stairs",
            (properties -> new StairBlock(CUT_SARKITE_BLOCK.defaultBlockState(), properties)),
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILE_STAIRS)
                    .sound(SoundType.IRON)
    );

    Block CUT_SARKITE_WALL = plugin.registerWithItem("cut_sarkite_wall",
            WallBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.DEEPSLATE_TILE_WALL)
                    .sound(SoundType.IRON)
    );

    Block ASHTRAY = plugin.register("ashtray",
            AshtrayBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)
                    .sound(SoundType.GLASS)
                    .instabreak()
    );

    Block RUBBER_BLOCK = plugin.registerWithItem("rubber_block",
            RubberBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.SLIME_BLOCK)
                    .sound(SoundType.SLIME_BLOCK)
    );

    static void init() {}

    @Environment(EnvType.CLIENT)
    static void clinit() {
        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.TRANSLUCENT,
                ASHTRAY,
                SARKITE_GRATE,
                SARKITE_BARS,
                SARKITE_CHAIN,
                SARKITE_LANTERN
        );

        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT,
                ASHTRAY,
                SARKITE_GRATE,
                SARKITE_BARS,
                SARKITE_CHAIN,
                SARKITE_LANTERN
        );
    }

    static Map<EnergyTier, Block> registerTiered(String name, BiFunction<BlockBehaviour.Properties, EnergyTier, Block> factory, boolean useAlternative) {
        Map<EnergyTier, Block> list = new HashMap<>();
        for (EnergyTier tier : Arrays.stream(EnergyTier.values()).filter((Sarcous.ALLOWED_TIERS::contains)).toList()) {
            Block bl = plugin.registerWithItem(
                    (useAlternative ? tier.getAlternative() : tier.getSerializedName()).toLowerCase() + "_" + name,
                    settings -> factory.apply(settings, tier),
                    BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
            );
            list.put(tier, bl);
        }
        return list;
    }

    static Map<EnergyTier, Block> registerTiered(String name, BiFunction<BlockBehaviour.Properties, EnergyTier, Block> factory) {
        return registerTiered(name, factory, false);
    }

    private static BlockBehaviour.Properties wallVariant(Block block, boolean bl) {
        BlockBehaviour.Properties properties = BlockBehaviour.Properties.of().overrideLootTable(block.getLootTable());
        if (bl) {
            properties = properties.overrideDescription(block.getDescriptionId());
        }

        return properties;
    }
}