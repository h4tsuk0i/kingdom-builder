package ups.gui;



import javafx.beans.property.*;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Builder;
import ups.controller.GameController;
import ups.controller.ImageHandler;
import ups.model.*;

/**
 * The view of the game and all of its buttons
 * @author Lucas, Jacqueline
 */

public class GameViewBuilder implements Builder<Region> {

    private final Runnable sceneChanger;
    private final Runnable newRound;
    private final Runnable specialAction;
    private final Runnable farmSpecialAction;
    private final Runnable oasisSpecialAction;

    private final LanguageData languageData;
    private final GameController gameController;

    //ImageView for drawn card
    private final ImageView cardImgView = new ImageView();
    //ImageView for ruleCards
    private final ImageView ruleCardOne = new ImageView();
    private final ImageView ruleCardTwo = new ImageView();
    private final ImageView ruleCardThree = new ImageView();
    private final ImageView ruleCardFour = new ImageView();
    private final ImageView ruleCardFive = new ImageView();
    private final ImageView ruleCardSix = new ImageView();
    private final ImageView ruleCardSeven = new ImageView();
    private final ImageView ruleCardEight = new ImageView();
    private final ImageView ruleCardNine = new ImageView();

    private final GameModel gameModel;





    //Row- and Col-Size set on 20x20
    private final int rowSize = 20;
    private final int colSize = 20;

    private final static double HEX_SIZE = 22; // static Hex size
    double hexHeight = 2*HEX_SIZE;
    double hexWidth = Math.sqrt(3) * HEX_SIZE;

    /**
     * Constructor of the class
     * @param sceneChanger runnable that changes the scene
     * @param newRound runnable that initiates a round change
     * @param specialAction runnable that initiates a general special action
     * @param farmSpecialAction runnable that initiates a farm special action
     * @param oasisSpecialAction runnable that initiates an oasis special action
     * @param languageData the language data
     * @param gameModel the game model
     * @param gameController the game controller
     */
    public GameViewBuilder(
            Runnable sceneChanger,
            Runnable newRound,
            Runnable specialAction,
            Runnable farmSpecialAction,
            Runnable oasisSpecialAction,
            LanguageData languageData,
            GameModel gameModel,
            GameController gameController) {
        this.specialAction = specialAction;
        this.farmSpecialAction = farmSpecialAction;
        this.oasisSpecialAction = oasisSpecialAction;
        this.languageData = languageData;
        this.gameController = gameController;
        this.sceneChanger = sceneChanger;
        this.newRound = newRound;
        this.gameModel = gameModel;
    }



    @Override
    public Region build() {
        BorderPane gameField = new BorderPane();
        gameField.setMinWidth(300);
        gameField.setMinHeight(200);
        gameModel.setActivePlayerFarmSpecialAction(gameModel.Players.get(0).hasFarmSpecialAction());
        gameModel.setActivePlayerOasisSpecialAction(gameModel.Players.get(0).hasOasisSpecialAction());
        gameModel.setActivePlayer(gameModel.Players.get(0).getName());
        gameModel.setIsAi(gameModel.Players.get(0).isAI());
        gameField.setCenter(createGameField());
        gameField.setTop(createTurnCounter(gameModel.getTurn()));
        gameField.setLeft(createPlayerData());
        gameField.setRight(createCardsVBox());
        gameField.setBottom(createLegend());
        gameField.setOnKeyReleased(e -> {
            if(e.getCode() == KeyCode.ESCAPE){
                sceneChanger.run();
            }
        }); // switch to Game Menu when ESC is pressed
        return gameField;
    }

    /**
     * Method to display/create the gamefield
     * @return pane
     */
    private Node createPlayerData() {
        VBox playerData = new VBox(); // creates new VBox inside of the BorderPane for the Buttons
        VBox buttons = new VBox();
        VBox allPlayerData = new VBox();

        //Button for the farm special action
        Button farmButton = new Button("Farm");
        farmButton.setOnAction(e -> {
            specialAction.run();
            farmSpecialAction.run();
            gameModel.setActivePlayerOasisSpecialAction(true);
            gameModel.setActivePlayerFarmSpecialAction(true);
        });
        farmButton.disableProperty().bind(gameModel.activePlayerFarmSpecialActionProperty());
        farmButton.textProperty().bind(languageData.farmProperty());

        //Button for the oasis special action
        Button oasisButton = new Button("Oasis");
        oasisButton.setOnAction(e -> {
            specialAction.run();
            oasisSpecialAction.run();
            gameModel.setActivePlayerOasisSpecialAction(true);
            gameModel.setActivePlayerFarmSpecialAction(true);
        });
        oasisButton.disableProperty().bind(gameModel.activePlayerOasisSpecialActionProperty());
        oasisButton.textProperty().bind(languageData.oasisProperty());

        //Button to end the turn
        Button nextTurn = new Button(languageData.getNextTurn());
        nextTurn.setOnMouseClicked(e -> newRoundHandler());
        nextTurn.disableProperty().bind(gameModel.isAiProperty());


        for(int i = 0; i < gameModel.Players.size(); i++){
            Label label = new Label();
            label.textProperty().bind(gameModel.Players.get(i).getNameProperty());
            label.setTextFill(gameModel.Players.get(i).getColor());
            playerData.getChildren().add(label);
        }


        //set ID for styling
        playerData.setId("sideBar");
        playerData.setAlignment(Pos.TOP_CENTER);
        playerData.setPadding(new Insets(10));
        playerData.setSpacing(10);

        buttons.setAlignment(Pos.TOP_CENTER);
        buttons.setPadding(new Insets(10));
        buttons.setSpacing(10);

        allPlayerData.setPrefWidth(300);

        farmButton.textProperty().bind(languageData.farmProperty());
        nextTurn.textProperty().bind(languageData.nextTurnProperty());

        buttons.getChildren().addAll(farmButton, oasisButton ,nextTurn);
        allPlayerData.getChildren().addAll(buttons, playerData);
        return allPlayerData;
    }

    /**
     * Method to display the round-counter
     * @return the VBox Node
     */
    private Node createTurnCounter(IntegerProperty turnCount) {

        Label activePlayerLabel = new Label();
        VBox vBox = new VBox();
        Label turn = new Label(languageData.getTurn());
        Label turnLabel = new Label();

        turn.textProperty().bind(languageData.turnProperty());
        turnLabel.textProperty().bind(turnCount.asString());
        activePlayerLabel.textProperty().bind(gameModel.activePlayerProperty());

        //set ID for styling
        activePlayerLabel.setId("label-inGame");
        turnLabel.setId("label-inGame");
        turn.setId("label-inGame");

        vBox.setAlignment(Pos.TOP_CENTER);

        // bind to turnCount in Model

        vBox.getChildren().addAll(turn, turnLabel, activePlayerLabel);
        return vBox;
    }

    private Image ImageFromTerrainCard(TerrainCard terrainCard) {

        //replace cardImgView with drawn card
        switch(terrainCard) {
            case FOREST:
                return (ImageHandler.getInstance().getImage("ups-forest"));
            case FLOWERS:
                return (ImageHandler.getInstance().getImage("ups-flowers"));
            case CANYON:
                return (ImageHandler.getInstance().getImage("ups-canyon"));
            case DESERT:
                return (ImageHandler.getInstance().getImage("ups-desert"));
            case GRASS:
                return (ImageHandler.getInstance().getImage("ups-grass"));
            default:
                throw new UnsupportedOperationException("Player Hand has Card that does not have corresponding Image, defaulting to cardImageWater");

        }
    }

    /**
     * Method to handle a new Round and drawn card will be updated
     */
    private void newRoundHandler() {

        newRound.run();


    }


    /**
     * Method to display the drawn card
     * @return cards
     */
    private Node createCardsVBox() {

        VBox allKingdomCards = new VBox(10);
        VBox cards = new VBox();

        //set ID for styling
        //cards.setId("sideBar");
        HBox ruleCards = new HBox(10);
        HBox ruleCards2nd = new HBox(10);
        HBox ruleCards3rd = new HBox(10);
        Label cardView = new Label(languageData.getCurrentCard());
        Label ruleCardLabel = new Label(languageData.getKingdomBuilder());


        try{
            cardImgView.setImage(ImageFromTerrainCard(gameModel.Players.get(0).getHand()));
            gameModel.TerrainCardDeck.addListener((ListChangeListener<? super TerrainCard>) change -> {
                while (change.next()) {
                    cardImgView.setImage(ImageFromTerrainCard(change.getRemoved().get(0)));
                }

            });
        } catch(NullPointerException e){
            System.out.println("empty deck");
        }

        //set ID for styling
        cardView.setId("label-inGame");
        ruleCardLabel.setId("label-inGame");

        cardView.textProperty().bind(languageData.currentCardProperty());
        ruleCardLabel.textProperty().bind(languageData.kingdomBuilderProperty());

        cardView.setPadding(new Insets(10));
        ruleCardLabel.setPadding(new Insets(25,10,10,10));
        //cards.setPadding(new Insets(20,0,25,0));
        cards.setAlignment(Pos.TOP_CENTER);
        cards.setPrefWidth(300);
        //ruleCards.setPadding(new Insets(25,0,0,0));

        //set Width and Height on ImageView of Cards
        cardImgView.setFitWidth(150);
        cardImgView.setFitHeight(210);

        //ImageViews for RuleCards
        ruleCardOne.setFitHeight(150);
        ruleCardTwo.setFitHeight(150);
        ruleCardThree.setFitHeight(150);
        ruleCardFour.setFitHeight(150);
        ruleCardFive.setFitHeight(150);
        ruleCardSix.setFitHeight(150);
        ruleCardSeven.setFitHeight(150);
        ruleCardEight.setFitHeight(150);
        ruleCardNine.setFitHeight(150);

        ruleCardOne.setFitWidth(100);
        ruleCardTwo.setFitWidth(100);
        ruleCardThree.setFitWidth(100);
        ruleCardFour.setFitWidth(100);
        ruleCardFive.setFitWidth(100);
        ruleCardSix.setFitWidth(100);
        ruleCardSeven.setFitWidth(100);
        ruleCardEight.setFitWidth(100);
        ruleCardNine.setFitWidth(100);

        //Kingdom-Builder-Cards will be displayed - the first 3 of the ArrayList (it's shuffled somewhere else)
        for(int i = 0; i < gameModel.RuleCardDeck.size(); i++) {
            //Variable for the second switch statement
            Image ruleValue = null;
            //checks the ArrayList of RuleCardDeck
            switch(gameModel.RuleCardDeck.get(i)) {
                case FISHER:
                    ruleValue = ImageHandler.getInstance().getImage("kb-fisher");
                    break;
                case HERMIT:
                    ruleValue = ImageHandler.getInstance().getImage("kb-hermit");
                    break;
                case MINER:
                    ruleValue = ImageHandler.getInstance().getImage("kb-miner");
                    break;
                case TRADER:
                    ruleValue = ImageHandler.getInstance().getImage("kb-trader");
                    break;
                case LORD:
                    ruleValue = ImageHandler.getInstance().getImage("kb-lords");
                    break;
                case KNIGHT:
                    ruleValue = ImageHandler.getInstance().getImage("kb-knight");
                    break;
                case EXPLORER:
                    ruleValue = ImageHandler.getInstance().getImage("kb-explorer");
                    break;
                case WORKER:
                    ruleValue = ImageHandler.getInstance().getImage("kb-worker");
                    break;
                case PEASANT:
                    ruleValue = ImageHandler.getInstance().getImage("kb-farmer");
                    break;
                default:
                    break;
            }
            //replaces the three ImageViews with the correct RuleCard
            switch(i) {
                case 0:
                    ruleCardOne.setImage(ruleValue);
                    break;
                case 1:
                    ruleCardTwo.setImage(ruleValue);
                    break;
                case 2:
                    ruleCardThree.setImage(ruleValue);
                    break;
                case 3:
                    ruleCardFour.setImage(ruleValue);
                    break;
                case 4:
                    ruleCardFive.setImage(ruleValue);
                    break;
                case 5:
                    ruleCardSix.setImage(ruleValue);
                    break;
                case 6:
                    ruleCardSeven.setImage(ruleValue);
                    break;
                case 7:
                    ruleCardEight.setImage(ruleValue);
                    break;
                case 8:
                    ruleCardNine.setImage(ruleValue);
                    break;
                default:
                    break;
            }
        }

        ruleCards.getChildren().addAll(ruleCardOne, ruleCardTwo, ruleCardThree);
        ruleCards2nd.getChildren().addAll(ruleCardFour, ruleCardFive, ruleCardSix);
        ruleCards3rd.getChildren().addAll(ruleCardSeven ,ruleCardEight, ruleCardNine);

        allKingdomCards.getChildren().addAll(ruleCards, ruleCards2nd, ruleCards3rd);

        cards.getChildren().addAll(cardView, cardImgView, ruleCardLabel, allKingdomCards);

        return cards;
    }



    /**
     * Method to display/create the gamefield
     * @return pane
     */
    private Node createGameField(){
        AnchorPane pane = new AnchorPane();
        for (int row = 0; row < rowSize; row++) {
            for (int col = 0; col < colSize; col++) {
                double x = col*hexWidth + 100;
                double y = row*(1.5*HEX_SIZE) + 50;
                //Tile tile = new Tile(HEX_SIZE, hexWidth, hexHeight, col, row, fieldColor[row][col], gameModel, gameController);

                Tile tile = new Tile(HEX_SIZE, hexWidth, hexHeight, col, row, gameModel.Field[row][col], gameController::HandleFieldTileClick);
                
                //Tile tile = new Tile(HEX_SIZE, hexWidth, hexHeight, col, row, gameModel.Field[row][col] ,gameModel, gameController);
                //fieldColor[col][row] default, aber Code des "fieldColor" ist falsch herum
                if(row % 2 != 0){
                    x += hexHeight*0.41;
                }
                tile.setLayoutX(x);
                tile.setLayoutY(y);
                pane.getChildren().add(tile);
            }
        }
        return pane;
    }

    /**
     * Method to display a legend to identify the TileType for the Cards
     * @return legend
     */
    private Node createLegend() {
        //changes: Constructible TileColors are displayed on the drawn card
        //Hbox to align vbox items
        HBox legend = new HBox();
        legend.setAlignment(Pos.BOTTOM_CENTER);
        legend.setSpacing(20);

        //each non-constructible tiletype gets a VBox
        VBox legendMountain = new VBox();
        VBox legendWater = new VBox();
        VBox legendCastle = new VBox();
        VBox legendTown = new VBox();

        //label for the other types
        Label lMountain = new Label("Mountain");
        Label lWater = new Label("Water");
        Label lCastle = new Label("Castle");
        Label lTown = new Label("Town");

        lMountain.textProperty().bind(languageData.mountainProperty());
        lWater.textProperty().bind(languageData.waterProperty());
        lCastle.textProperty().bind(languageData.castleProperty());
        lTown.textProperty().bind(languageData.townProperty());

        //set ID for the labels
        lMountain.setId("label-inGame");
        lWater.setId("label-inGame");
        lCastle.setId("label-inGame");
        lTown.setId("label-inGame");

        //circle for the other types
        Circle cTown = new Circle(10);
        cTown.setFill(Color.GOLD);
        Circle cMountain = new Circle(10);
        cMountain.setFill(Color.GREY);
        Circle cCastle = new Circle(10);
        cCastle.setFill(Color.INDIANRED);
        Circle cWater = new Circle(10);
        cWater.setFill(Color.NAVY);

        //add legend items to each VBox
        legendMountain.getChildren().addAll(lMountain, cMountain);
        legendWater.getChildren().addAll(lWater, cWater);
        legendCastle.getChildren().addAll(lCastle, cCastle);
        legendTown.getChildren().addAll(lTown, cTown);

        //add Vbox to Hbox
        legend.getChildren().addAll(legendMountain, legendWater, legendCastle, legendTown);
        return legend;

    }

}

