package xyz.chemthunder.sarcous.core.index.tag;

import net.acoyt.acornlib.api.builder.TagBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;
import xyz.chemthunder.sarcous.core.Sarcous;

/**
 * @author Chemthunder
 */
public interface SarcousBlockTags {
    TagBuilder<Block> tag = new TagBuilder<>(Sarcous.MOD_ID, Registries.BLOCK);

    TagKey<Block> DEPOSITS = tag.register("deposits");
    TagKey<Block> OVERCLOCKABLE = tag.register("overclockable");
    TagKey<Block> PIPE_ACCESSORS = tag.register("pipe_accessors");
}
