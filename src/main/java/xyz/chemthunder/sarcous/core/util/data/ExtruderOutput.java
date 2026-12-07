package xyz.chemthunder.sarcous.core.util.data;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/**
 * @author Chemthunder
 */
public record ExtruderOutput(int passes, Item input, ItemStack output) {
    public static final int DEFAULT_PASSES = 3;

    public static final Codec<ExtruderOutput> CODEC = RecordCodecBuilder.create(codec -> codec.group(
            Codec.INT.optionalFieldOf("passes", DEFAULT_PASSES).forGetter(ExtruderOutput::passes),
            BuiltInRegistries.ITEM.byNameCodec().fieldOf("input").forGetter(ExtruderOutput::input),
            ItemStack.CODEC.fieldOf("output").forGetter(ExtruderOutput::output)
    ).apply(codec, ExtruderOutput::new));
}
