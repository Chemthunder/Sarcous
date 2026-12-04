package xyz.chemthunder.sarcous.core.util.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

import java.util.List;

/**
 * @author Chemthunder
 */
public record HarvestOutput(Block block, List<Item> output, SoundEvent sound) {
    public static final Codec<HarvestOutput> CODEC = RecordCodecBuilder.create(codec -> codec.group(
            BuiltInRegistries.BLOCK.byNameCodec().fieldOf("block").forGetter(HarvestOutput::block),
            BuiltInRegistries.ITEM.byNameCodec().listOf().fieldOf("output").forGetter(HarvestOutput::output),
            SoundEvent.DIRECT_CODEC.fieldOf("sound").forGetter(HarvestOutput::sound)
    ).apply(codec, HarvestOutput::new));
}
