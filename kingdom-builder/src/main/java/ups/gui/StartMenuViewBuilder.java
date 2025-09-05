package ups.gui;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.ListChangeListener;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.util.Builder;
import javafx.collections.ListChangeListener.*;
import ups.controller.GameController;
import ups.model.GameModel;
import ups.model.LanguageData;
import ups.model.Player;


/**
 * The view of the start menu
 * @author Lucas, Felix
 */
public class StartMenuViewBuilder implements Builder<Region> {

    private final Runnable sceneChangerOne;
    private final Runnable sceneChangerTwo;
    private final Runnable checkGameStart;

    private final LanguageData languageData;
    private final GameModel gameModel;
    private final GameController gameController;
    private int currentRow = 3;

    BooleanProperty canChangeSettlements = new SimpleBooleanProperty(true);

    /**
     * Constructor of the class
     * @param sceneChanger runnable that initiates a scene change
     * @param sceneChangerTwo runnable that initiates a scene change
     * @param checkGameStart runnable that checks if the game startet
     * @param languageData the language data
     * @param gameModel the game model
     * @param gameController the game controller
     */
    public StartMenuViewBuilder(Runnable sceneChanger,
                                Runnable sceneChangerTwo,
                                Runnable checkGameStart,
                                Runnable netCheckGameStart,
                                LanguageData languageData,
                                GameModel gameModel,
                                GameController gameController) {
        this.sceneChangerOne = sceneChanger;
        this.sceneChangerTwo = sceneChangerTwo;
        this.checkGameStart = checkGameStart;
        this.languageData = languageData;
        this.gameModel = gameModel;
        this.gameController = gameController;

    }

    @Override
    public Region build() {
        GridPane grid = new GridPane();
        Label title = new Label("NEW GAME");
        title.textProperty().bind(languageData.newGameProperty());

        //set ID for styling
        title.setId("label-inGame");

        grid.setAlignment(Pos.CENTER);
        grid.setPadding(new Insets(10));
        grid.setHgap(20);
        grid.setVgap(10);


        grid.add(title, 0, 0);
        grid.add(createSettlementCount(), 0, 2);
        grid.add(playerButton(grid),0,3);
        grid.add(createStartMenuButtons(), 0,12);



        return grid;
    }

    // creates a player and playernodewrapper
    private void createPlayer() {
        Player player = gameController.addPlayer();
        //return new PlayerNodeWrapper(player.getNameProperty(), player.getColorProperty(), languageData.createPlayerNameProperty(), false, player.isAIProperty());
    }

    private void createNetworkedPlayer() {
        Player player = gameController.addPlayer();
        //return new PlayerNodeWrapper(player.getNameProperty(), player.getColorProperty(), languageData.createPlayerNameProperty(), true, player.isAIProperty());
    }

    private Node createStartMenuButtons() {

        Button cancel = new Button("Cancel");
        Button start = new Button();
        start.textProperty().bind(languageData.startGameStringProperty());
        cancel.textProperty().bind(languageData.cancelProperty());
        //TODO: Localize
        //networked.textProperty().bing(languageData.)



        start.setOnAction(e -> sceneChangerOne.run());
        cancel.setOnAction(e -> {
            gameController.resetGame();
            sceneChangerTwo.run();
        });
        start.disableProperty().bind(gameModel.canStartGame);

        return new HBox(200, cancel, start);
    }



    private Node playerButton(GridPane grid){
        Button button = new Button("New Player");

        gameModel.Players.addListener((ListChangeListener<? super Player>) change -> {
            while (change.next()) {
                for (Player newPlayer: change.getAddedSubList() ) {
                    //currentRow = gameModel.getPlayerCount() + 3;
                    grid.add(new PlayerNodeWrapper(newPlayer.getNameProperty(), newPlayer.getColorProperty(), languageData.createPlayerNameProperty(), newPlayer.isNetworked(), newPlayer.isAIProperty()), 0, currentRow);
                    currentRow = currentRow + change.getAddedSize();

                    grid.getChildren().remove(button);
                    grid.add(button, 0, currentRow);
                    if(gameModel.Players.size() >= 2) {
                        canChangeSettlements.set(false);
                    }
                    if(gameModel.Players.size() == 8){
                        button.setVisible(false);
                    }
                    checkGameStart.run();
                }
            }
        });

        button.textProperty().bind(languageData.newPlayerProperty());
        button.setOnAction(e -> {
            if(gameModel.Players.size() < 8){
                //grid.add(createPlayer(), 0, currentRow);
                createPlayer();
                //currentRow++;

            }
        });
        return button;
    }

    private Node createSettlementCount(){
        HBox hBox = new HBox();
        HBox hBoxTwo = new HBox();
        HBox ruleCardBox = new HBox();

        Tooltip maxHousesTooltip = new Tooltip("1 - 332 / Players");
        Tooltip housesPerTurnTooltip = new Tooltip("1 - <= Settlement Count");
        Tooltip ruleCardsTooltip = new Tooltip("min 1, max 9");

        TextField settlements = new TextField("40");
        TextField housesPerTurn = new TextField("3");
        TextField ruleCards = new TextField("9");

        Label label = new Label("Settlement Count: ");
        Label labelPerTurn = new Label("Settlements per turn: ");
        Label ruleCardLabel = new Label("Rule Cards: ");

        //set ID for styling
        label.setId("label-inGame");
        labelPerTurn.setId("label-inGame");
        ruleCardLabel.setId("label-inGame");

        IntegerProperty maxHouses = new SimpleIntegerProperty();
        IntegerProperty maxHousesPerTurn = new SimpleIntegerProperty();
        IntegerProperty ruleCardCount = new SimpleIntegerProperty();


        housesPerTurn.setTooltip(housesPerTurnTooltip);
        settlements.setTooltip(maxHousesTooltip);
        ruleCards.setTooltip(ruleCardsTooltip);

        hBox.setSpacing(25);
        hBoxTwo.setSpacing(10);
        ruleCardBox.setSpacing(10);

        // creating bindings for all relevant ui elements
        label.textProperty().bind(languageData.settlementProperty());
        labelPerTurn.textProperty().bind(languageData.settlementsPerTurnProperty());
        ruleCardLabel.textProperty().bind(languageData.ruleCardCountProperty());
        settlements.disableProperty().bind(canChangeSettlements);
        housesPerTurn.disableProperty().bind(canChangeSettlements);
        ruleCards.disableProperty().bind(canChangeSettlements);
        maxHouses.bindBidirectional(gameModel.maxHousesPerPlayerProperty());
        maxHousesPerTurn.bindBidirectional(gameModel.housesPerTurnProperty());
        ruleCardCount.bindBidirectional(gameModel.ruleCardCount);


        //making sure that there can only be number inputs that are valid
        settlements.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if (!newValue.matches(("\\d*"))) {
                    settlements.setText(newValue.replaceAll("\\D", ""));
                } else if(newValue.matches(("0"))){
                    settlements.setText(newValue.replaceAll("\\d*", ""));
                } else if(!newValue.matches(("0")) && newValue.matches(("\\d*")) && !newValue.matches((""))){
                    if(Integer.parseInt(newValue) <= 332 / gameModel.Players.size()){
                        maxHouses.set(Integer.parseInt(newValue));
                        System.out.println(gameModel.getMaxHousesPerPlayer());
                    } else settlements.setText(oldValue);
                } else if(newValue.matches((""))){
                    maxHouses.set(40);
                }
                checkGameStart.run();
            }
        });

        //making sure that there can only be number inputs that are valid
        housesPerTurn.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if (!newValue.matches(("\\d*"))) {
                    housesPerTurn.setText(newValue.replaceAll("\\D", ""));
                } else if(newValue.matches(("0"))){
                    housesPerTurn.setText(newValue.replaceAll("\\d*", ""));
                } else if(!newValue.matches(("0")) && newValue.matches(("\\d*")) && !newValue.matches((""))){
                    if(Integer.parseInt(newValue) <= gameModel.getMaxHousesPerPlayer()){
                        maxHousesPerTurn.set(Integer.parseInt(newValue));
                        System.out.println(gameModel.getHousesPerTurn());
                    } else housesPerTurn.setText(oldValue);
                } else if(newValue.matches((""))){
                    maxHousesPerTurn.set(3);
                }
                checkGameStart.run();
            }
        });

        //making sure that there can only be number inputs that are valid
        ruleCards.textProperty().addListener(new ChangeListener<String>() {
            @Override
            public void changed(ObservableValue<? extends String> observable, String oldValue, String newValue) {
                if (!newValue.matches(("\\d*"))) {
                    ruleCards.setText(newValue.replaceAll("\\D", ""));
                } else if(newValue.matches(("0"))){
                    ruleCards.setText(newValue.replaceAll("\\d*", ""));
                } else if(!newValue.matches(("0")) && newValue.matches(("\\d*")) && !newValue.matches((""))){
                    if(Integer.parseInt(newValue) <= 9){
                        ruleCardCount.set(Integer.parseInt(newValue));
                        System.out.println(gameModel.ruleCardCount);
                    } else ruleCards.setText(oldValue);
                } else if(newValue.matches((""))){
                    ruleCardCount.set(1);
                }
                checkGameStart.run();
            }
        });


        hBox.getChildren().addAll(label, settlements);
        hBoxTwo.getChildren().addAll(labelPerTurn, housesPerTurn);
        ruleCardBox.getChildren().addAll(ruleCardLabel, ruleCards);

        return new VBox(15, hBox, hBoxTwo, ruleCardBox);
    }

}
