package xyz.chemthunder.sarcous.core.util;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.state.properties.EnumProperty;

/**
 * @author Chemthunder
 */
public enum EnergyTier implements StringRepresentable {
    COALBURNER("coalburning", "metallic"), // powered by inputting coal
    GEOTHERMIC("geothermic", "sarkite"), // powered by generators
    BILEFUEL("bilefueled", "fleshful"),
    ENERGON("energon", "solar"); // powered by bile

    private final String id;
    private final String alternative;

    public static final Codec<EnergyTier> CODEC = StringRepresentable.fromEnum(EnergyTier::values);

    public static final EnumProperty<EnergyTier> PROPERTY = EnumProperty.create(
            "energy_tier",
            EnergyTier.class
    );

    EnergyTier(String id, String alternative) {
        this.id = id;
        this.alternative = alternative;
    }

    public String getSerializedName() {
        return this.id;
    }

    public String getAlternative() {
        return this.alternative;
    }
}
