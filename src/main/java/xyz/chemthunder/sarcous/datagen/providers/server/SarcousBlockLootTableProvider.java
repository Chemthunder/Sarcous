package xyz.chemthunder.sarcous.datagen.providers.server;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.block.Block;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * @author Chemthunder
 */
public class SarcousBlockLootTableProvider extends FabricBlockLootTableProvider {
    public static final List<Block> UNDROPPABLE = List.of(
            SarcousBlocks.SARKITE_WALL_TORCH,
            SarcousBlocks.SARKITE_DEPOSIT
    );

    public SarcousBlockLootTableProvider(FabricDataOutput dataOutput, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(dataOutput, registryLookup);
    }

    public void generate() {
        for (Block block : SarcousBlocks.plugin.toRegister.stream().filter(block -> !UNDROPPABLE.contains(block)).toList()) {
            dropSelf(block);
        }
    }
}
