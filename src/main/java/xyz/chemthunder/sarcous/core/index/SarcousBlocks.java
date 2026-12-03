package xyz.chemthunder.sarcous.core.index;

import net.acoyt.acornlib.api.registrants.BlockRegistrant;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.BlockRenderLayerMap;
import net.minecraft.client.renderer.chunk.ChunkSectionLayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.block.*;
import xyz.chemthunder.sarcous.core.infrastructure.EnergyTier;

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
    Map<EnergyTier, Block> FANS = registerTiered("fan", FanBlock::new, true);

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
    );

    Block RAW_SARKITE_BLOCK = plugin.registerWithItem("raw_sarkite_block",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK)
                    .sound(SoundType.IRON)
    );

    Block SARKITE_BLOCK = plugin.registerWithItem("sarkite_block",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                    .sound(SoundType.IRON)
    );

    Block CUT_SARKITE_BLOCK = plugin.registerWithItem("cut_sarkite_block",
            Block::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)
                    .sound(SoundType.IRON)
    );

    Block ASHTRAY = plugin.register("ashtray",
            AshtrayBlock::new,
            BlockBehaviour.Properties.ofFullCopy(Blocks.GLASS)
                    .sound(SoundType.GLASS)
                    .instabreak()
    );

    static void init() {}

    @Environment(EnvType.CLIENT)
    static void clinit() {
        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.TRANSLUCENT,
                ASHTRAY,
                SARKITE_GRATE,
                SARKITE_BARS
        );

        BlockRenderLayerMap.putBlocks(ChunkSectionLayer.CUTOUT,
                ASHTRAY,
                SARKITE_GRATE,
                SARKITE_BARS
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
