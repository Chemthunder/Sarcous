package xyz.chemthunder.sarcous.core.index;

import net.acoyt.acornlib.api.registrants.ParticleTypeRegistrant;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.client.particle.FlameParticle;
import net.minecraft.core.particles.SimpleParticleType;
import xyz.chemthunder.sarcous.core.Sarcous;

/**
 * @author Chemthunder
 */
public interface SarcousParticleTypes {
    ParticleTypeRegistrant plugin = new ParticleTypeRegistrant(Sarcous.MOD_ID);

    SimpleParticleType SARKITE_FLAME = plugin.register("sarkite_flame", FabricParticleTypes.simple(true));

    static void init() {}

    @Environment(EnvType.CLIENT)
    static void clinit() {
        ParticleFactoryRegistry.getInstance().register(SARKITE_FLAME, FlameParticle.Provider::new);
    }
}
