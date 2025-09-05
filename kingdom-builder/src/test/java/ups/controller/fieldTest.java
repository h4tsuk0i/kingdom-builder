package ups.controller;
import org.junit.jupiter.api.BeforeEach;
import ups.map;
import ups.model.*;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

//@ExtendWith(ApplicationExtension.class)
public class fieldTest {

    GameModel testGameModel = new GameModel();
    LanguageData testlanguageData = new LanguageData();
    GameController testGameController = new GameController(null, testGameModel, testlanguageData);

    @BeforeEach
    public void setup() {
        GameModel testGameModel = new GameModel();
        GameController testGameController = new GameController(null, testGameModel, testlanguageData);
    }

    @Test
    public void TestCorrectInitialization() {
        assertDoesNotThrow(() -> {
            testGameController.loadField(testGameModel.Field, map.fieldTypes);
        });
    }

    @Test
    public void TestCorrectEqualInitialization() {
        assertEquals(testGameController.loadField(testGameModel.Field, map.fieldTypes), testGameController.loadField(testGameModel.Field, map.fieldTypes));
    }

}
