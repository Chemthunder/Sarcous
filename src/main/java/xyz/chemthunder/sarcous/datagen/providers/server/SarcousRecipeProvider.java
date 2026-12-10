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

                shapeless(RecipeCategory.BUILDING_BLOCKS, SarcousItems.RUBBER, 9)
                        .requires(SarcousBlocks.RUBBER_BLOCK.asItem())
                        .unlockedBy(
                                "has_rubber_block",
                                has(SarcousBlocks.RUBBER_BLOCK)
                        )
                        .save(exporter);

                loadMachineRecipes(this, exporter);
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
    }

    public String getName() {
        return "Recipes";
    }
}
