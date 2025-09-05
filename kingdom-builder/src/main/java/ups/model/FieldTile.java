package ups.model;

import javafx.beans.InvalidationListener;
import javafx.beans.Observable;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleObjectProperty;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Class for the non constructible tiles
 * @author Felix, Lucas
 */
public class FieldTile implements Observable, Serializable {
    private ObjectProperty<TileType> type = new SimpleObjectProperty<TileType>();
    private final List<String> locationTiles = new ArrayList<>();
    //Hardcoded here, we are never constructible
    private BooleanProperty constructible;
    private ObjectProperty<Player> Owner = new SimpleObjectProperty<Player>();
    private final List<FieldTile> neighbors = new ArrayList<FieldTile>();


    /**
     * The Constructor of the class
     * @param constructorType the type
     */

    public FieldTile(TileType constructorType) {
        validateType(constructorType);
        this.type.set(constructorType);
    }

    @Override
    public void addListener(InvalidationListener listener) {

    }

    @Override
    public void removeListener(InvalidationListener listener) {

    }



    public void validateType(TileType checkType) {
        constructible = new SimpleBooleanProperty(false);
        if (checkType.isConstructible()) { throw new IllegalArgumentException("Constructible Field Type given to FieldTile"); }

    }

    public Boolean isConstructible() {
        return false;
    }

    public BooleanProperty constructibleProperty() {return constructible;}

    public TileType getType() {
        return type.get();
    }

    public void setType(TileType newType) {
        this.type.set(newType);
    }

    public void setOwnerProperty(ObjectProperty<Player> newOwner) {
        this.Owner = newOwner;
    }

    public ObjectProperty<Player> getOwnerProperty() {
        return Owner;
    }


    public ObjectProperty<TileType> getTypeProperty() {
        return type;
    }

    public void setTypeProperty(ObjectProperty<TileType> newtype) {
        this.type = newtype;
    }

    public void setOwner(Player newOwner) {
        this.Owner.set(newOwner);
    }

    public Player getOwner() {
        return Owner.getValue();
    }

    public List<FieldTile> getNeighbors() {
        return neighbors;
    }

    public List<String> getLocationTiles() {
        return locationTiles;
    }
}
