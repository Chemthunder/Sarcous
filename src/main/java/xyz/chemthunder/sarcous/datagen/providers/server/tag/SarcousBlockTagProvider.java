package xyz.chemthunder.sarcous.datagen.providers.server.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.tag.SarcousBlockTags;

import java.util.concurrent.CompletableFuture;

/**
 * @author Chemthunder
 */
public class SarcousBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public SarcousBlockTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    protected void addTags(HolderLookup.Provider wrapperLookup) {
        this.valueLookupBuilder(SarcousBlockTags.DEPOSITS)
                .add(SarcousBlocks.SARKITE_DEPOSIT)
                .setReplace(false);
    }
}
