package ups.controller;

import ups.model.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Controller of the Rule Cards
 * @author Lucas
 */

public class RuleCardsController {

    private final GameModel model;
    private final GameController controller;

    /**
     * Constructor of the class
     * @param model the game model
     * @param controller the game controller
     */

    public RuleCardsController(GameModel model, GameController controller) {
        this.model = model;
        this.controller = controller;
    }

    /**
     * this method adds to the player score depending on the neighboring water tiles
     */
    public void fisher(){
        // create a list of water Tiles, check their neighbors and add score for each valid tile once
        List<FieldTile> waters = new ArrayList<>();
        for(int x = 0; x < model.Field.length; x++){
            for(int y = 0; y < model.Field[x].length; y++){
                if(model.Field[y][x].getType() == TileType.WATER){
                    waters.add(model.Field[y][x]);
                    controller.neighborCheck(x,y);
                }
            }
        }

        for(int j = 0; j < model.Players.size(); j++){
            Player player = model.Players.get(j);
            for (FieldTile water : waters) {
                for(int i = 0; i < water.getNeighbors().size(); i++){
                    if(water.getNeighbors().get(i).isConstructible()){
                        FieldTileConstructible tempTile = (FieldTileConstructible) water.getNeighbors().get(i);
                        if(water.getNeighbors().get(i).getOwner() == player && !tempTile.getScoreModel().getWater()){
                            tempTile.getScoreModel().setWater(true); // needed since the tile could be surrounded by water tiles and that would add the score more than once
                            player.setScore(player.getScore() + 1);
                            System.out.println("After Fisher: " + player.getName() + ", "+player.getScore());
                        }
                    }
                }
            }
        }
    }

    /**
     * this method adds to the player score depending on the neighboring mountain tiles
     */
    public void miner(){
        // same thing as water, just for mountains
        List<FieldTile> mountains = new ArrayList<>();
        for(int x = 0; x < model.Field.length; x++){
            for(int y = 0; y < model.Field[x].length; y++){
                if(model.Field[y][x].getType() == TileType.MOUNTAIN){
                    mountains.add(model.Field[y][x]);
                    controller.neighborCheck(x,y);
                }
            }
        }

        for(int j = 0; j < model.Players.size(); j++){
            Player player = model.Players.get(j);
            for (FieldTile mountain : mountains) {
                for(int i = 0; i < mountain.getNeighbors().size(); i++){
                    if(mountain.getNeighbors().get(i).isConstructible()){
                        FieldTileConstructible tempTile = (FieldTileConstructible) mountain.getNeighbors().get(i);
                        if(mountain.getNeighbors().get(i).getOwner() == player && !tempTile.getScoreModel().getMountain()){
                            tempTile.getScoreModel().setMountain(true); // needed since the tile could be surrounded by mountain tiles and that would add the score more than once
                            player.setScore(player.getScore() + 1);
                            System.out.println("After Miner: " + player.getName() + ", " + player.getScore());
                        }
                    }
                }
            }
        }
    }

    /**
     * this method adds to the player score depending on the neighboring towns with no location tiles and castle tiles
     */
    public void worker(){
        //same thing as water, but here there is no need for a scoremodel variable since you can't have multiple castles around a tile
        List<FieldTile> castles = new ArrayList<>();
        for(int x = 0; x < model.Field.length; x++){
            for(int y = 0; y < model.Field[x].length; y++){
                if(model.Field[y][x].getType() == TileType.CASTLE){
                    castles.add(model.Field[y][x]);
                    controller.neighborCheck(x,y);
                }
                if(model.Field[y][x].getType() == TileType.TOWN && model.Field[y][x].getLocationTiles().isEmpty()){
                    castles.add(model.Field[y][x]);
                    controller.neighborCheck(x,y);
                }
            }
        }

        for(int j = 0; j < model.Players.size(); j++){
            Player player = model.Players.get(j);
            for (FieldTile castle : castles) {
                for(int i = 0; i < castle.getNeighbors().size(); i++){
                    if(castle.getNeighbors().get(i).isConstructible()){
                        FieldTileConstructible tempTile = (FieldTileConstructible) castle.getNeighbors().get(i);
                        if(tempTile.getOwner() == player){
                            player.setScore(player.getScore() + 1);

                        }
                    }
                }
            }
            System.out.println("After Worker: " + player.getName() + ", " + player.getScore());
        }
    }

    /**
     * this method adds to the player score depending on how many owned settlements have no same player neighbor
     */
    public void hermit(){
        for(int i = 0; i < model.Players.size(); i++) {
            System.out.println("Before Hermit: "+model.Players.get(i).getName() + ", " + model.Players.get(i).getScore());
            for (int j = 0; j < model.Players.get(i).getOwnedTiles().size(); j++) {
                FieldTileConstructible tempTile = (FieldTileConstructible) model.Players.get(i).getOwnedTiles().get(j);
                if (!controller.isNeighborOfSamePlayer(tempTile)) {
                    tempTile.getOwner().setScore(tempTile.getOwner().getScore() + 1);// if that tile has no same player neighbor, add score
                    System.out.println("After Hermit: " + tempTile.getOwner().getName() + ", "  + tempTile.getOwner().getScore());
                }
            }
        }
    }

    /**
     * this method adds to the player score depending on if the player has a concurrent horizontal line between two towns
     */
    public void trader(){
        for(int j = 0; j < model.Players.size(); j++){
            Player player = model.Players.get(j);
            System.out.println("Before Trader: " + player.getName() + ", " + player.getScore());
            for(int x = 0; x < model.Field.length; x++){
                for(int y = 0; y < model.Field[x].length; y++){
                    if(model.Field[y][x].getType() == TileType.TOWN){
                        // starts at the first town that is reached
                        controller.neighborCheck(x,y);
                        checkTrader(x, y, player);// checks the horizontal lines between towns
                    }
                }
            } System.out.println("After Trader: " + player.getName() + ", " + player.getScore());
        }
    }

    /**
     * this method adds to the player score for every first settlement on a row
     */
    public void explorer(){
        for(int i = 0; i < model.Players.size(); i++){
            Player player = model.Players.get(i);
            System.out.println("Before Explorer: " + player.getName() + ", " + player.getScore());
            for(int x = 0; x < model.Field.length; x++){
                for(int y = 0; y < model.Field[x].length; y++){
                    if(model.Field[x][y].getType().isConstructible()){
                        if(player.getOwnedTiles().contains(model.Field[x][y])){
                            player.setScore(player.getScore()+1);// adds score for the first time the player owns a tile on a horizontal line
                            System.out.println("After Explorer: " + player.getName() + ", " + player.getScore());
                            break; // breaks as soon as the first settlement was found
                        }
                    }
                }
            }
        }
    }

    /**
     * this method adds to the player score for every single settlement on the row with the most owned settlements
     */
    public void knight(){
        List<List<FieldTileConstructible>> fieldTileLists = new ArrayList<>();

        for(int i= 0; i< model.Players.size(); i++){
            for(int x = 0; x < model.Field.length; x++){
                List<FieldTileConstructible> fieldTiles = new ArrayList<>();
                for(int y  = 0; y < model.Field.length; y++){
                    if(model.Field[y][x].getOwner() == model.Players.get(i)){
                        fieldTiles.add((FieldTileConstructible) model.Field[y][x]);
                    }
                }
                fieldTileLists.add(fieldTiles); // adds a list of all the owned tiles of a player on a row to the List
            }
            fieldTileLists.sort(Comparator.comparing(List<FieldTileConstructible>::size).reversed()); // sorts that list so the largest size is at get(0)
            fieldTileLists.get(0).get(0).getOwner().setScore(fieldTileLists.get(0).get(0).getOwner().getScore() + fieldTileLists.get(0).size() * 2);// adds the score
            System.out.println("After Knight: " + fieldTileLists.get(0).get(0).getOwner().getName() + ", " + fieldTileLists.get(0).get(0).getOwner().getScore());
            // clears the list before the new player so that it doesn't need to create a new List every time
            fieldTileLists.clear();
        }
    }

    /**
     * this method adds to the player score for the players with the most settlements in per quadrant
     */
    public void lord(){
        // four for loops are needed since each loop has a different starting point
        List<List<FieldTileConstructible>> quadrantOne = new ArrayList<>();
        List<List<FieldTileConstructible>> quadrantTwo = new ArrayList<>();
        List<List<FieldTileConstructible>> quadrantThree = new ArrayList<>();
        List<List<FieldTileConstructible>> quadrantFour = new ArrayList<>();

        for(int x= 0; x< model.Field.length / 2; x++){
            for(int i = 0; i < model.Players.size(); i++){
                List<FieldTileConstructible> fieldTiles = new ArrayList<>();
                for(int y  = 0; y < model.Field.length / 2; y++){
                    if(model.Field[y][x].isConstructible() && model.Field[y][x].getOwner() == model.Players.get(i)){
                        fieldTiles.add((FieldTileConstructible) model.Field[y][x]);
                    }
                }
                quadrantOne.add(fieldTiles);
            }
        }
        // compares the quadrant for the highest values and adds score to the respective players
        quadrantOne.sort(Comparator.comparing(List<FieldTileConstructible>::size).reversed());
        if(!quadrantOne.get(0).isEmpty() && quadrantOne.get(0).size() > quadrantOne.get(1).size()){
            quadrantOne.get(0).get(0).getOwner().setScore(quadrantOne.get(0).get(0).getOwner().getScore() + 12);
            System.out.println("Lord, 0>1 After Quadrant One: " + quadrantOne.get(0).get(0).getOwner().getName() + ", " + quadrantOne.get(0).get(0).getOwner().getScore());
            if(!quadrantOne.get(1).isEmpty() && quadrantOne.get(1).get(0).getOwner() != quadrantOne.get(0).get(0).getOwner()){
                quadrantOne.get(1).get(0).getOwner().setScore(quadrantOne.get(1).get(0).getOwner().getScore() + 6);
                System.out.println("Lord, 0=1 After Quadrant One: " + quadrantOne.get(1).get(0).getOwner().getName() + ", " + quadrantOne.get(0).get(0).getOwner().getScore());
            }

        } else if(!quadrantOne.get(0).isEmpty() && quadrantOne.get(0).size() == quadrantOne.get(1).size()){
            quadrantOne.get(0).get(0).getOwner().setScore(quadrantOne.get(0).get(0).getOwner().getScore() + 6);
            System.out.println("Lord, 0>1 After Quadrant One: " + quadrantOne.get(0).get(0).getOwner().getName() + ", " + quadrantOne.get(0).get(0).getOwner().getScore());
            if(!quadrantOne.get(1).isEmpty() && quadrantOne.get(1).get(0).getOwner() != quadrantOne.get(0).get(0).getOwner()){
                quadrantOne.get(1).get(0).getOwner().setScore(quadrantOne.get(1).get(0).getOwner().getScore() + 6);
                System.out.println("Lord, 0=1 After Quadrant One: " + quadrantOne.get(1).get(0).getOwner().getName() + ", " + quadrantOne.get(0).get(0).getOwner().getScore());
            }

        }

        for(int x= 0; x< model.Field.length / 2; x++){
            for(int i = 0; i < model.Players.size(); i++){
                List<FieldTileConstructible> fieldTiles = new ArrayList<>();
                for(int y  = 10; y < model.Field.length; y++){
                    if(model.Field[y][x].isConstructible() && model.Field[y][x].getOwner() == model.Players.get(i)){
                        fieldTiles.add((FieldTileConstructible) model.Field[y][x]);
                    }
                }
                quadrantTwo.add(fieldTiles);
            }
        }
        // compares the quadrant for the highest values and adds score to the respective players
        quadrantTwo.sort(Comparator.comparing(List<FieldTileConstructible>::size).reversed());
        if(!quadrantTwo.get(0).isEmpty() && !quadrantTwo.get(1).isEmpty() && quadrantTwo.get(0).size() > quadrantTwo.get(1).size()){
            quadrantTwo.get(0).get(0).getOwner().setScore(quadrantTwo.get(0).get(0).getOwner().getScore() + 12);
            System.out.println(" Lord, 0>1 After Quadrant Two: " + quadrantTwo.get(0).get(0).getOwner().getName() + ", " + quadrantTwo.get(0).get(0).getOwner().getScore());
            if(!quadrantTwo.get(1).isEmpty() && quadrantTwo.get(1).get(0).getOwner() != quadrantTwo.get(0).get(0).getOwner()){
                quadrantTwo.get(1).get(0).getOwner().setScore(quadrantTwo.get(1).get(0).getOwner().getScore() + 6);
                System.out.println("Lord, 0=1 After Quadrant Two: " + quadrantTwo.get(1).get(0).getOwner().getName() + ", " + quadrantTwo.get(0).get(0).getOwner().getScore());
            }
        } else if(!quadrantTwo.get(0).isEmpty() && quadrantTwo.get(0).size() == quadrantTwo.get(1).size()){
            quadrantTwo.get(0).get(0).getOwner().setScore(quadrantTwo.get(0).get(0).getOwner().getScore() + 6);
            System.out.println("Lord, 0>1 After Quadrant Two: " + quadrantTwo.get(0).get(0).getOwner().getName() + ", " + quadrantTwo.get(0).get(0).getOwner().getScore());
            if(!quadrantTwo.get(1).isEmpty() && quadrantTwo.get(1).get(0).getOwner() != quadrantTwo.get(0).get(0).getOwner()){
                quadrantTwo.get(1).get(0).getOwner().setScore(quadrantTwo.get(1).get(0).getOwner().getScore() + 6);
                System.out.println("Lord, 0=1 After Quadrant Two: " + quadrantTwo.get(1).get(0).getOwner().getName() + ", " + quadrantTwo.get(0).get(0).getOwner().getScore());
            }
        }
        for(int x= 10; x< model.Field.length; x++){
            for(int i = 0; i < model.Players.size(); i++){
                List<FieldTileConstructible> fieldTiles = new ArrayList<>();
                for(int y  = 0; y < model.Field.length / 2; y++){
                    if(model.Field[y][x].isConstructible() && model.Field[y][x].getOwner() == model.Players.get(i)){
                        fieldTiles.add((FieldTileConstructible) model.Field[y][x]);
                    }
                }
                quadrantThree.add(fieldTiles);
            }
        }
        // compares the quadrant for the highest values and adds score to the respective players
        quadrantThree.sort(Comparator.comparing(List<FieldTileConstructible>::size).reversed());
        if(!quadrantThree.get(0).isEmpty() && !quadrantThree.get(1).isEmpty() && quadrantThree.get(0).size() > quadrantTwo.get(1).size()){
            quadrantThree.get(0).get(0).getOwner().setScore(quadrantThree.get(0).get(0).getOwner().getScore() + 12);
            System.out.println("Lord, 0>1 After Quadrant Three: " + quadrantThree.get(0).get(0).getOwner().getName() + ", " + quadrantThree.get(0).get(0).getOwner().getScore());
            if(!quadrantThree.get(1).isEmpty() && quadrantThree.get(1).get(0).getOwner() != quadrantThree.get(0).get(0).getOwner()){
                quadrantThree.get(1).get(0).getOwner().setScore(quadrantThree.get(1).get(0).getOwner().getScore() + 6);
                System.out.println("Lord, 0=1 After Quadrant Three: " + quadrantThree.get(1).get(0).getOwner().getName() + ", " + quadrantThree.get(0).get(0).getOwner().getScore());
            }
        } else if(!quadrantThree.get(0).isEmpty() && quadrantThree.get(0).size() == quadrantThree.get(1).size()){
            quadrantThree.get(0).get(0).getOwner().setScore(quadrantThree.get(0).get(0).getOwner().getScore() + 6);
            System.out.println("Lord, 0>1 After Quadrant Three: " + quadrantThree.get(0).get(0).getOwner().getName() + ", " + quadrantThree.get(0).get(0).getOwner().getScore());
            quadrantThree.get(1).get(0).getOwner().setScore(quadrantThree.get(1).get(0).getOwner().getScore() + 6);
            System.out.println("Lord, 0=1 After Quadrant Three: " + quadrantThree.get(1).get(0).getOwner().getName() + ", " + quadrantThree.get(0).get(0).getOwner().getScore());
        }

        // Quadrant Four
        for(int x= 10; x< model.Field.length; x++){
            for(int i = 0; i < model.Players.size(); i++){
                List<FieldTileConstructible> fieldTiles = new ArrayList<>();
                for(int y  = 10; y < model.Field.length; y++){
                    if(model.Field[y][x].isConstructible() && model.Field[y][x].getOwner() == model.Players.get(i)){
                        fieldTiles.add((FieldTileConstructible) model.Field[y][x]);
                    }
                }
                quadrantFour.add(fieldTiles);
            }
        }
        // compares the quadrant for the highest values and adds score to the respective players
        quadrantFour.sort(Comparator.comparing(List<FieldTileConstructible>::size).reversed());
        if(!quadrantFour.get(0).isEmpty() && !quadrantFour.get(1).isEmpty() && quadrantFour.get(0).size() > quadrantFour.get(1).size()){
            quadrantFour.get(0).get(0).getOwner().setScore(quadrantFour.get(0).get(0).getOwner().getScore() + 12);
            System.out.println("Lord, 0>1 After Quadrant Four: " + quadrantFour.get(0).get(0).getOwner().getName() + ", " + quadrantFour.get(0).get(0).getOwner().getScore());
            if(!quadrantFour.get(1).isEmpty() && quadrantFour.get(1).get(0).getOwner() != quadrantFour.get(0).get(0).getOwner()){
                quadrantFour.get(1).get(0).getOwner().setScore(quadrantFour.get(1).get(0).getOwner().getScore() + 6);
                System.out.println("Lord, 0=1 After Quadrant Four: " + quadrantFour.get(1).get(0).getOwner().getName() + ", " + quadrantFour.get(0).get(0).getOwner().getScore());
            }
        } else if(!quadrantFour.get(0).isEmpty() && quadrantFour.get(0).size() == quadrantFour.get(1).size()){
            quadrantFour.get(0).get(0).getOwner().setScore(quadrantFour.get(0).get(0).getOwner().getScore() + 6);
            System.out.println("Lord, 0=1 After Quadrant Four: " + quadrantFour.get(0).get(0).getOwner().getName() + ", " + quadrantFour.get(0).get(0).getOwner().getScore());
            quadrantFour.get(1).get(0).getOwner().setScore(quadrantFour.get(1).get(0).getOwner().getScore() + 6);
            System.out.println("Lord, 0=1 After Quadrant Four: " + quadrantFour.get(1).get(0).getOwner().getName() + ", " + quadrantFour.get(0).get(0).getOwner().getScore());
        }

    }

    /**
     * this method adds to the player score depending only if the player has a settlement in every quadrant
     */
    public void peasant(){
        for(int i = 0; i < model.Players.size(); i++){
            // four for-loops are needed since every loop has its own starting point
            // Every loop adds to the respective quadrant List
            List<List<FieldTileConstructible>> quadrantList = new ArrayList<>();
            List<FieldTileConstructible> quadrantOne = new ArrayList<>();
            List<FieldTileConstructible> quadrantTwo = new ArrayList<>();
            List<FieldTileConstructible> quadrantThree = new ArrayList<>();
            List<FieldTileConstructible> quadrantFour = new ArrayList<>();
            Player player = model.Players.get(i);


            for(int x= 0; x< model.Field.length / 2; x++){
                for(int y  = 0; y < model.Field.length / 2; y++){
                    if(model.Field[y][x].isConstructible() && model.Field[y][x].getOwner() == player){
                        quadrantOne.add((FieldTileConstructible) model.Field[y][x]);
                    }
                }
            } quadrantList.add(quadrantOne);

            for(int x= 0; x< model.Field.length / 2; x++){
                for(int y  = 10; y < model.Field.length; y++){
                    if(model.Field[y][x].isConstructible() && model.Field[y][x].getOwner() == player){
                        quadrantTwo.add((FieldTileConstructible) model.Field[y][x]);
                    }
                }
            } quadrantList.add(quadrantTwo);

            for(int x= 10; x< model.Field.length; x++){
                for(int y  = 0; y < model.Field.length / 2; y++){
                    if(model.Field[y][x].isConstructible() && model.Field[y][x].getOwner() == player){
                        quadrantThree.add((FieldTileConstructible) model.Field[y][x]);
                    }
                }
            } quadrantList.add(quadrantThree);

            for(int x= 10; x< model.Field.length; x++){
                for(int y  = 10; y < model.Field.length; y++){
                    if(model.Field[y][x].isConstructible() && model.Field[y][x].getOwner() == player){
                        quadrantFour.add((FieldTileConstructible) model.Field[y][x]);
                    }
                }
            } quadrantList.add(quadrantFour);

            // compare the lists for their size and add score to the smallest
            quadrantList.sort(Comparator.comparing(List<FieldTileConstructible>::size));
            if(!quadrantList.get(0).isEmpty()){
                player.setScore(player.getScore() + (quadrantList.get(0).size() * 3));
                System.out.println("Adding Peasant to: " +  player.getName() + ", " + quadrantList.get(0).size() * 3);
            }
            System.out.println("After Peasant: " + player.getName() + ", " + player.getScore());
        }
    }

    /**
     * this method only checks the possible horizontal lines between towns
     */
    private void checkTrader(int x, int y, Player player) {

        FieldTile tempTile = model.Field[y][x];
        if (y % 2 == 1) {
            for (int i = 1; i < model.Field.length; i++) {
                if (x + i < model.Field.length && model.Field[y][x + i].getOwner() == player) {
                    for (int j = 0; j < model.Field[y][x + i].getNeighbors().size(); j++) {
                        if (!model.Field[y][x + i].getNeighbors().get(j).isConstructible() && model.Field[y][x + i].getNeighbors().get(j).getType() == TileType.TOWN && !model.Field[y][x + i].getNeighbors().contains(tempTile)) {
                            player.setScore(player.getScore() + 4);
                            break;
                        }
                    }
                } else
                    break;//break since it has to be a line of the same player, so if the FieldTile you look at has another player, you don't need to check the rest
            }

            for(int i = 1; i < model.Field.length; i++) {
                if (x + i < model.Field.length && model.Field[y + 1][x + i].getOwner() == player) {
                    for (int j = 0; j < model.Field[y + 1][x + i].getNeighbors().size(); j++) {
                        if (!model.Field[y + 1][x + i].getNeighbors().get(j).isConstructible() && model.Field[y + 1][x + i].getNeighbors().get(j).getType() == TileType.TOWN && !model.Field[y+1][x + i].getNeighbors().contains(tempTile)) {
                            player.setScore(player.getScore() + 4);
                            break;
                        }
                    }
                } else break;
            }

            for(int i = 1; i < model.Field.length; i++){
                if (x - i >= 0 && model.Field[y][x-i].getOwner() == player) {
                    for (int j = 0; j < model.Field[y][x-i].getNeighbors().size(); j++) {
                        if (!model.Field[y][x-i].getNeighbors().get(j).isConstructible() && model.Field[y][x-i].getNeighbors().get(j).getType() == TileType.TOWN && !model.Field[y][x - i].getNeighbors().contains(tempTile)) {
                            player.setScore(player.getScore() + 4);
                            break;
                        }
                    }
                } else break;
            }
        }
    }
}

