package xyz.chemthunder.sarcous.core.infrastructure;

import com.mojang.serialization.Codec;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.block.state.properties.EnumProperty;

/**
 * @author Chemthunder
 */
public enum EnergyTier implements StringRepresentable {
    COALBURNER("coalburning", "metallic"), // powered by inputting coal
    GEOTHERMIC("geothermic", "sarkite"), // powered by generators
    BILEFUEL("bilefueled", "fleshful"); // powered by bile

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

    public double multiplyDouble(double input) {
        switch (this) {
            case COALBURNER -> {
                return input * 1;
            }
            case GEOTHERMIC -> {
                return input * 1.33;
            }
            case BILEFUEL -> {
                return input * 2;
            }
        }
        return input;
    }

    public static double multiplyDouble(EnergyTier tier, double input) {
        switch (tier) {
            case COALBURNER -> {
                return input * 1;
            }
            case GEOTHERMIC -> {
                return input * 1.33;
            }
            case BILEFUEL -> {
                return input * 2;
            }
        }
        return input;
    }

    public int multiplyInt(int input) {
        switch (this) {
            case COALBURNER -> {
                return input;
            }
            case GEOTHERMIC -> {
                return input * 2;
            }
            case BILEFUEL -> {
                return input * 3;
            }
        }
        return input;
    }

    public int inSeconds() {
        return switch (this) {
            case COALBURNER -> 50;
            case GEOTHERMIC -> 25;
            case BILEFUEL -> 10;
        };
    }
}
