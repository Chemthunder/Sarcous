package xyz.chemthunder.sarcous.core.index;

import net.acoyt.acornlib.api.registrants.ItemRegistrant;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.item.*;

/**
 * @author Chemthunder
 */
public interface SarcousItems {
    ItemRegistrant plugin = new ItemRegistrant(Sarcous.MOD_ID);

    Item RAW_SARKITE = plugin.register("raw_sarkite", Item::new, new Item.Properties()
            .fireResistant()
    );

    Item RAW_SARKITE_NUGGET = plugin.register("raw_sarkite_nugget", Item::new, new Item.Properties()
            .fireResistant()
    );

    Item SARKITE_INGOT = plugin.register("sarkite_ingot", Item::new, new Item.Properties()
            .fireResistant()
    );

    Item SARKITE_NUGGET = plugin.register("sarkite_nugget", Item::new, new Item.Properties()
            .fireResistant()
    );

    Item COAL_LUMP = plugin.register("coal_lump", Item::new, new Item.Properties());

    Item LAPIS_CHUNK = plugin.register("lapis_chunk", Item::new, new Item.Properties());

    Item RAW_COPPER_NUGGET = plugin.register("raw_copper_nugget", Item::new, new Item.Properties());

    Item RAW_GOLD_NUGGET = plugin.register("raw_gold_nugget", Item::new, new Item.Properties());

    Item RAW_IRON_NUGGET = plugin.register("raw_iron_nugget", Item::new, new Item.Properties());

    Item REDSTONE_SPECK = plugin.register("redstone_speck", Item::new, new Item.Properties());

//    Item COLLECTORS_CARVER = plugin.register("collectors_carver", CollectorsCarverItem::new, new Item.Properties()
//            .stacksTo(1)
//            .attributes(CollectorsCarverItem.attributes())
//    );

    Item AMELIORATE = plugin.register("ameliorate", AmeliorateItem::new, new Item.Properties()
            .stacksTo(16)
    );

    Item ROLLIE = plugin.register("rollie", RollieItem::new, new Item.Properties()
            .stacksTo(16)
    );

    Item ASHTRAY = plugin.register("ashtray", (properties -> new BlockItem(SarcousBlocks.ASHTRAY, properties)), new Item.Properties()
            .stacksTo(16)
    );

    Item GEOLOCATOR = plugin.register("geolocator", GeolocatorItem::new, new Item.Properties()
            .stacksTo(1)
            .fireResistant()
    );

    Item WRENCH = plugin.register("wrench", WrenchItem::new, new Item.Properties()
            .stacksTo(1)
    );

    Item OPERATOR_WRENCH = plugin.register("operator_wrench", OperatorWrenchItem::new, new Item.Properties()
            .stacksTo(1)
            .rarity(Rarity.EPIC)
    );

    Item DEADBOLT = plugin.register("deadbolt", DeadboltItem::new, new Item.Properties()
            .stacksTo(1)
    );

    Item MELTED_RESIN = plugin.register("melted_resin", Item::new, new Item.Properties()
    );

    Item RUBBER = plugin.register("rubber", Item::new, new Item.Properties()
    );

    static void init() {}
}
