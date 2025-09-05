package ups.model;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;

/**
 * Constructible equivalent of the FieldTIle
 */

public class FieldTileConstructible extends FieldTile {

    private BooleanProperty hasBuilding;
    private final ScoreModel scoreModel;

    /**
     * Constructor of the class
     * @param constructorType the type
     */
    public FieldTileConstructible(TileType constructorType) {
        super(constructorType);
        scoreModel = new ScoreModel();
        hasBuilding = new SimpleBooleanProperty(false);
    }

    public BooleanProperty getBuildingProperty() {
        return hasBuilding;
    }

    public void setBuildingProperty(SimpleBooleanProperty occupied) {
        this.hasBuilding = occupied;
    }

    public boolean getHasBuilding() {
        return hasBuilding.get();
    }

    public void setHasBuilding(boolean hasBuilding) {
        this.hasBuilding.set(hasBuilding);
    }

    public ScoreModel getScoreModel() {
        return scoreModel;
    }

    @Override
    public void validateType(TileType checkType) { if (!checkType.isConstructible()) { throw new IllegalArgumentException("Non-Constructible Field Type given to FieldTileConstructible"); } }

    public Boolean isConstructible() {
        //Overridden here, we are by definition constructible
        return true;
    }

}
