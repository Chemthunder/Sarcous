package xyz.chemthunder.sarcous.datagen.providers.client;

import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.model.*;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import xyz.chemthunder.sarcous.core.client.item.RollieBlackeningSource;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.SarcousItems;

import static net.minecraft.client.data.models.BlockModelGenerators.plainVariant;

/**
 * @author Chemthunder
 */
public class SarcousModelProvider extends FabricModelProvider {
    public SarcousModelProvider(FabricDataOutput output) {
        super(output);
    }

    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        blockStateModelGenerator.createTrivialCube(SarcousBlocks.SARKITE_DEPOSIT);
        blockStateModelGenerator.createTrivialCube(SarcousBlocks.COAL_DEPOSIT);
        blockStateModelGenerator.createTrivialCube(SarcousBlocks.GOLD_DEPOSIT);
        blockStateModelGenerator.createTrivialCube(SarcousBlocks.IRON_DEPOSIT);
        blockStateModelGenerator.createTrivialCube(SarcousBlocks.COPPER_DEPOSIT);

        blockStateModelGenerator.createTrivialCube(SarcousBlocks.SPLITTER);
        blockStateModelGenerator.createTrivialCube(SarcousBlocks.BATTERY);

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

        blockStateModelGenerator.createTrivialCube(SarcousBlocks.RAW_SARKITE_BLOCK);

        blockStateModelGenerator.family(SarcousBlocks.SARKITE_BLOCK)
                .stairs(SarcousBlocks.SARKITE_STAIRS)
                .slab(SarcousBlocks.SARKITE_SLAB)
                .wall(SarcousBlocks.SARKITE_WALL);

        blockStateModelGenerator.family(SarcousBlocks.CUT_SARKITE_BLOCK)
                .stairs(SarcousBlocks.CUT_SARKITE_STAIRS)
                .slab(SarcousBlocks.CUT_SARKITE_SLAB)
                .wall(SarcousBlocks.CUT_SARKITE_WALL);

        blockStateModelGenerator.family(SarcousBlocks.SCHIST)
                .stairs(SarcousBlocks.SCHIST_STAIRS)
                .slab(SarcousBlocks.SCHIST_SLAB)
                .wall(SarcousBlocks.SCHIST_WALL);

        blockStateModelGenerator.family(SarcousBlocks.SCHIST_TILES)
                .stairs(SarcousBlocks.SCHIST_TILE_STAIRS)
                .slab(SarcousBlocks.SCHIST_TILE_SLAB)
                .wall(SarcousBlocks.SCHIST_TILE_WALL);

        blockStateModelGenerator.family(SarcousBlocks.SCHIST_BRICKS)
                .stairs(SarcousBlocks.SCHIST_BRICK_STAIRS)
                .slab(SarcousBlocks.SCHIST_BRICK_SLAB)
                .wall(SarcousBlocks.SCHIST_BRICK_WALL);

        blockStateModelGenerator.family(SarcousBlocks.POLISHED_SCHIST)
                .stairs(SarcousBlocks.POLISHED_SCHIST_STAIRS)
                .slab(SarcousBlocks.POLISHED_SCHIST_SLAB)
                .wall(SarcousBlocks.POLISHED_SCHIST_WALL);

        blockStateModelGenerator.createNormalTorch(SarcousBlocks.SARKITE_TORCH, SarcousBlocks.SARKITE_WALL_TORCH);

        blockStateModelGenerator.createTrivialCube(SarcousBlocks.SARKITE_GRATE);

        blockStateModelGenerator.createBarsAndItem(SarcousBlocks.SARKITE_BARS);
        blockStateModelGenerator.createLantern(SarcousBlocks.SARKITE_LANTERN);

        blockStateModelGenerator.createAxisAlignedPillarBlockCustomModel(
                SarcousBlocks.SARKITE_CHAIN,
                plainVariant(
                        TexturedModel.CHAIN.create(
                                SarcousBlocks.SARKITE_CHAIN,
                                blockStateModelGenerator.modelOutput
                        )
                )
        );

        blockStateModelGenerator.createAxisAlignedPillarBlock(SarcousBlocks.RUBBER_BLOCK, TexturedModel.CUBE_TOP);

        generateRotationsViaFacing(blockStateModelGenerator, SarcousBlocks.PIPE, false);

        SarcousBlocks.HARVESTERS.values().forEach(block -> generateRotationsViaFacing(blockStateModelGenerator, block));
        SarcousBlocks.FANS.values().forEach(block -> generateRotationsViaFacing(blockStateModelGenerator, block));

        SarcousBlocks.STOCKPILES.forEach((tier, block) -> blockStateModelGenerator.createTrivialBlock(block, TexturedModel.CUBE_TOP_BOTTOM));
        SarcousBlocks.EXTRUDERS.forEach((tier, block) -> blockStateModelGenerator.createTrivialBlock(block, TexturedModel.CUBE_TOP_BOTTOM));
        SarcousBlocks.GENERATORS.forEach((tier, block) -> blockStateModelGenerator.createTrivialBlock(block, TexturedModel.CUBE_TOP_BOTTOM));
        SarcousBlocks.SHRIVELS.forEach((tier, block) -> blockStateModelGenerator.createTrivialBlock(block, TexturedModel.CUBE_TOP_BOTTOM));
    }

    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(SarcousItems.RAW_SARKITE, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.RAW_SARKITE_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.SARKITE_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.SARKITE_INGOT, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.MELTED_RESIN, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.RUBBER, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.AMELIORATE, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.ASHTRAY, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.GEOLOCATOR, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.WRENCH, ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.OPERATOR_WRENCH, SarcousItems.WRENCH, ModelTemplates.FLAT_HANDHELD_ITEM);

        itemModelGenerator.generateFlatItem(SarcousBlocks.SARKITE_CHAIN.asItem(), ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.COAL_LUMP, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.LAPIS_CHUNK, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.RAW_COPPER_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.RAW_GOLD_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.RAW_IRON_NUGGET, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(SarcousItems.REDSTONE_SPECK, ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(SarcousItems.DEADBOLT, ModelTemplates.FLAT_ITEM);

        generateRollie(itemModelGenerator);
    }

    private void generateRotationsViaFacing(BlockModelGenerators generator, Block block, boolean generateModel) {
        if (generateModel) {
            ModelTemplates.CUBE_BOTTOM_TOP.create(
                    block,
                    TextureMapping.cubeBottomTop(block),
                    generator.modelOutput
            );
        }

        generator.blockStateOutput.accept(
                MultiVariantGenerator.dispatch(
                        block,
                        plainVariant(ModelLocationUtils.getModelLocation(block))
                ).with(BlockModelGenerators.ROTATIONS_COLUMN_WITH_FACING)
        );
    }

    private void generateRotationsViaFacing(BlockModelGenerators generator, Block block) {
        generateRotationsViaFacing(generator, block, true);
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
