package ups.model;
import ups.util.TileConversion;

import java.io.Serializable;

/**
 * Class for the TerrainCard enums
 * @author Felix
 */
public enum TerrainCard implements Serializable {

    GRASS(),
    CANYON(),
    DESERT(),
    FLOWERS(),
    FOREST();

    /**
     * Method to get the TileType
     * @return the TileType
     */
    public TileType getAssociatedTileType() {
        return TileConversion.TerrainCardToTileType(this);
        }
}
