package ups.controller;

import ups.model.FieldTileConstructible;
import ups.model.GameModel;
import ups.model.TileType;

/**
 * Controller for the LocationTiles
 * @author Lucas
 */

public class LocationTilesController {


    private final GameModel model;
    private final GameController controller;

    /**
     * Constructor of the LocationTilesController
     * @param model the game model
     * @param controller the game controller
     */

    public LocationTilesController(GameModel model, GameController controller) {
        this.model = model;
        this.controller = controller;
    }


    /**
     * Method to use the farm special action
     * @param x x coordinate of the tile
     * @param y y coordinate of the tile
     * @return true if the tile is a grass tile and neighbor of the player owned tiles
     */
    public boolean farmNeighbor(int x, int y){
        FieldTileConstructible tempTile =(FieldTileConstructible) model.Field[y][x];
        return tempTile.getType() == TileType.GRASS && controller.isNeighborOfSamePlayer(tempTile);
    }

    /**
     * Method to use the farm special action when there is no owned neighbor
     * @param x x coordinate of the tile
     * @param y y coordinate of the tile
     * @return true if the tile is a grass tile and neighbor of the player owned tiles
     */
    public boolean farmNoNeighbor(int x, int y){
        boolean bool = false;
        FieldTileConstructible tempTile =(FieldTileConstructible) model.Field[y][x];
        //check if TileType is GRASS and if tile is neighboring with another pre-owned tile
        if(tempTile.getType() == TileType.GRASS && !controller.isNeighborOfSamePlayer(tempTile)){
            bool = true;
            for(int i = 0; i <  model.Players.get(0).getOwnedTiles().size(); i++){
                for(int j = 0; j <  model.Players.get(0).getOwnedTiles().get(i).getNeighbors().size(); j++){
                    if(model.Players.get(0).getOwnedTiles().get(i).getNeighbors().get(j).isConstructible()){
                        FieldTileConstructible tempNeighbor = (FieldTileConstructible) model.Players.get(0).getOwnedTiles().get(i).getNeighbors().get(j);
                        if(tempNeighbor.getType() == TileType.GRASS && !tempNeighbor.getHasBuilding()){
                            bool = false;
                        }
                    }
                }
            }
        }return bool;
    }

    /**
     * Method to use the oasis special action
     * @param x x coordinate of the tile
     * @param y y coordinate of the tile
     * @return true if the tile is a desert tile and neighbor of the player owned tiles
     */
    public boolean oasis(int x, int y){
        FieldTileConstructible tempTile =(FieldTileConstructible) model.Field[y][x];
        return tempTile.getType() == TileType.DESERT && controller.isNeighborOfSamePlayer(tempTile);
    }

    /**
     * Method to use the oasis special action when there is no owned neighbor
     * @param x x coordinate of the tile
     * @param y y coordinate of the tile
     * @return true if the tile is a desert tile and neighbor of the player owned tiles
     */
    public boolean oasisNoNeighbor(int x, int y){
        boolean bool = false;
        FieldTileConstructible tempTile = (FieldTileConstructible) model.Field[y][x];
        //check if TileType is DESERT and if tile is neighboring with another pre-owned tile
        if(tempTile.getType() == TileType.DESERT && !controller.isNeighborOfSamePlayer(tempTile)){
            bool = true;
            for(int i = 0; i <  model.Players.get(0).getOwnedTiles().size(); i++){
                for(int j = 0; j <  model.Players.get(0).getOwnedTiles().get(i).getNeighbors().size(); j++){
                    if(model.Players.get(0).getOwnedTiles().get(i).getNeighbors().get(j).isConstructible()){
                        FieldTileConstructible tempNeighbor = (FieldTileConstructible) model.Players.get(0).getOwnedTiles().get(i).getNeighbors().get(j);
                        if(tempNeighbor.getType() == TileType.DESERT && !tempNeighbor.getHasBuilding()){
                            bool = false;
                        }
                    }
                }
            }
        }return bool;
    }

}
