package xyz.chemthunder.sarcous.datagen.providers.client;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import xyz.chemthunder.sarcous.core.client.item.RollieBlackeningSource;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.SarcousItems;

/**
 * @author Chemthunder
 */
public class SarcousModelProvider extends FabricModelProvider {
    public SarcousModelProvider(FabricDataOutput output) {
        super(output);
    }

    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.createTrivialCube(SarcousBlocks.SARKITE_DEPOSIT);

        blockStateModelGenerator.family(SarcousBlocks.DUSTSHALE)
                .stairs(SarcousBlocks.DUSTSHALE_STAIRS)
                .slab(SarcousBlocks.DUSTSHALE_SLAB)
                .wall(SarcousBlocks.DUSTSHALE_WALL);

        blockStateModelGenerator.family(SarcousBlocks.DUSTSHALE_BRICKS)
                .stairs(SarcousBlocks.DUSTSHALE_BRICK_STAIRS)
                .slab(SarcousBlocks.DUSTSHALE_BRICK_SLAB)
                .wall(SarcousBlocks.DUSTSHALE_BRICK_WALL);

        blockStateModelGenerator.family(SarcousBlocks.DUSTSHALE_TILES)
                .stairs(SarcousBlocks.DUSTSHALE_TILE_STAIRS)
                .slab(SarcousBlocks.DUSTSHALE_TILE_SLAB)
                .wall(SarcousBlocks.DUSTSHALE_TILE_WALL);

        blockStateModelGenerator.createNormalTorch(SarcousBlocks.SARKITE_TORCH, SarcousBlocks.SARKITE_WALL_TORCH);

        blockStateModelGenerator.createTrivialCube(SarcousBlocks.RAW_SARKITE_BLOCK);
        blockStateModelGenerator.createTrivialCube(SarcousBlocks.SARKITE_BLOCK);
        blockStateModelGenerator.createTrivialCube(SarcousBlocks.CUT_SARKITE_BLOCK);
        blockStateModelGenerator.createTrivialCube(SarcousBlocks.SARKITE_GRATE);

        blockStateModelGenerator.createBarsAndItem(SarcousBlocks.SARKITE_BARS);
        blockStateModelGenerator.createLantern(SarcousBlocks.SARKITE_LANTERN);

        blockStateModelGenerator.createAxisAlignedPillarBlock(SarcousBlocks.SARKITE_CHAIN, TexturedModel.CHAIN);

        SarcousBlocks.HARVESTERS.values().forEach(block -> generateRotationsViaFacing(blockStateModelGenerator, block));
        SarcousBlocks.FANS.values().forEach(block -> generateRotationsViaFacing(blockStateModelGenerator, block));

        SarcousBlocks.STOCKPILES.forEach((tier, block) -> blockStateModelGenerator.createTrivialBlock(block, TexturedModel.CUBE_TOP_BOTTOM));
    }

    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(SarcousItems.RAW_SARKITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.RAW_SARKITE_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.SARKITE_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.SARKITE_INGOT, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.COLLECTORS_CARVER, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.AMELIORATE, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.ASHTRAY, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.GEOLOCATOR, ModelTemplates.FLAT_ITEM);

        generateRollie(itemModelGenerator);
    }

    private void generateRotationsViaFacing(BlockModelGenerators generator, Block block) {
        ModelTemplates.CUBE_BOTTOM_TOP.create(
                block,
                TextureMapping.cubeBottomTop(block),
                generator.modelOutput
        );

        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(
                        block,
                        BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(block))
                ).with(BlockModelGenerators.ROTATIONS_COLUMN_WITH_FACING)
        );
    }

    private void generateRollie(ItemModelGenerators generators) {
        Identifier loc = ModelLocationUtils.getModelLocation(SarcousItems.ROLLIE);

        generators.itemModelOutput.accept(SarcousItems.ROLLIE,
                ItemModelUtils.tintedModel(
                        ModelTemplates.FLAT_ITEM.create(
                                loc,
                                TextureMapping.layer0(loc),
                                generators.modelOutput
                        ),
                        new RollieBlackeningSource()
                )
        );
    }
}
