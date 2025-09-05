package ups.controller;

import javafx.scene.layout.Region;
import javafx.util.Builder;
import ups.gui.GameMenuViewBuilder;
import ups.gui.Gui;
import ups.model.GameModel;
import ups.model.LanguageData;


/**
 * Controller of the game menu
 */
public class GameMenuController {


    private final Gui gui;
    private final LanguageData languageData;
    private final Builder<Region> viewBuilder;
    private final GameController gameController;
    private final GameModel gameModel;
    /**
     * constructor of the game menu
     * @param gui the current application
     * @param languageData the language data
     * @param gameController the game controller
     * @param gameModel the game model
     */

    public GameMenuController(Gui gui, LanguageData languageData, GameController gameController, GameModel gameModel) {
        this.gui = gui;
        this.languageData = languageData;
        viewBuilder = new GameMenuViewBuilder(this::changeToOptionsMenu, this::changeToMainMenu, this::changeBackToGame, gameModel ,languageData);
        this.gameController = gameController;
        this.gameModel = gameModel;
    }

    /**
     * Switches scene to options
     */
    private void changeToOptionsMenu() {gui.switchToOptionsMenu();}

    /**
     * Switches scene to main menu
     */
    private void changeToMainMenu() {
        gameController.resetGame();
        gui.switchToMainMenu();
    }

    /**
     * Switches scene to the game field
     */
    private void changeBackToGame() {
        gui.switchToGameField();
    }

    /**
     * Gets the view
     */
    public Region getView(){
        return viewBuilder.build();
    }
}
