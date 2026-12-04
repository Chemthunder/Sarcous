package xyz.chemthunder.sarcous.core.index;

import net.acoyt.acornlib.api.registrants.BlockEntityTypeRegistrant;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.world.level.block.entity.BlockEntityType;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.block.entity.FanBlockEntity;
import xyz.chemthunder.sarcous.core.block.entity.HarvesterBlockEntity;
import xyz.chemthunder.sarcous.core.block.entity.StockpileBlockEntity;

/**
 * @author Chemthunder
 */
public interface SarcousBlockEntityTypes {
    BlockEntityTypeRegistrant plugin = new BlockEntityTypeRegistrant(Sarcous.MOD_ID);

    BlockEntityType<HarvesterBlockEntity> HARVESTER = plugin.register("harvester", FabricBlockEntityTypeBuilder.create(
            HarvesterBlockEntity::new
    ).addBlocks(SarcousBlocks.HARVESTERS.values()).build());

    BlockEntityType<StockpileBlockEntity> STOCKPILE = plugin.register("stockpile", FabricBlockEntityTypeBuilder.create(
            StockpileBlockEntity::new
    ).addBlocks(SarcousBlocks.STOCKPILES.values()).build());

    BlockEntityType<FanBlockEntity> FAN = plugin.register("fan", FabricBlockEntityTypeBuilder.create(
            FanBlockEntity::new
    ).addBlocks(SarcousBlocks.FANS.values()).build());

    static void init() {}

    @Environment(EnvType.CLIENT)
    static void clinit() {}
}
