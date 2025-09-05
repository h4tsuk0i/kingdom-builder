package ups.model;

import ups.util.TileConversion;

/**
 * Enum of all possible TileTypes
 * @author Felix
 */

public enum TileType {
    MOUNTAIN(0, false),
    WATER   (1, false),
    GRASS   (2, true),
    FLOWERS (3, true),
    FOREST  (4, true),
    DESERT  (5, true),
    CANYON  (6, true),
    TOWN    (7, false),
    CASTLE  (8, false);
    
    private final boolean constructible;
    private final int id;

    // Constructor
    TileType(int id, boolean constructible) {
        this.id = id;
        this.constructible = constructible;
    }

    // Get TileType ID
    public int getId() {
        return this.id;
    }

    /**
     * Method to identify whether TileType is a constructible type
     * @return boolean true if constructible, false (default)
     */
    public boolean isConstructible() {
        return constructible;
    }

    /**
     * Returns this Enum's TerrainCard Type
     * @return associated TerrainCard
     */
    public TerrainCard asTerrainCard() {
        if (this.isConstructible()) {return TileConversion.TileTypeToTerrainCard(this);}
        else {throw new UnsupportedOperationException("No Implemented associated TerrainCard for TileType");}
    }


    /**
     * Method to identify if tile x is a town
     * @return true if town and false as default
     */

    public boolean isTown() {
        return (this == TileType.TOWN);
    }
}

