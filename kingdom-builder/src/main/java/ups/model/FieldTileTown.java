package ups.model;

/**
 * Extension to FieldTile in case its a town
 * @author Felix
 */
public class FieldTileTown extends FieldTile {

    private TownType townType;

    /**
     * Constructor of the class
     * @param constructorType the type
     * @param townType the town type
     */
    public FieldTileTown(TileType constructorType, TownType townType) {
        super(constructorType);
        this.townType = townType;
    }

    @Override
    public void validateType(TileType checkType) {
        if (checkType.isConstructible()) { throw new IllegalArgumentException("Constructible Field Type given to FieldTileTown"); }
    }

    public TownType getTown() {
        return townType;
    }

    public void setTown(TownType town) {
        this.townType = town;
    }



}
