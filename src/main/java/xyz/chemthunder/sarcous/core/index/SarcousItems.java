package xyz.chemthunder.sarcous.core.index;

import net.acoyt.acornlib.api.registrants.ItemRegistrant;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import xyz.chemthunder.sarcous.core.Sarcous;
import xyz.chemthunder.sarcous.core.item.AmeliorateItem;
import xyz.chemthunder.sarcous.core.item.CollectorsCarverItem;
import xyz.chemthunder.sarcous.core.item.GeolocatorItem;
import xyz.chemthunder.sarcous.core.item.RollieItem;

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

    Item COLLECTORS_CARVER = plugin.register("collectors_carver", CollectorsCarverItem::new, new Item.Properties()
            .stacksTo(1)
            .attributes(CollectorsCarverItem.attributes())
    );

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

    static void init() {}
}
