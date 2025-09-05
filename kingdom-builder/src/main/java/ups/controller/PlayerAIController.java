package ups.controller;

import javafx.animation.PauseTransition;
import javafx.util.Duration;
import ups.model.*;


/**
 * The Player AI
 * @author Lucas
 */

public class PlayerAIController {

    private final GameModel model;
    private final GameController controller;

    /**
     * Constructor of the class
     *
     * @param model      the game model
     * @param controller the controller
     */
    public PlayerAIController(GameModel model, GameController controller) {
        this.model = model;
        this.controller = controller;
    }

    /**
     * This method starts the turn of the AI
     */
    public void turn() {
        //as long as the game hasn't ended
        if (!controller.globalCheckEnd()) {

            //make the opening move when in first round
            if (model.Turn.get() <= model.Players.size()) {
                   startingMove();
            }

               // while the AI is able to place settlements, make moves
               while(model.Players.get(0).getHousesConstructed() < model.getHousesPerTurn() && model.Players.get(0).getRemainingHouses() >0){
                   if(checkNeighbors()){
                       neighborMove();
                   } else noNeighborMove();
               }
               // waits half a second before it calls next turn
               PauseTransition pause = new PauseTransition(Duration.millis(500));
               pause.setOnFinished(f -> controller.nextTurn());
               pause.play();
        }
    }

    /**
     * This method is the starting move of the AI
     */
    public void startingMove() {
        boolean bool = false;
        TileType playerHand = model.Players.get(0).getHand().getAssociatedTileType();
        while (!bool) { // it searches for an empty Tile next to a Town Tile and if that isn't possible, the next best
            for (int x = 0; x < model.Field.length; x++) {
                for (int y = 0; y < model.Field[x].length; y++) {
                    FieldTile tempTile = model.Field[y][x];
                    if (tempTile.getType() == TileType.TOWN) {
                        controller.neighborCheck(x, y);
                        // checks the neighbors in a range before it uses nextmove
                        for (int i = 0; i < tempTile.getNeighbors().size(); i++) {
                            if (tempTile.getNeighbors().get(i).isConstructible()) {
                                if (x + i < model.Field.length) {
                                    if (model.Field[y][x + i].getType() == playerHand) {
                                        controller.checkConstructAt(x + i, y);
                                        bool = true;
                                    }
                                } else if (x - i >= 0) {
                                    if (model.Field[y][x - i].getType() == playerHand) {
                                        controller.checkConstructAt(x - i, y);
                                        bool = true;
                                    }
                                } else if (y + i < model.Field.length) {
                                    if (model.Field[y + i][x].getType() == playerHand) {
                                        controller.checkConstructAt(x, y + i);
                                        bool = true;
                                    }
                                } else if (y - i >= 0) {
                                    if (model.Field[y - i][x].getType() == playerHand) {
                                        controller.checkConstructAt(x, y - i);
                                        bool = true;
                                    }
                                } else if (y + i < model.Field.length && x + i < model.Field[x].length) {
                                    if (model.Field[y + i][x + i].getType() == playerHand) {
                                        controller.checkConstructAt(x + i, y + i);
                                        bool = true;
                                    }
                                } else
                                    nextMove(x + i, y + i);
                                bool = true;
                            }
                        }
                    }
                }
            }
        }
    }

    /**
     * Makes the next best possible move for the AI
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public void nextMove(int x, int y) {boolean bool = false;
        if (model.Players.get(0).getRemainingHouses() > 0 && model.Players.get(0).getHousesConstructed() < model.getHousesPerTurn()) {
            for (int X = x; X < model.Field.length; X++) {
                for (int Y = y; Y < model.Field[x].length; Y++) {
                    if (X - x < model.Field.length && Y - y < model.Field[x].length) {
                        if (model.Field[y][x].getType().isConstructible() && model.Field[y][x].getType() == model.Players.get(0).getHand().getAssociatedTileType()) {
                            FieldTileConstructible temp = (FieldTileConstructible) model.Field[y][x];
                            if (!temp.getHasBuilding()) {
                                controller.checkConstructAt(x, y);
                                System.out.print("..EXECUTING NEXT MOVE..");
                            }
                        }
                    }
                }
            }
        }
    }

    // Attempts to Place a Settlement near a neighboring Tile
    public void neighborMove() {
        if(checkNeighbors()){
            TileType playerHand = model.Players.get(0).getHand().getAssociatedTileType();
            for(int x = 0; x< model.Field.length; x++){
                for(int y = 0; y < model.Field.length; y++){
                    if(model.Field[y][x].getType().isConstructible()){
                        FieldTileConstructible temp = (FieldTileConstructible) model.Field[y][x];
                        if(!temp.getHasBuilding() && controller.isNeighborOfSamePlayer(temp) && temp.getType() == playerHand){
                            controller.checkConstructAt(x, y);
                            System.out.println("..EXECUTING NEIGHBOR MOVE..");
                            return;
                        }
                    }
                }
            }
        }
    }

    /**
     * This method makes a move if there are no buildable neighbors for the AI
     */
    public void noNeighborMove () {
        if (!checkNeighbors()) {
            for (int x = 0; x < model.Field.length; x++) {
                for (int y = 0; y < model.Field.length; y++) {
                    if (model.Field[y][x].isConstructible()) {
                        //builds on the first buildable Tile available
                        FieldTileConstructible temp = (FieldTileConstructible) model.Field[y][x];
                        if (temp.getType() == model.Players.get(0).getHand().getAssociatedTileType() && !temp.getHasBuilding()) {
                            controller.checkConstructAt(x, y);
                            System.out.println("..EXECUTING NO NEIGHBOR MOVE..");
                            return;
                        }
                    }
                }
            }
        }
    }

    /**
     * Checks whether the AI has any neighbors that it can build besides
     * @return true when there are, false if not
     */
    public boolean checkNeighbors() {
        boolean bool = false;
        for(int i = 0; i < model.Players.get(0).getOwnedTiles().size(); i++) {
            for(int j = 0; j < model.Players.get(0).getOwnedTiles().get(i).getNeighbors().size(); j++){
                if(model.Players.get(0).getOwnedTiles().get(i).getNeighbors().get(j).isConstructible()){
                    System.out.println("CHECKING....");
                    FieldTileConstructible temp = (FieldTileConstructible) model.Players.get(0).getOwnedTiles().get(i).getNeighbors().get(j);
                    if(temp.getType() == model.Players.get(0).getHand().getAssociatedTileType() && !temp.getHasBuilding()){
                       bool = true;
                       System.out.println("..EXECUTING ORDER 66..");
                    }
                }
            }
        } return bool;
    }
}