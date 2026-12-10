package xyz.chemthunder.sarcous.core.index.data;

import net.acoyt.acornlib.api.builder.KeyedBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import xyz.chemthunder.sarcous.core.Sarcous;

/**
 * @author Chemthunder
 */
public interface SarcousDamageTypes {
    KeyedBuilder<DamageType> key = new KeyedBuilder<>(Sarcous.MOD_ID, Registries.DAMAGE_TYPE);

    ResourceKey<DamageType> SHRIVELS = key.register("shrivels", new DamageType("shrivels", 0.0F));
}
