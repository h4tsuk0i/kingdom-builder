package ups.gui;

import javafx.application.Platform;
import javafx.beans.property.BooleanProperty;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.util.Builder;
import ups.model.LanguageData;

public class MultiplayerMenuViewBuilder implements Builder {

    private final Runnable sceneChangerOne;
    private final Runnable sceneChangerTwo;
    private final Runnable sceneChangerThree;
    private final LanguageData languageData;
    private final BooleanProperty isConnected;

    /**
     * constructor of the main menu view
     */
    public MultiplayerMenuViewBuilder(Runnable sceneChangerOne, Runnable sceneChangerTwo, Runnable sceneChangerThree, LanguageData languageData, BooleanProperty isConnected) {
        this.sceneChangerOne = sceneChangerOne;
        this.sceneChangerTwo = sceneChangerTwo;
        this.sceneChangerThree = sceneChangerThree;
        this.languageData = languageData;
        this.isConnected = isConnected;

    }

    @Override
    public Object build() {
        BorderPane borderPane = new BorderPane();
        borderPane.setCenter(multiplayerMenuContent());
        return borderPane;

    }

    private Region multiplayerMenuContent() {
        VBox vBox = new VBox();
        //set ID to VBox for styling
        vBox.setId("main-bg-paper");

        Label title = new Label("Press the Button Below to look for a game");


        Separator separator = new Separator();
        Button returnToMain = new Button("Back to Main");
        Button search = new Button("Search");

        // TODO:
        // Localize this pls
        /*
        hostGame.textProperty().bind(languageData.newGameProperty());
        joinGame.textProperty().bind(languageData.optionsStringProperty());
        returnToMain.textProperty().bind(languageData.endGameStringProperty());
        */

        vBox.setAlignment(Pos.CENTER);
        vBox.setSpacing(10);

        // Does not fire, probably garbagecollected?
        isConnected.addListener((observable, oldValue, newValue) -> {title.textProperty().set("Game Found, waiting for host to start...");});

        returnToMain.setOnAction(e -> sceneChangerThree.run());

        search.setOnAction(e -> {sceneChangerOne.run(); });

        vBox.getChildren().addAll(title, separator, search, returnToMain);
        return vBox;
    }
}
