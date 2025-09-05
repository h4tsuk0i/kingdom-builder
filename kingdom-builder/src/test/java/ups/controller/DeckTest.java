package ups.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ups.model.GameModel;
import ups.model.LanguageData;
import ups.model.TerrainCard;

import java.util.ArrayList;
import java.util.EnumSet;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeckTest {


    GameModel testGameModel = new GameModel();
    LanguageData testLanguageData = new LanguageData();
    GameController testGameController = new GameController(null, testGameModel, testLanguageData);


    @BeforeEach
    public void setup() {
        GameModel testGameModel = new GameModel();
        GameController testGameController = new GameController(null, testGameModel, testLanguageData);
    }

    @Test
    public void TestCorrectInit() {
        testGameController.initializeTerrainCardDeck(testGameModel.TerrainCardDeck);
        assertEquals(testGameModel.TerrainCardDeck.size(), (EnumSet.allOf(TerrainCard.class).size())* testGameModel.maxTerrainCard);
    }


}
