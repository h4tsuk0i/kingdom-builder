package ups.gui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import ups.controller.*;
import ups.model.*;


/**
 * Starting point of the JavaFX GUI
 */
public class Gui extends Application {


    private StartMenuController startMenu;


    private Scene scene;

    private OptionsController options;
    private GameMenuController gameMenu;
    private GameController gameController;
    private MainMenuController mainMenu;
    private EndGameController endGame;
    private RuleCardsController ruleCardsController;
    private MultiplayerMenuController multiplayerMenu;

    private final GameModel gameModel = new GameModel();
    private final LanguageData languageData = new LanguageData();
    private final OptionsModel optionsModel = new OptionsModel();

    /**
     * This method is called by the Application to start the GUI.
     * @param mainStage The initial root stage of the application.
     */
    @Override
    public void start(Stage mainStage) {

        mainStage.setTitle("Undead Power Struggle"); // sets Title

        options = new OptionsController(this, languageData, optionsModel, gameModel);

        mainMenu = new MainMenuController(gameModel,languageData,this);

        gameController = new GameController(this, gameModel, languageData);

        multiplayerMenu = new MultiplayerMenuController(gameModel, gameController, languageData, this);

        gameMenu = new GameMenuController(this,languageData, gameController, gameModel);

        endGame = new EndGameController(gameModel,gameController,languageData,this);

        ruleCardsController = new RuleCardsController(gameModel, gameController);

        startMenu = new StartMenuController(this, languageData, gameController, gameModel);



        ImageHandler.getInstance();

        scene = new Scene(new VBox(), 1680, 920);

        scene.setRoot(mainMenu.getView());
        mainStage.setScene(scene);
        scene.getStylesheets().add("stylesheet_default.css");
        mainStage.show();
    }

    public void switchToStartMenu() { scene.setRoot(startMenu.getView()); }


    public void switchToOptionsMenu(){
        scene.setRoot(options.getView());
    }

    public void switchToGameMenu(){
        scene.setRoot(gameMenu.getView());
    }

    public void switchToGameField(){
        scene.setRoot(gameController.getView());
    }

    public void switchToEndGame(){
        scene.setRoot(endGame.getView());
    }

    public void switchToMainMenu(){
        scene.setRoot(mainMenu.getView());
    }

    public void switchToMultiplayerMenu() { scene.setRoot(multiplayerMenu.getView());}

    public void switchThemeDefault() {
        scene.getStylesheets().remove("stylesheet_blood.css");
        scene.getStylesheets().add("stylesheet_default.css");
    }
    public void switchThemeHorror() {
        scene.getStylesheets().remove("stylesheet_default.css");
        scene.getStylesheets().add("stylesheet_blood.css");
    }

    /**
     * The entry point of the GUI application.
     *
     * @param args The command line arguments passed to the application
     */
    public static void main(String[] args) {
        launch(args);
    }
}



