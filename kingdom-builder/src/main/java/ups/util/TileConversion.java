package ups.util;

import javafx.scene.paint.Color;
import ups.model.TerrainCard;
import ups.model.TileType;

import java.util.Map;
import java.util.stream.Collectors;

/**
 * Class used to convert TileTypes
 * @author Felix, Jacqueline
 */

public class TileConversion {

    private static final Map<TileType, Color> ColorMap = Map.of(
            TileType.MOUNTAIN, Color.GREY,
            TileType.WATER, Color.NAVY,
            TileType.GRASS, Color.rgb(150,180,131),
            TileType.FLOWERS, Color.rgb(195,162,140),
            TileType.FOREST, Color.rgb(92,43,13),
            TileType.DESERT, Color.rgb(43,58,55),
            TileType.CANYON, Color.rgb(70,121,186),
            TileType.TOWN, Color.GOLD,
            TileType.CASTLE, Color.INDIANRED
    );

    private static final Map<TileType, TerrainCard> TypeToCardMapper = Map.of(
            TileType.GRASS, TerrainCard.GRASS,
            TileType.FLOWERS, TerrainCard.FLOWERS,
            TileType.FOREST, TerrainCard.FOREST,
            TileType.DESERT, TerrainCard.DESERT,
            TileType.CANYON, TerrainCard.CANYON
    );

    public static TileType TerrainCardToTileType(TerrainCard terrainCard) {
        Map<TerrainCard, TileType> swapped = TypeToCardMapper.entrySet().stream().collect(Collectors.toMap(Map.Entry::getValue, Map.Entry::getKey));
        return swapped.get(terrainCard);
    }


    public static TerrainCard TileTypeToTerrainCard(TileType tileType) {
        return TypeToCardMapper.get(tileType);
    }


    public static Color TileTypeToColor(TileType tileType) {
        return ColorMap.get(tileType);
    }

    /**
     * Method to identify the TileType of an ID x (x = see below)
     * 0 = Mountain, 1 = Water, 2 = Grass, 3 = Flowers, 4 = Forest, 5 = Desert
     * 6 = Canyon, 7 = Town, 8 = Castle
     * @param id
     * @return type
     */
    public static TileType getTileTypeFromId(int id) {
        for (TileType type : TileType.values()) {
            if (type.getId() == id) {
                return type;
            }
        }
        return null;
    }


}
