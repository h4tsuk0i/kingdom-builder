package ups.controller;


import javafx.animation.PauseTransition;
import javafx.scene.layout.Region;
import javafx.util.Builder;
import javafx.util.Duration;
import ups.gui.Gui;
import ups.gui.StartMenuViewBuilder;
import ups.model.GameModel;
import ups.model.LanguageData;

/**
 * Controller of the Start Menu
 * @author Lucas
 */


public class StartMenuController {

    private final GameModel gameModel;
    private final LanguageData languageData;
    private final GameController gameController;
    private final Gui gui;
    private final Builder<Region> viewBuilder;

    /**
     * Constructor of the class
     * @param gui the application
     * @param languageData the language data
     * @param gameController the game controller
     * @param gameModel the game model
     */
    public StartMenuController(Gui gui, LanguageData languageData, GameController gameController, GameModel gameModel) {
        this.gui = gui;
        this.languageData = languageData;
        this.gameController = gameController;
        viewBuilder = new StartMenuViewBuilder(this::startGame, this::changeSceneTwo, this::checkGameStart, this::startNetworkedGame, languageData, gameModel, gameController);
        this.gameModel = gameModel;
    }

    /**
     * this method switches to the game view and initializes the game
     */
    private void startGame() {
        gameController.startGame();
        gui.switchToGameField();
        PauseTransition p = new PauseTransition(Duration.seconds(2));
        p.setOnFinished(e -> gameController.firstTurnAI());
        p.play();
    }

    private void startNetworkedGame() {
        gameController.startGame();
        gui.switchToGameField();
        PauseTransition p = new PauseTransition(Duration.seconds(2));
        p.setOnFinished(e -> gameController.firstTurnAI());
        p.play();
    }
    /**
     * this method switches to the main menu
     */
    private void changeSceneTwo(){
        gameController.resetGame();
        gui.switchToMainMenu();
    }

    /**
     * Gets the view
     */
    public Region getView(){
        this.gameController.HostNetworkPlay();
        return viewBuilder.build();
    }

    /**
     * Checks if the game can be started
     */
    public void checkGameStart(){
        gameModel.canStartGame.set(gameModel.Players.size() < 2 || gameModel.getMaxHousesPerPlayer() > 332 / gameModel.Players.size() || gameModel.getHousesPerTurn() > gameModel.getMaxHousesPerPlayer());
    }

}