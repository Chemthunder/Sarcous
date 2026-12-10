package xyz.chemthunder.sarcous.datagen.providers.server.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.WallBlock;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.tag.SarcousBlockTags;

import java.util.concurrent.CompletableFuture;

/**
 * @author Chemthunder
 */
public class SarcousBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public SarcousBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    protected void addTags(HolderLookup.Provider wrapperLookup) {
        this.valueLookupBuilder(SarcousBlockTags.DEPOSITS)
                .add(SarcousBlocks.SARKITE_DEPOSIT)
                .add(SarcousBlocks.COAL_DEPOSIT)
                .add(SarcousBlocks.IRON_DEPOSIT)
                .add(SarcousBlocks.GOLD_DEPOSIT)
                .add(SarcousBlocks.COPPER_DEPOSIT)
                .setReplace(false);

        this.valueLookupBuilder(SarcousBlockTags.OVERCLOCKABLE)
                .add(Blocks.HOPPER);

        this.valueLookupBuilder(SarcousBlockTags.PIPE_ACCESSORS)
                .add(SarcousBlocks.SPLITTER)
                .add(SarcousBlocks.BATTERY)
                .setReplace(false);

        for (Block block : SarcousBlocks.HARVESTERS.values()) {
            this.valueLookupBuilder(SarcousBlockTags.OVERCLOCKABLE)
                    .add(block)
                    .setReplace(false);
        }

        for (Block block : SarcousBlocks.FANS.values()) {
            this.valueLookupBuilder(SarcousBlockTags.OVERCLOCKABLE)
                    .add(block)
                    .setReplace(false);
        }

        for (Block block : SarcousBlocks.EXTRUDERS.values()) {
            this.valueLookupBuilder(SarcousBlockTags.OVERCLOCKABLE)
                    .add(block)
                    .setReplace(false);
        }

        for (Block block : SarcousBlocks.plugin.toRegister.stream().filter((block -> block != SarcousBlocks.SARKITE_DEPOSIT)).toList()) {
            this.valueLookupBuilder(BlockTags.NEEDS_IRON_TOOL)
                    .add(block)
                    .setReplace(false);

            this.valueLookupBuilder(BlockTags.MINEABLE_WITH_PICKAXE)
                    .add(block)
                    .setReplace(false);
        }

        for (Block block : SarcousBlocks.plugin.toRegister.stream().filter(block -> block instanceof WallBlock).toList()) {
            this.valueLookupBuilder(BlockTags.WALLS)
                    .add(block)
                    .setReplace(false);
        }

        for (Block block : SarcousBlocks.plugin.toRegister.stream().filter(block -> block instanceof SlabBlock).toList()) {
            this.valueLookupBuilder(BlockTags.SLABS)
                    .add(block)
                    .setReplace(false);
        }
    }
}
