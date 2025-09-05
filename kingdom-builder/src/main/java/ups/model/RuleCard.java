package ups.model;

import java.io.Serializable;

/**
 * Enum-Class for the Kingdom Builder Cards
 *
 */
public enum RuleCard implements Serializable {
    FISHER,
    MINER,
    TRADER,
    HERMIT,
    EXPLORER,
    KNIGHT,
    LORD,
    PEASANT,
    WORKER;

    public static RuleCard getRandom() {
        return values()[(int) (Math.random() * values().length)];
    }

}
