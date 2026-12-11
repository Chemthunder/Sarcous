package xyz.chemthunder.sarcous.datagen.providers.server;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.SarcousItems;
import xyz.chemthunder.sarcous.core.util.EnergyTier;

import java.util.concurrent.CompletableFuture;

/**
 * @author Chemthunder
 */
public class SarcousRecipeProvider extends FabricRecipeProvider {
    public SarcousRecipeProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    protected RecipeProvider createRecipeProvider(HolderLookup.Provider registryLookup, RecipeOutput exporter) {
        return new RecipeProvider(registryLookup, exporter) {
            public void buildRecipes() {
                // Compacting
                compactToBase(Items.COAL, SarcousItems.COAL_LUMP);
                compactToBase(Items.RAW_IRON, SarcousItems.RAW_IRON_NUGGET);
                compactToBase(Items.LAPIS_LAZULI, SarcousItems.LAPIS_CHUNK);
                compactToBase(Items.REDSTONE, SarcousItems.REDSTONE_SPECK);
                compactToBase(Items.RAW_COPPER, SarcousItems.RAW_COPPER_NUGGET);
                compactToBase(Items.RAW_GOLD, SarcousItems.RAW_GOLD_NUGGET);
                compactToBase(SarcousItems.RAW_SARKITE, SarcousItems.RAW_SARKITE_NUGGET);

                // Tools
                shaped(RecipeCategory.TOOLS, SarcousItems.WRENCH)
                        .pattern(" nI")
                        .pattern(" rI")
                        .pattern("r  ")
                        .define('r', SarcousItems.RUBBER)
                        .define('n', Items.IRON_NUGGET)
                        .define('I', Items.IRON_INGOT)
                        .unlockedBy(
                                "obtain_iron_ingot",
                                has(Items.IRON_INGOT)
                        )
                        .save(exporter);

                shaped(RecipeCategory.TOOLS, SarcousItems.GEOLOCATOR)
                        .pattern(" d ")
                        .pattern("dsd")
                        .pattern(" d ")
                        .define('d', SarcousBlocks.DUSTSHALE.asItem())
                        .define('s', SarcousItems.SARKITE_INGOT)
                        .unlockedBy(
                                "has_sarkite",
                                has(SarcousItems.SARKITE_INGOT)
                        )
                        .save(exporter);

                shaped(RecipeCategory.TOOLS, SarcousItems.ROLLIE)
                        .pattern(" pl")
                        .pattern(" rp")
                        .pattern("g  ")
                        .define('p', Items.PAPER)
                        .define('g', Items.GUNPOWDER)
                        .define('r', Items.RED_DYE)
                        .define('l', SarcousItems.COAL_LUMP)
                        .unlockedBy(
                                "has_coal_lump",
                                has(SarcousItems.COAL_LUMP)
                        )
                        .save(exporter);

                shaped(RecipeCategory.TOOLS, SarcousItems.AMELIORATE)
                        .pattern("sc")
                        .pattern("rg")
                        .define('s', Items.SLIME_BALL)
                        .define('r', SarcousItems.RAW_SARKITE_NUGGET)
                        .define('g', Items.GUNPOWDER)
                        .define('c', ItemTags.COALS)
                        .unlockedBy(
                                "has_sarkite_nugget",
                                has(SarcousItems.RAW_SARKITE_NUGGET)
                        )
                        .save(exporter);

                shaped(RecipeCategory.TOOLS, SarcousItems.DEADBOLT)
                        .pattern(" i ")
                        .pattern("csc")
                        .pattern("drd")
                        .define('i', Items.IRON_INGOT)
                        .define('c', Items.COPPER_INGOT)
                        .define('r', SarcousItems.RUBBER)
                        .define('d', SarcousItems.SARKITE_NUGGET)
                        .define('s', SarcousItems.SARKITE_INGOT)
                        .unlockedBy(
                                "has_sarkite",
                                has(SarcousItems.SARKITE_INGOT)
                        )
                        .save(exporter);

                // Sarkite Recipes
                SimpleCookingRecipeBuilder.smelting(
                        Ingredient.of(SarcousItems.RAW_SARKITE),
                        RecipeCategory.MISC,
                        SarcousItems.SARKITE_INGOT,
                        0.1F,
                        200
                )
                        .unlockedBy(
                                "has_raw_sarkite",
                                has(SarcousItems.RAW_SARKITE)
                        )
                        .save(exporter, "smelt_from_raw_sarkite_to_sarkite_ingot");

                smeltingResultFromBase(SarcousItems.RAW_SARKITE_NUGGET, SarcousItems.SARKITE_NUGGET);

                shapeless(RecipeCategory.MISC, SarcousItems.SARKITE_INGOT, 9)
                        .requires(SarcousBlocks.SARKITE_BLOCK)
                        .unlockedBy(
                                "has_sarkite_block",
                                has(SarcousBlocks.SARKITE_BLOCK)
                        )
                        .save(exporter);

                shapeless(RecipeCategory.MISC, SarcousItems.RAW_SARKITE, 9)
                        .requires(SarcousBlocks.RAW_SARKITE_BLOCK)
                        .unlockedBy(
                                "has_raw_sarkite_block",
                                has(SarcousBlocks.RAW_SARKITE_BLOCK)
                        )
                        .save(exporter);

                compactToBase(SarcousBlocks.SARKITE_BLOCK.asItem(), SarcousItems.SARKITE_INGOT);
                compactToBase(SarcousBlocks.RAW_SARKITE_BLOCK.asItem(), SarcousItems.RAW_SARKITE);

                SimpleCookingRecipeBuilder.blasting(
                                Ingredient.of(Items.RESIN_CLUMP),
                                RecipeCategory.MISC,
                                SarcousItems.MELTED_RESIN,
                                0.1F,
                                200
                        )
                        .unlockedBy(
                                "has_resin_clump",
                                has(Items.RESIN_CLUMP)
                        )
                        .save(exporter, "blast_resin_clump_to_melted_resin");

                compactToBase(SarcousBlocks.RUBBER_BLOCK.asItem(), SarcousItems.RUBBER);
                compactToBase(SarcousItems.RUBBER, SarcousBlocks.RUBBER_BLOCK.asItem());

                shapeless(RecipeCategory.BUILDING_BLOCKS, SarcousItems.RUBBER, 9)
                        .requires(SarcousBlocks.RUBBER_BLOCK.asItem())
                        .unlockedBy(
                                "has_rubber_block",
                                has(SarcousBlocks.RUBBER_BLOCK)
                        )
                        .save(exporter);

                loadMachineRecipes(this, exporter);

                blockSets();
            }

            private void compactToBase(Item result, Item compactTarget) {
                shaped(RecipeCategory.MISC, result)
                        .pattern("xxx")
                        .pattern("xxx")
                        .pattern("xxx")
                        .define('x', compactTarget)
                        .unlockedBy(
                                "obtain_compact_" + pathOf(compactTarget),
                                has(compactTarget)
                        )
                        .save(exporter, "compacting_" + pathOf(compactTarget) + "_to_" + pathOf(result));
            }

            private void blockSets() {
                family(
                        SarcousBlocks.DUSTSHALE,
                        SarcousBlocks.DUSTSHALE_SLAB,
                        SarcousBlocks.DUSTSHALE_STAIRS,
                        SarcousBlocks.DUSTSHALE_WALL
                );

                family(
                        SarcousBlocks.DUSTSHALE_TILES,
                        SarcousBlocks.DUSTSHALE_TILE_SLAB,
                        SarcousBlocks.DUSTSHALE_TILE_STAIRS,
                        SarcousBlocks.DUSTSHALE_TILE_WALL
                );

                family(
                        SarcousBlocks.DUSTSHALE_BRICKS,
                        SarcousBlocks.DUSTSHALE_BRICK_SLAB,
                        SarcousBlocks.DUSTSHALE_BRICK_STAIRS,
                        SarcousBlocks.DUSTSHALE_BRICK_WALL
                );

                family(
                        SarcousBlocks.SCHIST,
                        SarcousBlocks.SCHIST_SLAB,
                        SarcousBlocks.SCHIST_STAIRS,
                        SarcousBlocks.SCHIST_WALL
                );

                family(
                        SarcousBlocks.SCHIST_TILES,
                        SarcousBlocks.SCHIST_TILE_SLAB,
                        SarcousBlocks.SCHIST_TILE_STAIRS,
                        SarcousBlocks.SCHIST_TILE_WALL
                );

                family(
                        SarcousBlocks.SCHIST_BRICKS,
                        SarcousBlocks.SCHIST_BRICK_SLAB,
                        SarcousBlocks.SCHIST_BRICK_STAIRS,
                        SarcousBlocks.SCHIST_BRICK_WALL
                );

                family(
                        SarcousBlocks.POLISHED_SCHIST,
                        SarcousBlocks.POLISHED_SCHIST_SLAB,
                        SarcousBlocks.POLISHED_SCHIST_STAIRS,
                        SarcousBlocks.POLISHED_SCHIST_WALL
                );

                family(
                        SarcousBlocks.SARKITE_BLOCK,
                        SarcousBlocks.SARKITE_SLAB,
                        SarcousBlocks.SARKITE_STAIRS,
                        SarcousBlocks.SARKITE_WALL
                );
            }

            private void family(Block base, Block slab, Block stairs, Block wall) {
                Ingredient key = Ingredient.of(base);

                String hasKey = "has_" + pathOf(base);

                slabBuilder(RecipeCategory.BUILDING_BLOCKS, slab, key)
                        .unlockedBy(hasKey, has(base))
                        .save(exporter, pathOf(slab));

                wallBuilder(RecipeCategory.BUILDING_BLOCKS, wall, key)
                        .unlockedBy(hasKey, has(base))
                        .save(exporter, pathOf(wall));

                stairBuilder(stairs, key)
                        .unlockedBy(hasKey, has(base))
                        .save(exporter, pathOf(stairs));
            }

            private String pathOf(ItemLike itemLike) {
                Item item = itemLike.asItem();
                return BuiltInRegistries.ITEM.getKey(item).getPath();
            }
        };
    }

    private static void loadMachineRecipes(RecipeProvider provider, RecipeOutput exporter) {
        provider.shaped(RecipeCategory.BUILDING_BLOCKS, SarcousBlocks.STOCKPILES.get(EnergyTier.COALBURNER))
                .pattern("crc")
                .pattern("/c/")
                .pattern("/i/")
                .define('c', Items.COPPER_INGOT)
                .define('/', SarcousItems.RUBBER)
                .define('r', Items.REPEATER)
                .define('i', Items.IRON_INGOT)
                .unlockedBy(
                        "has_rubber",
                        provider.has(SarcousItems.RUBBER)
                )
                .save(exporter);

        provider.shaped(RecipeCategory.BUILDING_BLOCKS, SarcousBlocks.HARVESTERS.get(EnergyTier.COALBURNER))
                .pattern("ici")
                .pattern("/p/")
                .pattern("i/i")
                .define('i', Items.IRON_INGOT)
                .define('p', Items.COMPARATOR)
                .define('/', SarcousItems.RUBBER)
                .define('c', Items.COPPER_INGOT)
                .unlockedBy(
                        "has_rubber",
                        provider.has(SarcousItems.RUBBER)
                )
                .save(exporter);

        provider.shaped(RecipeCategory.BUILDING_BLOCKS, SarcousBlocks.SHRIVELS.get(EnergyTier.COALBURNER))
                .pattern("i/i")
                .pattern("c/c")
                .pattern("p/p")
                .define('i', Items.IRON_INGOT)
                .define('p', Items.COMPARATOR)
                .define('/', SarcousItems.RUBBER)
                .define('c', Items.COPPER_INGOT)
                .unlockedBy(
                        "has_rubber",
                        provider.has(SarcousItems.RUBBER)
                )
                .save(exporter);

        provider.shaped(RecipeCategory.BUILDING_BLOCKS, SarcousBlocks.EXTRUDERS.get(EnergyTier.COALBURNER))
                .pattern("cic")
                .pattern("/f/")
                .pattern("iii")
                .define('i', Items.IRON_INGOT)
                .define('f', Items.FURNACE)
                .define('/', SarcousItems.RUBBER)
                .define('c', Items.COPPER_INGOT)
                .unlockedBy(
                        "has_rubber",
                        provider.has(SarcousItems.RUBBER)
                )
                .save(exporter);

        provider.shaped(RecipeCategory.BUILDING_BLOCKS, SarcousBlocks.GENERATORS.get(EnergyTier.COALBURNER))
                .pattern("/c/")
                .pattern("ifi")
                .pattern("c/c")
                .define('i', Items.IRON_INGOT)
                .define('f', Items.FURNACE)
                .define('/', SarcousItems.RUBBER)
                .define('c', Items.COPPER_INGOT)
                .unlockedBy(
                        "has_rubber",
                        provider.has(SarcousItems.RUBBER)
                )
                .save(exporter);

        provider.shaped(RecipeCategory.BUILDING_BLOCKS, SarcousBlocks.FANS.get(EnergyTier.COALBURNER))
                .pattern("///")
                .pattern("ici")
                .pattern("c/c")
                .define('i', Items.IRON_INGOT)
                .define('/', SarcousItems.RUBBER)
                .define('c', Items.COPPER_INGOT)
                .unlockedBy(
                        "has_rubber",
                        provider.has(SarcousItems.RUBBER)
                )
                .save(exporter);

        provider.shaped(RecipeCategory.BUILDING_BLOCKS, SarcousBlocks.PIPE, 2)
                .pattern("s ")
                .pattern("rc")
                .pattern("s ")
                .define('s', SarcousItems.SARKITE_INGOT)
                .define('r', SarcousItems.RUBBER)
                .define('c', Items.COPPER_INGOT)
                .unlockedBy(
                        "has_sarkite",
                        provider.has(SarcousItems.SARKITE_INGOT)
                )
                .save(exporter);

        provider.shaped(RecipeCategory.BUILDING_BLOCKS, SarcousBlocks.SPLITTER)
                .pattern("rsr")
                .pattern("sps")
                .pattern("rsr")
                .define('r', SarcousItems.RUBBER)
                .define('s', SarcousItems.SARKITE_INGOT)
                .define('p', SarcousBlocks.PIPE.asItem())
                .unlockedBy(
                        "has_sarkite",
                        provider.has(SarcousItems.SARKITE_INGOT)
                )
                .save(exporter);

        provider.shaped(RecipeCategory.BUILDING_BLOCKS, SarcousBlocks.BATTERY)
                .pattern("iri")
                .pattern("scs")
                .pattern("iri")
                .define('i', Items.IRON_INGOT)
                .define('r', SarcousItems.RUBBER)
                .define('s', SarcousItems.SARKITE_INGOT)
                .define('c', Items.COPPER_INGOT)
                .unlockedBy(
                        "has_sarkite",
                        provider.has(SarcousItems.SARKITE_INGOT)
                )
                .save(exporter);
    }

    public String getName() {
        return "Recipes";
    }
}
