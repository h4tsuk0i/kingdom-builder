package ups.gui;


import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;
import ups.controller.GameController;
import ups.model.GameModel;
import ups.model.HighScore;
import ups.model.LanguageData;

/**
 * The End Game View
 * @author Lucas
 */

public class EndGameViewBuilder implements Builder<Region> {

    private final Runnable sceneChanger;
    private final GameModel gameModel;
    private final GameController gameController;
    private final LanguageData languageData;

    /**
     * Constructor of the class
     * @param sceneChanger runnable that initiates a scene changer
     * @param gameModel the game model
     * @param gameController the game controller
     * @param languageData the language data
     */
    public EndGameViewBuilder(Runnable sceneChanger, GameModel gameModel, GameController gameController, LanguageData languageData) {
        this.sceneChanger = sceneChanger;
        this.gameModel = gameModel;
        this.gameController = gameController;
        this.languageData = languageData;
    }


    public Region build() {
        VBox vBox = new VBox();
        HBox hBox = new HBox();
        HBox playerBox = new HBox();
        ListView<HighScore> listView = new ListView<>();
        Label highScores = new Label("Highscores:");
        Label endGameLabel = new Label("GAME OVER");
        Separator sep = new Separator();
        Button toMainMenu = new Button("To Main Menu");
        Label winner = new Label("Winner: ");
        Label player = new Label(gameModel.Players.get(0).getName() + ": " + gameModel.Players.get(0).getScore());

        listView.setItems(gameModel.highScores);
        playerBox.getChildren().addAll(winner, player);
        playerBox.setAlignment(Pos.CENTER);
        hBox.getChildren().add(listView);
        hBox.setMaxSize(150, 150);
        vBox.setAlignment(Pos.CENTER);
        listView.setEditable(false);
        endGameLabel.textProperty().bind(languageData.gameOverProperty());
        toMainMenu.textProperty().bind(languageData.returnToMainMenuProperty());
        vBox.setSpacing(20);

        toMainMenu.setOnAction(e -> {
            gameController.resetGame();
            sceneChanger.run();
        });

        vBox.getChildren().addAll(endGameLabel, sep, playerBox,highScores,hBox ,toMainMenu);
        return vBox;
    }

}
