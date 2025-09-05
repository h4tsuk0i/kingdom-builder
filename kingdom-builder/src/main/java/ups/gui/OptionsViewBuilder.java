package ups.gui;


import javafx.beans.property.StringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.Builder;
import ups.model.GameModel;
import ups.model.LanguageData;
import ups.model.OptionsModel;

/**
 * The view of the option screen
 * @author Lucas
 */
public class OptionsViewBuilder implements Builder<Region> {

    private final Runnable mainMenuSceneChanger;
    private final Runnable gameMenuSceneChanger;
    private final Runnable saveChanges;
    private final OptionsModel optionsModel;
    private final LanguageData languageData;
    private final GameModel gameModel;



    @Override
    public Region build() {
        BorderPane borderPane = new BorderPane();
        borderPane.setCenter(createOptionButtons(optionsModel.languageProperty(), optionsModel.themeProperty()));
        return borderPane;
    }

    /**
     *  Constructor of the class
     * @param mainMenuSceneChanger runnable that initiates a scene change
     * @param gameMenuSceneChanger runnable that initiates a scene change
     * @param saveChanges runnable that applies the changes
     * @param optionsModel the options model
     * @param languageData the language data
     * @param gameModel the game model
     */
    public OptionsViewBuilder(Runnable mainMenuSceneChanger, Runnable gameMenuSceneChanger, Runnable saveChanges, OptionsModel optionsModel, LanguageData languageData, GameModel gameModel) {
        this.mainMenuSceneChanger = mainMenuSceneChanger;
        this.gameMenuSceneChanger = gameMenuSceneChanger;
        this.optionsModel = optionsModel;
        this.saveChanges = saveChanges;
        this.languageData = languageData;
        this.gameModel = gameModel;
    }

    private Node createOptionButtons(StringProperty selectedLanguage, StringProperty selectedTheme){
        VBox vBox = new VBox();

        //set ID to VBox for styling
        vBox.setId("main-bg-paper");
        Label title = new Label("Options");
        Label languageLbl = new Label("Language: ");
        Label theme = new Label("Theme: ");
        Button saveChangesButton = new Button("Save Changes");

        ObservableList<String> languages = FXCollections.observableArrayList("English", "German");
        ObservableList<String> themes = FXCollections.observableArrayList("Default", "Horror");
        final ComboBox<String> languageComboBox = new ComboBox<>(languages);
        final ComboBox<String> themeComboBox = new ComboBox<>(themes);
        HBox languageBox = new HBox();
        HBox themeBox = new HBox();

        vBox.setAlignment(Pos.CENTER);
        vBox.setSpacing(10);



        selectedLanguage.bindBidirectional(languageComboBox.valueProperty());
        selectedTheme.bindBidirectional(themeComboBox.valueProperty());
        title.textProperty().bind(languageData.optionsStringProperty());
        languageLbl.textProperty().bind(languageData.languageProperty());
        theme.textProperty().bind(languageData.themeProperty());
        saveChangesButton.textProperty().bind(languageData.saveChangesProperty());


        languageComboBox.getSelectionModel().selectFirst();
        languageBox.setAlignment(Pos.CENTER);
        languageBox.setSpacing(5);
        languageBox.getChildren().addAll(languageLbl, languageComboBox);

        themeComboBox.getSelectionModel().selectFirst();
        themeBox.setAlignment(Pos.CENTER);
        themeBox.setSpacing(5);
        themeBox.getChildren().addAll(theme, themeComboBox);


        saveChangesButton.setOnAction(e -> saveChanges.run());

        vBox.getChildren().addAll(title,languageBox, themeBox, saveChangesButton, sceneChangerButtons());
        return vBox;
    }

    private Node sceneChangerButtons(){

        VBox hBox = new VBox();
        Button gameMenu = new Button("Game Menu");
        Button mainMenu = new Button("Return to Main Menu");

        gameMenu.visibleProperty().bind(gameModel.isActiveProperty());
        hBox.setAlignment(Pos.CENTER);
        hBox.setSpacing(25);
        mainMenu.textProperty().bind(languageData.returnToMainMenuProperty());
        gameMenu.textProperty().bind(languageData.toGameMenuProperty());

        mainMenu.setOnAction(e -> mainMenuSceneChanger.run());
        gameMenu.setOnAction(e -> gameMenuSceneChanger.run());

        hBox.getChildren().addAll( mainMenu, gameMenu);

        return hBox;
    }


}
