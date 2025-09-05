package ups.model;

/**
 * Class used for calculating scores
 * @author Lucas
 */

public class ScoreModel {

    private boolean water = false;
    private boolean mountain = false;

    public boolean getWater() {
        return water;
    }

    public void setWater(boolean water) {
        this.water = water;
    }

    public boolean getMountain() {
        return mountain;
    }

    public void setMountain(boolean mountain) {
        this.mountain = mountain;
    }

}
