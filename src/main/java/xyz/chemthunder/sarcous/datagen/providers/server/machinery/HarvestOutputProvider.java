package xyz.chemthunder.sarcous.datagen.providers.server.machinery;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricCodecDataProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import xyz.chemthunder.sarcous.core.util.data.HarvestOutput;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.SarcousItems;
import xyz.chemthunder.sarcous.core.util.collection.HarvestCollector;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;

/**
 * @author Chemthunder
 */
@SuppressWarnings("SameParameterValue")
public class HarvestOutputProvider extends FabricCodecDataProvider<HarvestOutput> {
    public HarvestOutputProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(dataOutput, registriesFuture, PackOutput.Target.DATA_PACK, HarvestCollector.path, HarvestOutput.CODEC);
    }

    protected void configure(BiConsumer<Identifier, HarvestOutput> provider, HolderLookup.Provider lookup) {
        define(
                provider,
                SarcousBlocks.SARKITE_DEPOSIT,
                List.of(
                        SarcousBlocks.DUSTSHALE.asItem(),
                        SarcousBlocks.DUSTSHALE.asItem(),
                        SarcousBlocks.DUSTSHALE.asItem(),
                        SarcousBlocks.DUSTSHALE.asItem(),
                        SarcousItems.RAW_SARKITE_NUGGET,
                        SarcousItems.RAW_SARKITE_NUGGET,
                        SarcousItems.RAW_SARKITE_NUGGET,
                        SarcousItems.RAW_SARKITE,
                        Items.RESIN_CLUMP,
                        Items.RESIN_CLUMP
                ),
                SoundEvents.NETHER_GOLD_ORE_BREAK
        );

        define(
                provider,
                SarcousBlocks.IRON_DEPOSIT,
                List.of(
                        SarcousBlocks.SCHIST.asItem(),
                        SarcousBlocks.SCHIST.asItem(),
                        SarcousBlocks.SCHIST.asItem(),
                        SarcousBlocks.SCHIST.asItem(),
                        SarcousItems.RAW_IRON_NUGGET,
                        SarcousItems.RAW_IRON_NUGGET,
                        SarcousItems.RAW_IRON_NUGGET,
                        Items.RAW_IRON,
                        SarcousItems.REDSTONE_SPECK,
                        SarcousItems.REDSTONE_SPECK
                ),
                SoundEvents.IRON_BREAK
        );

        define(
                provider,
                SarcousBlocks.GOLD_DEPOSIT,
                List.of(
                        Blocks.DIORITE.asItem(),
                        Blocks.DIORITE.asItem(),
                        Blocks.DIORITE.asItem(),
                        Blocks.DIORITE.asItem(),
                        SarcousItems.RAW_GOLD_NUGGET,
                        SarcousItems.RAW_GOLD_NUGGET,
                        SarcousItems.RAW_GOLD_NUGGET,
                        Items.RAW_GOLD,
                        SarcousItems.LAPIS_CHUNK,
                        SarcousItems.LAPIS_CHUNK
                ),
                SoundEvents.NETHER_ORE_BREAK
        );


        define(
                provider,
                SarcousBlocks.COPPER_DEPOSIT,
                List.of(
                        Blocks.ANDESITE.asItem(),
                        Blocks.ANDESITE.asItem(),
                        Blocks.ANDESITE.asItem(),
                        Blocks.ANDESITE.asItem(),
                        SarcousItems.RAW_COPPER_NUGGET,
                        SarcousItems.RAW_COPPER_NUGGET,
                        SarcousItems.RAW_COPPER_NUGGET,
                        Items.RAW_COPPER,
                        Items.CLAY_BALL,
                        Items.CLAY_BALL
                ),
                SoundEvents.STONE_BREAK
        );

        define(
                provider,
                SarcousBlocks.COAL_DEPOSIT,
                List.of(
                        Blocks.GRANITE.asItem(),
                        Blocks.GRANITE.asItem(),
                        Blocks.GRANITE.asItem(),
                        Blocks.GRANITE.asItem(),
                        SarcousItems.COAL_LUMP,
                        SarcousItems.COAL_LUMP,
                        SarcousItems.COAL_LUMP,
                        Items.COAL
                ),
                SoundEvents.STONE_BREAK
        );
    }

    private static void define(BiConsumer<Identifier, HarvestOutput> provider, Block block, List<Item> output, SoundEvent event) {
        provider.accept(
                Sarcous.id(BuiltInRegistries.BLOCK.getKey(block).getPath().toLowerCase()),
                new HarvestOutput(
                        block,
                        output,
                        event
                )
        );
    }

    private static void define(BiConsumer<Identifier, HarvestOutput> provider, Block block, Item item, SoundEvent event) {
        define(provider, block, Collections.singletonList(item), event);
    }

    public String getName() {
        return "Drill Outputs";
    }
}
