package ups.model;

import javafx.beans.property.*;
import javafx.scene.paint.Color;

import java.io.Serializable;
import java.rmi.Remote;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Class for the player
 * @author Felix, Lucas
 */
public class Player implements Serializable {

    // More Memory-Efficient to have a bunch of private parameters
    // Plus we get the added benefit of Getter/Setter logic?

    private UUID uuid;
    private StringProperty name;
    private final ObjectProperty<Color> color;
    private IntegerProperty remainingHouses = new SimpleIntegerProperty(40);
    private final IntegerProperty score = new SimpleIntegerProperty(0);
    private final BooleanProperty farmSpecialAction = new SimpleBooleanProperty(true);
    private final BooleanProperty oasisSpecialAction = new SimpleBooleanProperty(true);
    private boolean oasisSpecialActionUsed;
    private boolean farmSpecialActionUsed;
    private boolean specialActionUsed;
    private final BooleanProperty isAI = new SimpleBooleanProperty(false);
    private final IntegerProperty HousesConstructed = new SimpleIntegerProperty(0);
    private ObjectProperty<TerrainCard> hand = new SimpleObjectProperty<>();
    private boolean canBuildAnywhere = true;
    private final List<FieldTile> ownedTiles = new ArrayList<>();
    private final List<String> locationTiles = new ArrayList<>();
    public Remote associatedNetworkInterface = null;



    // Boilerplate for Getter/Setter logic

    /**
     * Constructor of the class
     * @param name the name
     * @param color the color
     */
    public Player(String name, Color color) {
        this.name = new SimpleStringProperty(name);
        this.color = new SimpleObjectProperty<>(color);
        uuid = UUID.randomUUID();

    }

    public boolean isNetworked() {
        return networked.get();
    }

    public UUID getUuid() {
        return uuid;
    }

    public void setUuid(UUID uuid) {
        this.uuid = uuid;
    }

    public StringProperty getNameProperty() {
        return name;
    }

    public void setNameProperty(StringProperty name) {
        this.name = name;
    }

    public String getName() {
        return name.getValue();
    }

    public void setName(String name) {
        this.name.set(name);
    }


    public ObjectProperty<Color> getColorProperty() {
        return color;}

    public Color getColor(){
        return color.get();
    }

    public int getRemainingHouses() {
        return remainingHouses.get();
    }

    public void setRemainingHouses(int remainingHouses) {
        this.remainingHouses.set(remainingHouses);
    }

    public IntegerProperty getRemainingHousesProperty() {
        return remainingHouses;
    }

    public void setRemainingHousesProperty(SimpleIntegerProperty remainingHouses) {
        this.remainingHouses = remainingHouses;
    }

    public TerrainCard getHand() {
        return hand.get();
    }

    public void setHand(TerrainCard hand) {
        this.hand.setValue(hand);
    }

    public ObjectProperty<TerrainCard> getHandProperty() {
        return hand;
    }

    public void setHandProperty(ObjectProperty<TerrainCard> hand) {
        this.hand = hand;
    }

    public int getHousesConstructed() {
        return HousesConstructed.get();
    }

    public IntegerProperty housesConstructedProperty() {
        return HousesConstructed;
    }

    public void setHousesConstructed(int housesConstructed) {
        this.HousesConstructed.set(housesConstructed);
    }

    public void setScore(int score){
        this.score.set(score);
    }

    public int getScore(){
        return score.get();
    }

    public List<FieldTile> getOwnedTiles() {
        return ownedTiles;
    }

    public boolean canBuildAnywhere() {
        return canBuildAnywhere;
    }

    public void setCanBuildAnywhere(boolean canBuildAnywhere) {
        this.canBuildAnywhere = canBuildAnywhere;
    }

    public boolean hasFarmSpecialAction() {
        return farmSpecialAction.get();
    }

    public BooleanProperty farmSpecialActionProperty() {
        return farmSpecialAction;
    }

    public void setFarmSpecialAction(boolean farmSpecialAction) {
        this.farmSpecialAction.set(farmSpecialAction);
    }

    public boolean hasSpecialActionUsed() {
        return specialActionUsed;
    }

    public void setSpecialActionUsed(boolean specialActionUsed) {
        this.specialActionUsed = specialActionUsed;
    }

    public List<String> getLocationTiles() {
        return locationTiles;
    }

    public boolean hasOasisSpecialAction() {
        return oasisSpecialAction.get();
    }

    public BooleanProperty oasisSpecialActionProperty() {
        return oasisSpecialAction;
    }

    public void setOasisSpecialAction(boolean oasisSpecialAction) {
        this.oasisSpecialAction.set(oasisSpecialAction);
    }

    public boolean hasOasisSpecialActionUsed() {
        return oasisSpecialActionUsed;
    }

    public void setOasisSpecialActionUsed(boolean oasisSpecialActionUsed) {this.oasisSpecialActionUsed = oasisSpecialActionUsed;}

    public boolean hasFarmSpecialActionUsed() {
        return farmSpecialActionUsed;
    }



    public BooleanProperty networkedProperty() {return networked;}

    public void setNetworked(boolean networked) {this.networked.set(networked);}

    private final BooleanProperty networked = new SimpleBooleanProperty(false);

    public void setFarmSpecialActionUsed(boolean farmSpecialActionUsed) {this.farmSpecialActionUsed = farmSpecialActionUsed; }

    public boolean isAI() {
        return isAI.get();
    }

    public BooleanProperty isAIProperty() {
        return isAI;
    }

    public Remote getAssociatedNetworkInterface() { return associatedNetworkInterface; }

    public void setAssociatedNetworkInterface(Remote associatedNetworkInterface) { this.associatedNetworkInterface = associatedNetworkInterface; }


}
