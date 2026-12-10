package xyz.chemthunder.sarcous.datagen.providers.server.tag;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.tag.SarcousItemTags;

import java.util.concurrent.CompletableFuture;

/**
 * @author Chemthunder
 */
public class SarcousItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public SarcousItemTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    protected void addTags(HolderLookup.Provider registries) {
        this.valueLookupBuilder(SarcousItemTags.GEOTHERMIC_SOURCES)
                .add(Items.LAVA_BUCKET)
                .setReplace(false);

        this.valueLookupBuilder(SarcousItemTags.DATA_HOLDERS)
                .add(Items.NAME_TAG)
                .setReplace(false);

        this.builder(TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("connectiblechains", "caternary_items")))
                .addOptional(ResourceKey.create(Registries.ITEM, SarcousBlocks.plugin.getId(SarcousBlocks.SARKITE_CHAIN)))
                .setReplace(false);
    }
}
