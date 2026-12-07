package xyz.chemthunder.sarcous.datagen.providers.server;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricAdvancementProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.criterion.InventoryChangeTrigger;
import net.minecraft.advancements.criterion.PlayerTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.index.SarcousBlocks;
import xyz.chemthunder.sarcous.core.index.SarcousDataComponentTypes;
import xyz.chemthunder.sarcous.core.index.SarcousItems;
import xyz.chemthunder.sarcous.core.index.SarcousPlayerTriggers;
import xyz.chemthunder.sarcous.core.item.RollieItem;
import xyz.chemthunder.sarcous.core.util.EnergyTier;
import xyz.chemthunder.sarcous.core.util.interfaces.TierHolder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * @author Chemthunder
 */
public class SarcousAdvancementProvider extends FabricAdvancementProvider {
    public static final Supplier<ItemLike[]> ALL_COALBURNING = () -> {
        List<ItemLike> returns = new ArrayList<>();

        for (Block block : SarcousBlocks.plugin.toRegister) {
            if (block instanceof TierHolder holder && holder.tier() == EnergyTier.COALBURNER) {
                returns.add(block);
            }
        }

        return returns.toArray(new ItemLike[0]);
    };

    public SarcousAdvancementProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> registryLookup) {
        super(output, registryLookup);
    }

    public void generateAdvancement(HolderLookup.Provider registryLookup, Consumer<AdvancementHolder> consumer) {
        AdvancementHolder root = Advancement.Builder.advancement()
                .display(
                        SarcousBlocks.HARVESTERS.get(EnergyTier.COALBURNER).asItem(),
                        Component.literal("Sarcous"),
                        Component.literal("Tech Must Progress"),
                        Sarcous.id("gui/advancements/backgrounds/sarcous"),
                        AdvancementType.TASK,
                        false,
                        false,
                        false
                )
                .addCriterion("e", PlayerTrigger.TriggerInstance.tick().trigger().createCriterion(PlayerTrigger.TriggerInstance.tick().triggerInstance()))
                .requirements(AdvancementRequirements.allOf(Collections.singleton("e")))
                .build(Sarcous.id("root"));

        consumer.accept(root);

        ItemStack burntRollie = new ItemStack(SarcousItems.ROLLIE);

        burntRollie.set(SarcousDataComponentTypes.BLACKNESS, RollieItem.MAX_TIME);

        AdvancementHolder fullSmoke = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        burntRollie,
                        Component.literal("Just to Take the Edge Off"),
                        Component.literal("Inhale enough smoke from a Rollie for it to fully blacken."),
                        Sarcous.id("gui/advancements/backgrounds/sarcous"),
                        AdvancementType.GOAL,
                        true,
                        true,
                        true
                )
                .addCriterion("e", SarcousPlayerTriggers.FULL_SMOKE.createCriterion(PlayerTrigger.TriggerInstance.tick().triggerInstance()))
                .requirements(AdvancementRequirements.allOf(Collections.singleton("e")))
                .build(Sarcous.id("full_smoke"));

        consumer.accept(fullSmoke);

        AdvancementHolder geolocatorPing = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        SarcousItems.GEOLOCATOR,
                        Component.literal("Mole Behavior"),
                        Component.literal("Use a Geolocator to sniff out the location of a nearby deposit."),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion("e", SarcousPlayerTriggers.PING.createCriterion(PlayerTrigger.TriggerInstance.tick().triggerInstance()))
                .requirements(AdvancementRequirements.allOf(Collections.singleton("e")))
                .build(Sarcous.id("geolocator_ping"));

        consumer.accept(geolocatorPing);

        AdvancementHolder naughty = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        SarcousItems.COAL_LUMP,
                        Component.literal("Naughty..."),
                        Component.literal("Next time, try being nicer to villagers."),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion(
                        "e",
                        InventoryChangeTrigger.TriggerInstance.hasItems(SarcousItems.COAL_LUMP)
                                .trigger()
                                .createCriterion(InventoryChangeTrigger.TriggerInstance.hasItems(SarcousItems.COAL_LUMP).triggerInstance())
                )
                .requirements(AdvancementRequirements.allOf(Collections.singleton("e")))
                .build(Sarcous.id("naughty"));

        consumer.accept(naughty);

        AdvancementHolder aMansBestFriend = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        SarcousItems.WRENCH,
                        Component.literal("A Man's Best Friend"),
                        Component.literal("Obtain a Wrench."),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion(
                        "e",
                        InventoryChangeTrigger.TriggerInstance.hasItems(SarcousItems.WRENCH)
                                .trigger()
                                .createCriterion(InventoryChangeTrigger.TriggerInstance.hasItems(SarcousItems.WRENCH).triggerInstance())
                )
                .requirements(AdvancementRequirements.allOf(Collections.singleton("e")))
                .build(Sarcous.id("a_mans_best_friend"));

        consumer.accept(aMansBestFriend);

        AdvancementHolder coalburning = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        SarcousBlocks.STOCKPILES.get(EnergyTier.COALBURNER).asItem(),
                        Component.literal("Full Steam Ahead"),
                        Component.literal("Obtain a Coalburning machine."),
                        null,
                        AdvancementType.TASK,
                        true,
                        true,
                        false
                )
                .addCriterion(
                        "e",
                        InventoryChangeTrigger.TriggerInstance.hasItems(ALL_COALBURNING.get())
                                .trigger()
                                .createCriterion(InventoryChangeTrigger.TriggerInstance.hasItems(ALL_COALBURNING.get()).triggerInstance())
                )
                .requirements(AdvancementRequirements.allOf(Collections.singleton("e")))
                .build(Sarcous.id("coalburning_machinery"));

        consumer.accept(coalburning);

        AdvancementHolder pollutedChunk = Advancement.Builder.advancement()
                .parent(coalburning)
                .display(
                        SarcousBlocks.COAL_DEPOSIT.asItem(),
                        Component.literal("Climate Change Isn't Real Bro"),
                        Component.literal("Stand in a chunk with a pollution level equal to or higher than 20."),
                        null,
                        AdvancementType.GOAL,
                        true,
                        true,
                        false
                )
                .addCriterion("e", SarcousPlayerTriggers.POLLUTED_CHUNK.createCriterion(PlayerTrigger.TriggerInstance.tick().triggerInstance()))
                .requirements(AdvancementRequirements.allOf(Collections.singleton("e")))
                .build(Sarcous.id("polluted_chunk"));

        consumer.accept(pollutedChunk);
    }
}

// BILEFUEL ADVANCEMENT NAME - An Affront to God