package xyz.chemthunder.sarcous.core.cca;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import org.ladysnake.cca.api.v3.entity.EntityComponentFactoryRegistry;
import org.ladysnake.cca.api.v3.entity.EntityComponentInitializer;
import xyz.chemthunder.sarcous.core.cca.entity.ExhaleComponent;
import xyz.chemthunder.sarcous.core.cca.entity.ItemDriftComponent;

/**
 * @author Chemthunder
 */
public class SarcousCCA implements EntityComponentInitializer {
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerFor(LivingEntity.class, ExhaleComponent.KEY, ExhaleComponent::new);

        registry.registerFor(ItemEntity.class, ItemDriftComponent.KEY, ItemDriftComponent::new);
    }
}
