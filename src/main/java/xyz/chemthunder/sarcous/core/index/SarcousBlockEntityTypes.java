package xyz.chemthunder.sarcous.core.index;

import net.acoyt.acornlib.api.registrants.BlockEntityTypeRegistrant;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.block.entity.*;

/**
 * @author Chemthunder
 */
public interface SarcousBlockEntityTypes {
    BlockEntityTypeRegistrant plugin = new BlockEntityTypeRegistrant(Sarcous.MOD_ID);

    // Machinery
    BlockEntityType<HarvesterBlockEntity> HARVESTER = plugin.register("harvester", FabricBlockEntityTypeBuilder.create(
            HarvesterBlockEntity::new
    ).addBlocks(SarcousBlocks.HARVESTERS.values()).build());

    BlockEntityType<StockpileBlockEntity> STOCKPILE = plugin.register("stockpile", FabricBlockEntityTypeBuilder.create(
            StockpileBlockEntity::new
    ).addBlocks(SarcousBlocks.STOCKPILES.values()).build());

    BlockEntityType<ExtruderBlockEntity> EXTRUDER = plugin.register("extruder", FabricBlockEntityTypeBuilder.create(
            ExtruderBlockEntity::new
    ).addBlocks(SarcousBlocks.EXTRUDERS.values()).build());

    BlockEntityType<ShrivelBlockEntity> SHRIVEL = plugin.register("shrivel", FabricBlockEntityTypeBuilder.create(
            ShrivelBlockEntity::new
    ).addBlocks(SarcousBlocks.SHRIVELS.values()).build());

    // Misc
    BlockEntityType<FanBlockEntity> FAN = plugin.register("fan", FabricBlockEntityTypeBuilder.create(
            FanBlockEntity::new
    ).addBlocks(SarcousBlocks.FANS.values()).build());

    BlockEntityType<GeneratorBlockEntity> GENERATOR = plugin.register("compressor", FabricBlockEntityTypeBuilder.create(
            GeneratorBlockEntity::new
    ).addBlocks(SarcousBlocks.GENERATORS.values()).build());

    BlockEntityType<PipeBlockEntity> PIPE = plugin.register("pipe", FabricBlockEntityTypeBuilder.create(
            PipeBlockEntity::new,
            SarcousBlocks.PIPE
    ));

    BlockEntityType<SplitterBlockEntity> SPLITTER = plugin.register("splitter", FabricBlockEntityTypeBuilder.create(
            SplitterBlockEntity::new,
            SarcousBlocks.SPLITTER
    ));

    BlockEntityType<BatteryBlockEntity> BATTERY = plugin.register("battery", FabricBlockEntityTypeBuilder.create(
            BatteryBlockEntity::new,
            SarcousBlocks.BATTERY
    ));

    static void init() {}

    @Environment(EnvType.CLIENT)
    static void clinit() {}
}
