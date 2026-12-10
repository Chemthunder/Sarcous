package xyz.chemthunder.sarcous.core.util.block;

import net.acoyt.acornlib.api.registrants.BlockRegistrant;
import net.acoyt.acornlib.api.util.MiscUtils;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.jetbrains.annotations.NotNull;
import xyz.chemthunder.sarcous.core.util.EnergyTier;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.function.BiFunction;
import java.util.function.Consumer;

/**
 * @author Chemthunder
 */
@Deprecated(forRemoval = true)
@SuppressWarnings("unused")
public abstract class MachineBlockFamily implements Iterable<Block> {
    public final Map<EnergyTier, Block> referenceMap = new HashMap<>();

    public final Identifier modPathing;

    public MachineBlockFamily(Identifier pathing, BiFunction<EnergyTier, BlockBehaviour.Properties, Block> createMachineFn) {
        this.modPathing = pathing;

        for (EnergyTier tier : EnergyTier.values()) {
            this.referenceMap.put(tier, createMachineFn.apply(tier, BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
        }
    }

    @NotNull
    public Iterator<Block> iterator() {
        return this.referenceMap.values().iterator();
    }

    public void blocks(Consumer<Block> blockConsumer) {
        this.referenceMap.values().forEach(blockConsumer);
    }

    public void registerAll() {
        BlockRegistrant plugin = new BlockRegistrant(this.modPathing.getNamespace());

        for (EnergyTier tier : this.referenceMap.keySet()) {
            Block block = this.referenceMap.get(tier);

            if (block != null) {
                Identifier blockId = plugin.getId(block);

                plugin.register(tier.getSerializedName() + "_" + blockId.getPath(), block);
            }
        }
    }

    public void translateAll(FabricLanguageProvider.TranslationBuilder translationBuilder) {
        for (Block block : this.referenceMap.values()) {
            translationBuilder.add(block, MiscUtils.formatString(BuiltInRegistries.BLOCK.getKey(block).getPath()));
        }
    }
}