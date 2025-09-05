package ups.model;

import java.io.Serializable;

/**
 * Class to create a Highscore
 * @author Lucas
 */

public class HighScore implements Serializable {
    String name;
    int score;

    /**
     * Constructor of the class
     * @param name the name
     * @param score the score
     */

    public HighScore(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public Integer getScore() {
        return score;
    }

    @Override
    public String toString() {
        return name + ": " + score;
    }
}
