package ups.model;


import javafx.beans.InvalidationListener;
import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.image.ImageView;
import ups.controller.StartMenuController;

import java.io.Serializable;
import java.util.*;

/**
 * Class for the model of the game
 * @author Felix, Lucas
 */
public class GameModel implements Serializable {


    private StartMenuController startMenu;


    // name of the active Player
    private final StringProperty activePlayer = new SimpleStringProperty();

    // if the farm Special Action is active or not
    private final BooleanProperty activePlayerFarmSpecialAction = new SimpleBooleanProperty();

    // if the Oasis Special Action is active or not
    private final BooleanProperty activePlayerOasisSpecialAction = new SimpleBooleanProperty();

    // If the Player is an AI Player
    private final BooleanProperty isAi = new SimpleBooleanProperty();

    // false if the game has not started, true if it has
    public BooleanProperty isActive = new SimpleBooleanProperty(false);

    // true if you can't start the game, false if you can
    public BooleanProperty canStartGame = new SimpleBooleanProperty(true);

    // Amount of respective Terrain Cards in each Deck
    public int maxTerrainCard = 5;

    // How many Houses each player has
    public IntegerProperty maxHousesPerPlayer = new SimpleIntegerProperty(40);

    // The Turn the game is on
    public IntegerProperty Turn;

    // How many houses can be built per turn
    public IntegerProperty HousesPerTurn = new SimpleIntegerProperty(3);

    // The field, as an array of FieldTile objects
    public FieldTile[][] Field;

    // All Players as Player Objects in an array
    //public ObservableList<Player> Players;
    public ObservableList<Player> Players;

    // All Constructible Tiles are "Terrain Cards" (Gelaendekarten)
    public ObservableList<TerrainCard> TerrainCardDeck;

    // All Rule Cards as a deck, accessed when constructing a game by getting the first three
    public ArrayList<RuleCard> RuleCardDeck;

    public IntegerProperty ruleCardCount;

    // List of Highscores
    public ObservableList<HighScore> highScores = FXCollections.observableArrayList();

    // One GameModel is a "New game", this can potentially be used to easily insert saving/loading architecture later
    public GameModel() {
        // The Round the game is in
        Turn = new SimpleIntegerProperty(1);

        // The Amount of Rulecards
        ruleCardCount = new SimpleIntegerProperty(RuleCard.values().length);

        // The Field, as an Array of FieldTiles
        Field = new FieldTile[20][20];

        // The "Queue" of Players
        Players = FXCollections.observableArrayList();

        // The "Deck" of TerrainCards
        TerrainCardDeck = FXCollections.observableArrayList();

        // The "Deck" of Rule Cards
        RuleCardDeck = new ArrayList<>();

        // The three drawn Rule Cards at the start of a match
    }

    public IntegerProperty getTurn(){
        return Turn;
    }

    public void setTurn(int turn){this.Turn.set(turn);}

    public int getHousesPerTurn() {
        return HousesPerTurn.get();
    }

    public IntegerProperty housesPerTurnProperty() {
        return HousesPerTurn;
    }

    public void setHousesPerTurn(int housesPerTurn) {
        this.HousesPerTurn.set(housesPerTurn);
    }

    public BooleanProperty isActiveProperty() {
        return isActive;
    }

    public int getMaxHousesPerPlayer() {
        return maxHousesPerPlayer.get();
    }

    public IntegerProperty maxHousesPerPlayerProperty() {
        return maxHousesPerPlayer;
    }

    public void setMaxHousesPerPlayer(int maxHousesPerPlayer) {
        this.maxHousesPerPlayer.set(maxHousesPerPlayer);
    }

    public int getPlayerCount() { return Players.size(); }

    public String getActivePlayer() {
        return activePlayer.get();
    }

    public StringProperty activePlayerProperty() {
        return activePlayer;
    }

    public void setActivePlayer(String activePlayer) {
        this.activePlayer.set(activePlayer);
    }

    public boolean isActivePlayerFarmSpecialAction() {
        return activePlayerFarmSpecialAction.get();
    }

    public BooleanProperty activePlayerFarmSpecialActionProperty() {
        return activePlayerFarmSpecialAction;
    }

    public void setActivePlayerFarmSpecialAction(boolean activePlayerFarmSpecialAction) {
        this.activePlayerFarmSpecialAction.set(activePlayerFarmSpecialAction);
    }

    public boolean isActivePlayerOasisSpecialAction() {
        return activePlayerOasisSpecialAction.get();
    }

    public BooleanProperty activePlayerOasisSpecialActionProperty() {
        return activePlayerOasisSpecialAction;
    }

    public void setActivePlayerOasisSpecialAction(boolean activePlayerOasisSpecialAction) {
        this.activePlayerOasisSpecialAction.set(activePlayerOasisSpecialAction);
    }

    public boolean isIsAi() {
        return isAi.get();
    }

    public BooleanProperty isAiProperty() {
        return isAi;
    }

    public void setIsAi(boolean isAi) {
        this.isAi.set(isAi);
    }
}
