package ups.controller;


import javafx.animation.PauseTransition;
import javafx.collections.FXCollections;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.util.Builder;
import javafx.util.Duration;
import ups.gui.GameViewBuilder;
import ups.gui.Gui;
import ups.map;
import ups.model.*;
import ups.model.TileType;
import ups.network.GameNetworkInterface;
import ups.network.LazyModel;
import ups.network.NetWorker;

import java.io.FileWriter;
import java.io.IOException;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;

import static ups.util.TileConversion.getTileTypeFromId;

/**
 * Controller of the Game
 * @author Lucas, Felix
 */

public class GameController {

    private final Gui gui;
    private final Builder<Region> viewBuilder;

    public NetWorker netWorker;
    private final GameModel gameModel;
    private final LanguageData languageData;
    private final LocationTilesController locationTilesController;
    private final PlayerAIController playerAIController;
    RuleCardsController ruleCardsController;


    /**
     * This class is adding different control actions for the game.
     * @param gameModel the Game Model
     * @param gui the Gui
     * @param languageData the LanguageData
     */
    public GameController(Gui gui, GameModel gameModel, LanguageData languageData) {
        this.gui = gui;
        this.gameModel = gameModel;
        this.locationTilesController = new LocationTilesController(gameModel, this);
        this.ruleCardsController = new RuleCardsController(gameModel, this);
        this.languageData = languageData;
        netWorker = new NetWorker(this, this.gameModel);
        playerAIController = new PlayerAIController(gameModel, this);
        viewBuilder = new GameViewBuilder(this::changeToGameMenu, this::nextTurn,this::useSpecialAction ,this::useFarmSpecialAction, this::useOasisSpecialAction,languageData, gameModel, this);
        try {
            loadHighscores();
        } catch (IOException e) {
            System.err.println("COULD NOT READ HIGH SCORES");
            e.printStackTrace();
        }
    }


    /*
     + method to switch to the game menu
     */
    private void changeToGameMenu() {
        gui.switchToGameMenu();
    }

    /*
     + @return the view
     */
    public Region getView() {
        return viewBuilder.build();
    }

    /**
     * Populates a field with FieldTiles of Type specified by a 2D-Array of ints
     *
     * @param field     The field to populate
     * @param tileTypes The 2D-Array of Appropriate IDs
     * @return The populated Field
     */
    // Populate a field with the appropriate FieldTile(s)
    public FieldTile[][] loadField(FieldTile[][] field, int[][] tileTypes) {
        //tiletypes being a rough 2D array of ints to get the tiletypes to populate the field with.
        for (int i = 0; i < field.length; i++) {
            for (int j = 0; j < field[i].length; j++) {

                TileType temp = getTileTypeFromId(tileTypes[i][j]);
                // "Load" a map
                switch (temp) {
                    case TOWN:
                        field[i][j] = new FieldTileTown(
                                getTileTypeFromId(tileTypes[i][j]), TownType.PADDOCK
                        );
                        break;
                    case GRASS:
                    case FLOWERS:
                    case FOREST:
                    case DESERT:
                    case CANYON:
                        field[i][j] = new FieldTileConstructible(
                                getTileTypeFromId(tileTypes[i][j])
                        );
                        break;

                    case WATER:
                    case MOUNTAIN:
                    case CASTLE:
                        field[i][j] = new FieldTile(
                                getTileTypeFromId(tileTypes[i][j])
                        );
                        break;
                    default:
                        throw new RuntimeException("Attempted to initialize Field with illegal tile ID: " + tileTypes[i][j]);
                }
            }
        }
        return field;
    }

    /**
     * This method sets Location tiles onto the board
     */
    private void setLocationTiles(){
        gameModel.Field[1][7].getLocationTiles().add("FARM");
        gameModel.Field[1][7].getLocationTiles().add("FARM");
        gameModel.Field[1][7].getLocationTiles().add("NO MORE TILES");

        gameModel.Field[7][15].getLocationTiles().add("OASIS");
        gameModel.Field[7][15].getLocationTiles().add("OASIS");
        gameModel.Field[7][15].getLocationTiles().add("NO MORE TILES");

        gameModel.Field[5][2].getLocationTiles().add("OASIS");
        gameModel.Field[5][2].getLocationTiles().add("OASIS");
        gameModel.Field[5][2].getLocationTiles().add("NO MORE TILES");

        gameModel.Field[12][8].getLocationTiles().add("FARM");
        gameModel.Field[12][8].getLocationTiles().add("FARM");
        gameModel.Field[12][8].getLocationTiles().add("NO MORE TILES");
    }

    /**
     * Draws a single TerrainCard from the Deck of the Controller's Model
     *
     * @return the drawn card
     */
    // Draw a single TerrainCard from the Model Deck:
    private TerrainCard drawTerrainCard() {
        if (gameModel.TerrainCardDeck.isEmpty()) {
            initializeTerrainCardDeck(gameModel.TerrainCardDeck);
        }
        return gameModel.TerrainCardDeck.remove(0);
    }

    /**
     * Draws a single RuleCard from the Deck of the Controller's Model
     * (REDUNDANT!!! We can just show the first three rule cards in an array list)
     *
     * @return the drawn card
     */
    // Draw a single RuleCard from a deck:
    public RuleCard drawRuleCard() {
        RuleCard temp = gameModel.RuleCardDeck.get(0);
        gameModel.RuleCardDeck.remove(0);
        return temp;
    }

    public void startGameJoined() {
        gameModel.isActive.set(true);
        loadField(gameModel.Field, map.fieldTypes);
        setLocationTiles();
        updateGameSettings();

        if (gameModel.Players.isEmpty()) {
            throw new RuntimeException("Attempted to Access a Player element of an empty Player list while starting game!");
        }
        gameModel.Players.get(0).setHand(drawTerrainCard());
        gui.switchToGameField();
    }

    /**
     * Start the game, setup all card deck as well
     * setup first player's turn - draw a card.
     */
    public void startGame() {



        gameModel.isActive.set(true);
        loadField(gameModel.Field, map.fieldTypes);
        setLocationTiles();
        initializeTerrainCardDeck(gameModel.TerrainCardDeck);
        initializeRuleCardDeck(gameModel.RuleCardDeck);
        updateGameSettings();
        ExportModel();

        if (gameModel.Players.isEmpty()) {
            throw new RuntimeException("Attempted to Access a Player element of an empty Player list while starting game!");
        }


        try {
            netWorker.BroadcastStart();
        } catch (RemoteException e) {
            throw new RuntimeException(e);
        }
        gameModel.Players.get(0).setHand(drawTerrainCard());
    }

    /**
     *
     */
    public void finishGame() {

    }

    /**
     * Increments the Turn, and makes the next player draw a card
     */
    // Next Round logic, works with only if GameModel has been set in the controller and there is a linked list of initialised players!
    public void nextTurn() {
        if (NetworkCheckMyTurn()) {
            try {
                netWorker.BroadcastTurn();
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
            Turn();
        }

    }

    public void Turn() {

        if (gameModel.Players.isEmpty()) {
            throw new RuntimeException("Attempted to Access a Player element of an empty Player list in next Turn!");
        }
        if (globalCheckEnd()) {

            calculateScores();
            System.out.println("GAME HAS ENDED");
            try {
                saveHighscores();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
            gui.switchToEndGame();
        }
        if(!gameModel.Players.get(0).getLocationTiles().isEmpty() && gameModel.Players.get(0).getLocationTiles().contains("FARM")){
            gameModel.Players.get(0).setFarmSpecialAction(false);
            gameModel.Players.get(0).setFarmSpecialActionUsed(false);
        }
        if(!gameModel.Players.get(0).getLocationTiles().isEmpty() && gameModel.Players.get(0).getLocationTiles().contains("OASIS")){
            gameModel.Players.get(0).setOasisSpecialAction(false);
            gameModel.Players.get(0).setOasisSpecialActionUsed(false);
        }
        if (!checkHousesLeft() || gameModel.Players.get(0).getRemainingHouses() == 0) {

            gameModel.Players.get(0).setHousesConstructed(0);
            gameModel.Turn.set(gameModel.Turn.get() + 1);

            // We add the current player to the end of the player list
            gameModel.Players.add(gameModel.Players.get(0));
            gameModel.Players.remove(0);
            gameModel.Players.get(0).setHand(drawTerrainCard());

            gameModel.setActivePlayer(gameModel.Players.get(0).getName());
            gameModel.setIsAi(gameModel.Players.get(0).isAI());
            gameModel.setActivePlayerFarmSpecialAction(gameModel.Players.get(0).hasFarmSpecialAction());
            gameModel.setActivePlayerOasisSpecialAction(gameModel.Players.get(0).hasOasisSpecialAction());

            // And make the Player draw a Card as long as there are no buildable Tiles of the Hand TileType
            if (!hasBuildableTiles()); {
                gameModel.Players.get(0).setHand(drawTerrainCard());
            }


            // If the Player is an AI, wait a bit then start its turn
            if(gameModel.Players.get(0).isAI()){
                PauseTransition p = new PauseTransition(Duration.seconds(1));
                p.setOnFinished(e->playerAIController.turn());
                p.play();
            }
        }
    }


    /**
     * Checks if the Ai is the first active Player and if so, starts its turn
     */
    public void firstTurnAI(){
        if(gameModel.Players.get(0).isAI()){
            playerAIController.turn();
        }
    }


    /**
     * Used by the Tile View Object to handle checkConstruct on Click
     * @param x the x coordinate
     * @param y the y coordinate
     */
    public void HandleFieldTileClick(int x, int y) {
            checkConstructAt(x, y);
    }

    /**
     * Checks whether end conditions of the game are met
     *
     * @return boolean whether the game has ended
     */
    public boolean globalCheckEnd() {
        boolean bool = true;
        for(int i = 0; i < gameModel.Players.size(); i++){
            if(gameModel.Players.get(i).getRemainingHouses() > 0){
                bool = false;
                break;
            }
        }
        return bool;
    }

    /**
     * Adds a Player to the Controller of the Game
     *
     */
    public Player addPlayer() {
        int playerNumber = gameModel.getPlayerCount() + 1;
        Player player = new Player("Player" + (playerNumber), Color.BLACK);
        player.setAssociatedNetworkInterface(netWorker.selfReference);
        player.setRemainingHouses(gameModel.maxHousesPerPlayer.get());
        gameModel.Players.add(player);
        return player;
    }

    public Player addNetworkedPlayer(String name, Color color, Remote connection) {

        Player player = new Player(name, color);
        player.setAssociatedNetworkInterface(connection);
        player.setNetworked(true);

        player.setRemainingHouses(gameModel.maxHousesPerPlayer.get());
        gameModel.Players.add(player);
        return player;
    }

    /**
     * Add maxTerrainCard amount of each type of TerrainCard-s into the specified argument "Deck"
     *
     * @param cardTypes the deck of the TerrainCards
     */
    // This should fill all LLs of TerrainCards with an equal number of each TerrainCard thus representing a Deck of TerrainCards
    public void initializeTerrainCardDeck(List<TerrainCard> cardTypes) {
        // For each different Type of TerrainCard
        EnumSet.allOf(TerrainCard.class).forEach(terrainCardType -> {
            // Push gameModel.maxTerrainCard times onto the list
            for (int i = 0; i < gameModel.maxTerrainCard; i++) {
                cardTypes.add(terrainCardType);
            }
        });
        Collections.shuffle(cardTypes);
        //System.out.println(cardTypes);
    }

    /**
     * Checks whether the Player has houses left this turn
     */
    public boolean checkHousesLeft() {
        Player currentPlayer = gameModel.Players.get(0);
        System.out.println("Player has built " + (currentPlayer.getHousesConstructed()) + " houses before check");
        if (currentPlayer.getHousesConstructed() < gameModel.getHousesPerTurn()) {
            System.out.println("Still has houses left");
            return true;
        } else if(currentPlayer.getRemainingHouses() == 0){
            System.out.println("No More houses left");
            return false;
        } else
            System.out.println("No More houses left");
            return false;
    }

    /**
     * Checks if the construct action is available
     *
     * @param x x-Coordinate of the tile
     * @param y y-Coordinate of the tile
     */
    public void checkConstructAt(int x, int y) {
        if (NetworkCheckMyTurn()) {

            Player currentPlayer = gameModel.Players.get(0);
            int housesLeft = gameModel.getHousesPerTurn();

            System.out.println("Player Attempting to construct house at x: " + x + " y: " + y + "Type:  " + gameModel.Field[y][x].getType() + " RESULT: ");
            if (checkHousesLeft()) {

                if (gameModel.Field[y][x].isConstructible()) {

                    neighborCheck(x, y);
                    FieldTileConstructible tempTile = (FieldTileConstructible) gameModel.Field[y][x];

                    if (!tempTile.getHasBuilding() && currentPlayer.getRemainingHouses() > 0) {

                        if (tempTile.getType().asTerrainCard() == currentPlayer.getHand()) {
                            System.out.println("PLAYER HAND IS MATCHING ATTEMPTED CONSTRUCTION");

                            if (currentPlayer.canBuildAnywhere()) {
                                System.out.println("PLAYER CAN BUILD ANYWHERE");
                                constructOnTile(tempTile, x, y);
                                getTownLocationTile(tempTile);
                                if (!hasBuildableTiles()) {
                                    gameModel.Players.get(0).setHand(drawTerrainCard());
                                }
                            } else {
                                //System.out.println("PLAYER CAN NOT BUILD ANYWHERE");
                                if (isNeighborOfSamePlayer(tempTile)) {
                                    System.out.println("TILE WHERE CONSTRUCTION WAS ATTEMPTED IS ADJACENT TO ALREADY EXISTING CONSTRUCTION");
                                    constructOnTile(tempTile, x, y);
                                    getTownLocationTile(tempTile);
                                    if (!hasBuildableTiles()) {
                                        gameModel.Players.get(0).setHand(drawTerrainCard());
                                    }
                                }
                                if (!checkHand() && checkBuildableNeighbors()) {
                                    //System.out.println("TILE WHERE CONSTRUCTION WAS ATTEMPTED IS ADJACENT TO ALREADY EXISTING CONSTRUCTION");
                                    constructOnTile(tempTile, x, y);
                                    getTownLocationTile(tempTile);
                                    if (!hasBuildableTiles()) {
                                        gameModel.Players.get(0).setHand(drawTerrainCard());
                                    }
                                }
                                System.out.println("FAILURE, CANNOT BUILD HERE");
                            }

                        } else {
                            System.out.println("FAILURE, NO MATCHING CARD IN HAND");
                        }
                    } else {
                        System.out.println("FAILURE, ALREADY OCCUPIED OR NO MORE SETTLEMENTS LEFT TO BUILD");
                    }
                } else System.out.println("FAILURE, POSITION NOT CONSTRUCTIBLE");

            } else if (!checkHousesLeft() && gameModel.Players.get(0).hasSpecialActionUsed()) {
                if (currentPlayer.getLocationTiles().contains("FARM") && gameModel.Players.get(0).hasFarmSpecialActionUsed()) {
                    if (locationTilesController.farmNeighbor(x, y)) {
                        gameModel.Players.get(0).setSpecialActionUsed(false);
                        gameModel.Players.get(0).setFarmSpecialActionUsed(true);
                        neighborCheck(x, y);
                        FieldTileConstructible tempTile = (FieldTileConstructible) gameModel.Field[y][x];
                        constructOnTile(tempTile, x, y);
                        getTownLocationTile(tempTile);
                        if (!hasBuildableTiles()) {
                            gameModel.Players.get(0).setHand(drawTerrainCard());
                        }
                    } else if (locationTilesController.farmNoNeighbor(x, y)) {
                        gameModel.Players.get(0).setSpecialActionUsed(false);
                        gameModel.Players.get(0).setFarmSpecialActionUsed(true);
                        neighborCheck(x, y);
                        FieldTileConstructible tempTile = (FieldTileConstructible) gameModel.Field[y][x];
                        constructOnTile(tempTile, x, y);
                        getTownLocationTile(tempTile);
                        if (!hasBuildableTiles()) {
                            gameModel.Players.get(0).setHand(drawTerrainCard());
                        }
                    }

                }
                if (currentPlayer.getLocationTiles().contains("OASIS") && gameModel.Players.get(0).hasOasisSpecialActionUsed()) {
                    if (locationTilesController.oasis(x, y)) {
                        gameModel.Players.get(0).setSpecialActionUsed(false);
                        gameModel.Players.get(0).setOasisSpecialActionUsed(true);
                        neighborCheck(x, y);
                        FieldTileConstructible tempTile = (FieldTileConstructible) gameModel.Field[y][x];
                        constructOnTile(tempTile, x, y);
                        getTownLocationTile(tempTile);
                        if (!hasBuildableTiles()) {
                            gameModel.Players.get(0).setHand(drawTerrainCard());
                        }
                    } else if (locationTilesController.oasisNoNeighbor(x, y)) {
                        gameModel.Players.get(0).setSpecialActionUsed(false);
                        gameModel.Players.get(0).setOasisSpecialActionUsed(true);
                        neighborCheck(x, y);
                        FieldTileConstructible tempTile = (FieldTileConstructible) gameModel.Field[y][x];
                        constructOnTile(tempTile, x, y);
                        getTownLocationTile(tempTile);
                        if (!hasBuildableTiles()) {
                            gameModel.Players.get(0).setHand(drawTerrainCard());
                        }
                    }
                }
            } else System.out.println("FAILURE, NO MORE HOUSES THIS TURN");
        }
    }

    public void constructOnTile(FieldTileConstructible fieldTileConstructible, int x, int y) {
        if (netWorker != null) {
            netWorker.BroadcastConstruct(x, y);
        }
        directConstruct(fieldTileConstructible);
    }
    /**
     * This method constructs a settlement onto the FieldTileConstructible
     * @param fieldTileConstructible the clicked FieldTile
     */
    public void directConstruct(FieldTileConstructible fieldTileConstructible) {
        Player currentPlayer = gameModel.Players.get(0);

        fieldTileConstructible.setHasBuilding(true);
        fieldTileConstructible.setOwner(currentPlayer);

        currentPlayer.setHousesConstructed(currentPlayer.getHousesConstructed() + 1);
        currentPlayer.setRemainingHouses(currentPlayer.getRemainingHouses() - 1);

        fieldTileConstructible.getOwner().getOwnedTiles().add(fieldTileConstructible);
        fieldTileConstructible.getOwner().setCanBuildAnywhere(false);

        System.out.println("SUCCESS");
        System.out.println("New Owner is: " + fieldTileConstructible.getOwner().getName());
        //System.out.println(fieldTileConstructible.getOwner().getOwnedTiles());
    }

    /**
     * This method sets the boolean value true if a special action was used
     */
    public void useSpecialAction(){
        gameModel.Players.get(0).setSpecialActionUsed(true);
    }

    /**
     * This method sets the boolean value true if a farm special action was used
     */
    public void useFarmSpecialAction(){
        gameModel.Players.get(0).setFarmSpecialActionUsed(true);
        System.out.print("Uses Special Action: FARM");
    }

    /**
     * This method sets the boolean value true if an oasis special action was used
     */
    public void useOasisSpecialAction(){
        gameModel.Players.get(0).setOasisSpecialActionUsed(true);
        System.out.print("Uses Special Action: OASIS");
    }

    /**
     * Add one of each type of RuleCard into the specified argument "Deck"
     *
     * @param cardTypes
     */
    // This should fill all LLs of RuleCards with one RuleCard of each type, thus representing a Deck of RuleCards
    public void initializeRuleCardDeck(ArrayList<RuleCard> cardTypes){

        Set<RuleCard> addedCards = new HashSet<>(); // Set of added Cards
        while (cardTypes.size() < gameModel.ruleCardCount.get() && addedCards.size() < RuleCard.values().length) {
            RuleCard randomCard = RuleCard.getRandom();
            if (!addedCards.contains(randomCard)) { // making sure that there are no duplicates
                cardTypes.add(randomCard);
                addedCards.add(randomCard);
            }
        }
        System.out.println(cardTypes);
        // Same approach for RuleCards as for TerrainCards, but without the for loop
    }

    /**
     * This method checks the neighbors of the clicked Tile and adds them to a List
     * @param x  the x coordinate of the Tile
     * @param y the y coordinate of the Tile
     */
    public void neighborCheck(int x, int y) {

        List<FieldTile> neighborList = gameModel.Field[y][x].getNeighbors() ;
        if (y % 2 == 1) {

            neighborList.add(gameModel.Field[y-1][x]);

            if(x+1 < gameModel.Field.length){
                neighborList.add(gameModel.Field[y-1][x+1]);
            }
            if(x-1 >= 0 && x<gameModel.Field.length){
                neighborList.add(gameModel.Field[y][x-1]);
            }
            if(x+1 < gameModel.Field.length){
                neighborList.add(gameModel.Field[y][x+1]);
            }
            if(y+1 < gameModel.Field.length){
                neighborList.add(gameModel.Field[y+1][x]);
            }
            if(y+1 < gameModel.Field.length && x+1 < gameModel.Field.length){
                neighborList.add(gameModel.Field[y+1][x+1]);
            }
        }

        if (y % 2 == 0) {

            if(x-1 >=0 && y-1 >= 0){
                neighborList.add(gameModel.Field[y-1][x-1]);
            }
            if(y-1>=0){
                neighborList.add(gameModel.Field[y-1][x]);
            }
            if(x+1 < gameModel.Field.length){
                neighborList.add(gameModel.Field[y][x+1]);
            }
            if(x-1 >= 0){
                neighborList.add(gameModel.Field[y][x-1]);
            }
            if(x-1 >= 0 && y+1 < gameModel.Field.length){
                neighborList.add(gameModel.Field[y+1][x-1]);
            }
            if(y+1 < gameModel.Field.length){
                neighborList.add(gameModel.Field[y+1][x]);
            }
        }
    }


    /**
     * Checks whether this constructible tile is neighboring with another pre-owned tile
     */
    public boolean isNeighborOfSamePlayer(FieldTileConstructible fieldTileConstructible){
        boolean bool = false;
        // We check for all Owned Tiles of a Player
        for (int i = 0; i < gameModel.Players.get(0).getOwnedTiles().size(); i++) {

            FieldTileConstructible tempTile = (FieldTileConstructible)gameModel.Players.get(0).getOwnedTiles().get(i);
            //If the tile we are checking is of the same type of Tile and it's
                    bool = tempTile.getNeighbors().contains(fieldTileConstructible);
                    if(bool){
                        break;
                    }
        }
        return bool;
    }

    /**
     * adds a Location Tile to Player if valid
     * @param fieldTile the placed Tile
     */
    public void getTownLocationTile(FieldTileConstructible fieldTile){
        for(int i = 0; i < fieldTile.getNeighbors().size(); i++){
            if(fieldTile.getNeighbors().get(i).getType() == TileType.TOWN && !fieldTile.getNeighbors().get(i).getLocationTiles().isEmpty()){
                //System.out.println(fieldTile.getNeighbors().get(i).getLocationTiles());
                if(!gameModel.Players.get(0).getLocationTiles().contains(fieldTile.getNeighbors().get(i).getLocationTiles().get(0)) && !Objects.equals(fieldTile.getNeighbors().get(i).getLocationTiles().get(0), "NO MORE TILES")){
                    if(Objects.equals(fieldTile.getNeighbors().get(i).getLocationTiles().get(0), "FARM")){
                        gameModel.Players.get(0).setFarmSpecialAction(true);
                        gameModel.Players.get(0).getLocationTiles().add(fieldTile.getNeighbors().get(i).getLocationTiles().get(0));
                        fieldTile.getNeighbors().get(i).getLocationTiles().remove(0);
                        //System.out.println("Player Location Tiles: " + gameModel.Players.get(0).getLocationTiles());
                    }
                    if(Objects.equals(fieldTile.getNeighbors().get(i).getLocationTiles().get(0),"OASIS")){
                        gameModel.Players.get(0).setOasisSpecialAction(true);
                        gameModel.Players.get(0).getLocationTiles().add(fieldTile.getNeighbors().get(i).getLocationTiles().get(0));
                        //System.out.println("Player Location Tiles: " + gameModel.Players.get(0).getLocationTiles());
                        fieldTile.getNeighbors().get(i).getLocationTiles().remove(0);
                    }
                }
            }
        }
    }

    /**
     * Checks whether the player owns a tile of the same type as the hand
     */
    public boolean checkHand(){
        boolean bool = false;
        TerrainCard hand = gameModel.Players.get(0).getHand();
        List<FieldTile> playerOwnedTiles = gameModel.Players.get(0).getOwnedTiles(); //List of player owned tiles
        for(int i = 0; i < gameModel.Players.get(0).getOwnedTiles().size(); i++){
                FieldTileConstructible tempTile = (FieldTileConstructible) playerOwnedTiles.get(i);
                if (hand.getAssociatedTileType() == playerOwnedTiles.get(i).getType() && !tempTile.getHasBuilding()) {
                    bool = true;
                    break;
                }
        }
        //System.out.println("checkCard: " + bool);
        return bool;
    }

    /**
     * Checks whether there are any buildable tiles of the hand type left
     */
    public boolean hasBuildableTiles(){
        boolean bool = false;
        TerrainCard hand = gameModel.Players.get(0).getHand();
        List<FieldTileConstructible> terrainTiles = new ArrayList<>();
        for(int x = 0; x < gameModel.Field.length; x++){
            for(int y = 0; y < gameModel.Field[x].length; y++){
                if(gameModel.Field[y][x].getType() == hand.getAssociatedTileType()){
                    terrainTiles.add((FieldTileConstructible) gameModel.Field[y][x]);
                }
            }
        }
        for (FieldTileConstructible terrainTile : terrainTiles) {
            if (!terrainTile.getHasBuilding()) {
                bool = true;
                break;
            }
        }
        return bool;
    }

    /**
     * Checks whether the there are any neighbors of the hand type that the player can build on
     */
    public boolean checkBuildableNeighbors(){
        boolean bool = true;
        TerrainCard hand = gameModel.Players.get(0).getHand();
        List<FieldTile> playerOwnedTiles = gameModel.Players.get(0).getOwnedTiles();
        for(int i = 0; i < gameModel.Players.get(0).getOwnedTiles().size(); i++){
            for(int j = 0; j < playerOwnedTiles.get(i).getNeighbors().size(); j++){
                if(playerOwnedTiles.get(i).getNeighbors().get(j).isConstructible()) {
                    FieldTileConstructible tempTile = (FieldTileConstructible) playerOwnedTiles.get(i).getNeighbors().get(j);
                    if (!tempTile.getHasBuilding() && tempTile.getType() == hand.getAssociatedTileType()) {
                        bool = false;
                        break;
                    }
                }
            }
        }
        //System.out.println("checkBuildableNeighbors: " + bool);
        return bool;
    }

    /**
     * Updates the remaining houses for every player on game start
     */
    public void updateGameSettings() {
        for (int i = 0; i < gameModel.Players.size(); i++) {
            gameModel.Players.get(i).setRemainingHouses(gameModel.getMaxHousesPerPlayer());
        }
    }

    /**
     * Calculates the final scores on game end
     */
    public void calculateScores(){
        List<FieldTile> towns = new ArrayList<>(); // saves all towns in a list
        for(int x = 0; x < gameModel.Field.length; x++){
            for(int y = 0; y < gameModel.Field[x].length; y++){
                if(gameModel.Field[y][x].getType() == TileType.TOWN){
                    towns.add(gameModel.Field[y][x]);
                    if(gameModel.Field[y][x].getNeighbors().isEmpty()){
                        neighborCheck(x,y);
                    }
                }
            }
        }

        for (FieldTile town : towns) {
            for(int i = 0; i < gameModel.Players.size(); i++){
                for(int j = 0; j < town.getNeighbors().size(); j++){
                    if(town.getNeighbors().get(j).getOwner() == gameModel.Players.get(i)){
                        gameModel.Players.get(i).setScore(gameModel.Players.get(i).getScore() + 3); // if the player owns a neighboring tile score +3
                        break;
                    }
                }
            }
        }

        // goes through all active rulecards and calculates the score
        for(int i = 0; i < gameModel.RuleCardDeck.size(); i++){
            switch (gameModel.RuleCardDeck.get(i)){
                case LORD:
                    ruleCardsController.lord();
                    break;
                case MINER:
                    ruleCardsController.miner();
                    break;
                case FISHER:
                    ruleCardsController.fisher();
                    break;
                case HERMIT:
                    ruleCardsController.hermit();
                    break;
                case KNIGHT:
                    ruleCardsController.knight();
                    break;
                case TRADER:
                    ruleCardsController.trader();
                    break;
                case WORKER:
                    ruleCardsController.worker();
                    break;
                case PEASANT:
                    ruleCardsController.peasant();
                    break;
                case EXPLORER:
                    ruleCardsController.explorer();
                    break;
                default:
                    break;
            }

        }


        gameModel.Players.sort(Comparator.comparing(Player::getScore).reversed());
        addHighScore(new HighScore(gameModel.Players.get(0).getName(), gameModel.Players.get(0).getScore()));
    }

    /**
     * Saves the Highscore in a file that is created when nonexistent
     */
    public void saveHighscores() throws IOException {
        FXCollections.sort(gameModel.highScores, Comparator.comparing(HighScore::getScore).reversed());
        FileWriter writer = new FileWriter("HighScores.txt");
        for (HighScore highScore : gameModel.highScores) {
            writer.write(highScore.toString() + "\n");
        }
        writer.close();
    }

    /**
     * Loads Highscores on start and creates a file when it doesn't exist
     */
    public void loadHighscores() throws IOException {
        try{
            BufferedReader reader = new BufferedReader(new FileReader("HighScores.txt"));
            String line;
            while ((line = reader.readLine()) != null) {
                String[] highscores = line.split(": ");
                gameModel.highScores.add(new HighScore(highscores[0], Integer.parseInt(highscores[1])));
            }
        } catch (IOException e){
            System.out.print("NO FILE DETECTED, CREATING....");
            saveHighscores();
        }
    }


    /**
     * Adds a Highscore to the Highscore List
     */
    public void addHighScore(HighScore highScore){
        gameModel.highScores.add(highScore);
    }

    /**
     * Resets the game when switching to main menu
     */
    public void resetGame() {
        gameModel.isActive.set(false);
        gameModel.Turn.set(1);
        gameModel.Players.clear();
        gameModel.TerrainCardDeck.clear();
        gameModel.RuleCardDeck.clear();
    }

    /**
     * Opens this controller as a "Lobby" to the Network
     */
    public void HostNetworkPlay() {
        netWorker.host("DEFAULT");
    }

    /**
     * Fired when another player joins a game that is being hosted on this controller,
     * Creates a player in the host lobby
     * @return the Player created
     */

    public Player PlayerJoinHandler() {

        return addNetworkedPlayer("NetworkPlayer" + gameModel.Players.size(), Color.BLUE, netWorker.getLatestConnection());
    }

    /**
     * Attempts to join a networked game.
     * @return whether the attempted connection was successful
     */
    public boolean JoinNetworkPlay() {
        GameNetworkInterface connectedTo = netWorker.connect("DEFAULT");
        return connectedTo != null;
    }


    /**
     * Exports the current GameModel to all connected Games
     */
    public void ExportModel() {

        LazyModel packagedModel = new LazyModel(gameModel);

        netWorker.BroadcastModel(packagedModel);
    }

    /**
     * Check if it's our turn (Are we working with our network stub?)
     */
    private boolean NetworkCheckMyTurn() {
        System.out.println("Player attempting action has NI: " + gameModel.Players.get(0).getAssociatedNetworkInterface());
        System.out.println("Networker of Machine has NI: " + netWorker.selfReference);
        return (gameModel.Players.get(0).getAssociatedNetworkInterface().equals(netWorker.selfReference));
    }
}
