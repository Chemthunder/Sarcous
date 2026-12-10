package xyz.chemthunder.sarcous.core.index;

import com.mojang.authlib.GameProfile;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.Unit;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ResolvableProfile;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.util.ShrivelUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * @author Chemthunder
 */
public interface SarcousAttachmentTypes {
    // Block Entity
    AttachmentType<Integer> FUEL = register("fuel",
            builder -> builder
                    .persistent(Codec.INT)
                    .syncWith(ByteBufCodecs.INT, AttachmentSyncPredicate.all())
                    .copyOnDeath()
                    .initializer(() -> 0)
    );

    AttachmentType<ItemStack> STOCKPILE_FILTER = register("stockpile_filter",
            builder -> builder
                    .persistent(ItemStack.CODEC)
                    .syncWith(ItemStack.STREAM_CODEC, AttachmentSyncPredicate.all())
                    .copyOnDeath()
    );

    AttachmentType<Boolean> OVERCLOCKED = register("overclocked",
            builder -> builder
                    .persistent(Codec.BOOL)
                    .syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
    );

    AttachmentType<Integer> OVERCLOCKED_USAGES = register("overclocked_usages",
            builder -> builder
                    .persistent(Codec.INT)
                    .syncWith(ByteBufCodecs.INT, AttachmentSyncPredicate.all())
                    .initializer(() -> 400)
    );

    AttachmentType<List<GameProfile>> SHRIVEL_TRUST_DATA = register("shrivel_trust_data",
            builder -> builder
                    .persistent(ShrivelUtil.GAME_PROFILE_CODEC.listOf())
                    .syncWith(ShrivelUtil.GAME_PROFILE_LIST_STREAM_CODEC, AttachmentSyncPredicate.all())
                    .initializer(ArrayList::new)
                    .copyOnDeath()
    );

    AttachmentType<Boolean> LOCKED = register("locked",
            builder -> builder
                    .persistent(Codec.BOOL)
                    .syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
                    .copyOnDeath()
    );

    // Operator
    AttachmentType<Boolean> INFINITE_FUEL = register("infinite_fuel",
            builder -> builder
                    .persistent(Codec.BOOL)
                    .syncWith(ByteBufCodecs.BOOL, AttachmentSyncPredicate.all())
    );

    // Chunk
    AttachmentType<Double> POLLUTION_LEVEL = register("pollution_leve",
            builder -> builder
                    .persistent(Codec.DOUBLE)
                    .syncWith(ByteBufCodecs.DOUBLE, AttachmentSyncPredicate.all())
                    .copyOnDeath()
                    .initializer(() -> 0.0)
    );

    // World
    AttachmentType<List<BlockPos>> DEPOSITS = register("desposits",
            builder -> builder
                    .persistent(BlockPos.CODEC.listOf())
                    .syncWith(ByteBufCodecs.fromCodec(BlockPos.CODEC.listOf()), AttachmentSyncPredicate.all())
                    .copyOnDeath()
                    .initializer(ArrayList::new)
    );

    static void init() {}

    static <T> AttachmentType<T> register(String name, Consumer<AttachmentRegistry.Builder<T>> consumer) {
        return AttachmentRegistry.create(Sarcous.id(name), consumer);
    }
}
