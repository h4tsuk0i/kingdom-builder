package ups.gui;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Separator;
import javafx.scene.layout.*;
import javafx.util.Builder;
import ups.model.GameModel;
import ups.model.HighScore;
import ups.model.LanguageData;

/**
 * The game menu view
 * @author Lucas
 */
public class GameMenuViewBuilder implements Builder<Region> {

    private final Runnable sceneChangerOne;
    private final Runnable sceneChangerTwo;
    private final Runnable sceneChangerThree;
    private final GameModel gameModel;
    private final LanguageData languageData;

    /**
     * constructor of the class
     * @param sceneChangerOne runnable that initiates a scene change
     * @param sceneChangerTwo runnable that initiates a scene change
     * @param sceneChangerThree runnable that initiates a scene change
     * @param gameModel the game model
     * @param languageData the language data
     */
    public GameMenuViewBuilder(Runnable sceneChangerOne, Runnable sceneChangerTwo, Runnable sceneChangerThree, GameModel gameModel, LanguageData languageData) {

        this.sceneChangerOne = sceneChangerOne;
        this.sceneChangerTwo = sceneChangerTwo;
        this.sceneChangerThree = sceneChangerThree;
        this.gameModel = gameModel;
        this.languageData = languageData;
    }


        @Override
    public Region build() {
        BorderPane borderPane = new BorderPane();
        borderPane.setCenter(createButtons());
        borderPane.setRight(createScoreList());
        return borderPane;
    }

    /**
     * Options: Go to the options menue
     * Back to Title: return to the main page without saving the game
     * Return to Game: return to the game
     */
    private Node createButtons(){
        VBox vBox = new VBox();
        vBox.setId("main-bg-paper");
        vBox.setAlignment(Pos.CENTER);
        vBox.setSpacing(10);

        Label title = new Label("Game Menu");

        Separator sep = new Separator();
        Button options = new Button("Options");
        Button titleScreen = new Button("Back to Title");
        Button backToGame = new Button("Return To Game");


        vBox.setAlignment(Pos.CENTER);
        vBox.setSpacing(10);


        title.textProperty().bind(languageData.gameMenuTitleProperty());
        options.textProperty().bind(languageData.optionsStringProperty());
        titleScreen.textProperty().bind(languageData.returnToMainMenuProperty());
        backToGame.textProperty().bind(languageData.returnToGameProperty());

        options.setOnAction(e -> sceneChangerOne.run());
        titleScreen.setOnAction(e-> sceneChangerTwo.run());
        backToGame.setOnAction(e -> sceneChangerThree.run());


        vBox.getChildren().addAll(title, sep, options,titleScreen, backToGame);
        return vBox;
    }

    private Node createScoreList(){
        VBox vBox = new VBox();
        Label highScore = new Label("Highscores");
        highScore.setId("label-inGame");
        ListView<HighScore> highScoreListView = new ListView<>();

        vBox.setMaxSize(250,300);
        vBox.setSpacing(10);
        vBox.setTranslateY(300);
        vBox.setTranslateX(-75);
        vBox.setAlignment(Pos.CENTER);
        highScoreListView.setItems(gameModel.highScores);
        vBox.getChildren().addAll(highScore, highScoreListView);

        return vBox;
    }
}
