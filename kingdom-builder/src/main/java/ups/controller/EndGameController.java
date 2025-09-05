package ups.controller;

import javafx.scene.layout.Region;
import javafx.util.Builder;
import ups.gui.EndGameViewBuilder;
import ups.gui.Gui;
import ups.model.GameModel;
import ups.model.LanguageData;

/**
 * Controller of the Game Over Screen
 * @author Lucas
 */

public class EndGameController {

    private final GameModel gameModel;
    private final GameController gameController;
    private final LanguageData languageData;
    private final Gui gui;
    private final Builder<Region> viewBuilder;

    /**
     * Constructor of the EndGameController
     * @param gameModel the game model
     * @param gameController the game controller
     * @param languageData the language data
     * @param gui the application
     */

    public EndGameController(GameModel gameModel, GameController gameController, LanguageData languageData, Gui gui){
        this.gameModel = gameModel;
        this.gameController = gameController;
        this.languageData = languageData;
        this.gui = gui;
        viewBuilder = new EndGameViewBuilder(this::sceneChanger, gameModel, gameController,languageData);
    }
    /**
     * Switches scene to main menu
     */
    private void sceneChanger(){
        gameController.resetGame();
        gui.switchToMainMenu();
    }

    /**
     * Gets the view
     * @return the view
     */
    public Region getView(){
        return viewBuilder.build();
    }
}
