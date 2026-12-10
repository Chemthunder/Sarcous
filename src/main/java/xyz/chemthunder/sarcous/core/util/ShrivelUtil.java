package xyz.chemthunder.sarcous.core.util;

import com.mojang.authlib.GameProfile;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;

import java.util.List;

/**
 * @author Chemthunder
 */
public abstract class ShrivelUtil {
    public static final Codec<GameProfile> GAME_PROFILE_CODEC = RecordCodecBuilder.create(codec -> codec.group(
            UUIDUtil.CODEC.fieldOf("id").forGetter(GameProfile::id),
            Codec.STRING.fieldOf("name").forGetter(GameProfile::name)
    ).apply(codec, GameProfile::new));

    public static final StreamCodec<ByteBuf, List<GameProfile>> GAME_PROFILE_LIST_STREAM_CODEC = ByteBufCodecs.fromCodec(GAME_PROFILE_CODEC.listOf());
}
