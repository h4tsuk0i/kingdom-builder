package ups.controller;



import javafx.scene.layout.Region;
import javafx.util.Builder;
import ups.gui.Gui;
import ups.gui.MainMenuViewBuilder;
import ups.model.GameModel;
import ups.model.LanguageData;


/**
 * Controller of the main Menu
 */

public class MainMenuController {
    private final Builder<Region> viewBuilder;
    private final GameModel gameModel;
    private final LanguageData languageData;
    private final Gui gui;

    /**
     * Constructor of the class
     * @param gameModel the game model
     * @param languageData the language data
     * @param gui the application
     */
    public MainMenuController(GameModel gameModel, LanguageData languageData, Gui gui) {
        this.gameModel = gameModel;
        this.languageData = languageData;
        this.gui = gui;
        viewBuilder = new MainMenuViewBuilder(this::changeSceneOne, this::changeSceneTwo, this::changeSceneThree,languageData);
    }

    /**
     * this method switches to the start menu view
     */
    private void changeSceneOne() {gui.switchToStartMenu();}

    /**
     * this method switches to the options view
     */
    private void changeSceneTwo() {gui.switchToOptionsMenu();}

    /**
     * this method switches to the multiplayer view
     */
    private void changeSceneThree() {gui.switchToMultiplayerMenu();}

    /**
     * Gets the view
     * @return the view
     */
    public Region getView(){
        return viewBuilder.build();
    }

}
