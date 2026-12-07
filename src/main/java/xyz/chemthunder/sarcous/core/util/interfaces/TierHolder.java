package xyz.chemthunder.sarcous.core.util.interfaces;

import xyz.chemthunder.sarcous.core.util.EnergyTier;

/**
 * @author Chemthunder
 * <p>Exclusively used for <code>Supplier</code> creation for the Butterfly-API driven <code>CreativeModeTab</code>.</p>
 * <p>Implement in all machine-based blocks.</p>
 */
public interface TierHolder {
    EnergyTier tier();
}
