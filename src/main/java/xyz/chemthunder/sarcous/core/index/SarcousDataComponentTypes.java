package xyz.chemthunder.sarcous.core.index;

import com.mojang.authlib.GameProfile;
import com.mojang.serialization.Codec;
import net.acoyt.acornlib.api.registrants.DataComponentTypeRegistrant;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.util.ShrivelUtil;

import java.util.List;

/**
 * @author Chemthunder
 */
public interface SarcousDataComponentTypes {
    DataComponentTypeRegistrant plugin = new DataComponentTypeRegistrant(Sarcous.MOD_ID);

    DataComponentType<Integer> BLACKNESS = plugin.register("blackness", Codec.INT, ByteBufCodecs.INT);

    DataComponentType<Integer> COOK_LEVEL = plugin.register("cook_level", Codec.INT, ByteBufCodecs.INT);

    DataComponentType<List<GameProfile>> SAVED_TARGETS = plugin.register("saved_targets", ShrivelUtil.GAME_PROFILE_CODEC.listOf(), ShrivelUtil.GAME_PROFILE_LIST_STREAM_CODEC);

    DataComponentType<List<BlockPos>> DEADBOLTS = plugin.register("deadbolts", BlockPos.CODEC.listOf(), ByteBufCodecs.fromCodec(BlockPos.CODEC.listOf()));

    static void init() {}
}
