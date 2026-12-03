package xyz.chemthunder.sarcous.datagen.providers.client;

import net.acoyt.acornlib.data.provider.resources.AcornParticleGen;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.index.SarcousParticleTypes;

/**
 * @author Chemthunder
 */
public class SarcousParticleProvider extends AcornParticleGen {
    public SarcousParticleProvider(FabricDataOutput output) {
        super(output);
    }

    public void generate(ParticleDataConsumer consumer) {
        consumer.accept(SarcousParticleTypes.SARKITE_FLAME, Sarcous.id("sarkite_flame"));
    }
}
