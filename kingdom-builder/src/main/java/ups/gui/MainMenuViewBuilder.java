package ups.gui;


import javafx.application.Platform;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;
import ups.model.LanguageData;

/**
 * The Main Menu View
 * @author Lucas
 */


public class MainMenuViewBuilder implements Builder<Region> {

    private final Runnable sceneChangerOne;
    private final Runnable sceneChangerTwo;
    private final Runnable sceneChangerThree;
    private final LanguageData languageData;



    @Override
    public Region build() {
        BorderPane borderPane = new BorderPane();
        borderPane.setCenter(mainMenuContent());
        return borderPane;
    }

    /**
     * Constructor of the class
     * @param sceneChangerOne runnable that initiates a scene change
     * @param sceneChangerTwo runnable that initiates a scene change
     * @param sceneChangerThree runnable that initiates a scene change
     * @param languageData the language data
     */
    public MainMenuViewBuilder(Runnable sceneChangerOne, Runnable sceneChangerTwo, Runnable sceneChangerThree, LanguageData languageData) {
        this.sceneChangerOne = sceneChangerOne;
        this.sceneChangerTwo = sceneChangerTwo;
        this.sceneChangerThree = sceneChangerThree;
        this.languageData = languageData;
    }

    private Region mainMenuContent() {
        VBox vBox = new VBox();
        //set ID to VBox for styling
        vBox.setId("main-bg-paper");

        Label title = new Label("Undead Power Struggle");

        Separator separator = new Separator();
        Button newGame = new Button("New game");
        Button options = new Button("Options");
        Button endGame = new Button("End Game");
        Button multiplayer = new Button("Multiplayer");


        newGame.textProperty().bind(languageData.newGameProperty());
        options.textProperty().bind(languageData.optionsStringProperty());
        // TODO: Localize
        //multiplayer.textProperty().bind(languageData.multiplayerStringProperty());
        endGame.textProperty().bind(languageData.endGameStringProperty());

        vBox.setAlignment(Pos.CENTER);
        vBox.setSpacing(10);

        newGame.setOnAction(e -> sceneChangerOne.run());
        options.setOnAction(e -> sceneChangerTwo.run());
        multiplayer.setOnAction(e -> sceneChangerThree.run());
        endGame.setOnAction(event -> Platform.exit());

        vBox.getChildren().addAll(title, separator, newGame, options, multiplayer, endGame);
        return vBox;
    }


}
