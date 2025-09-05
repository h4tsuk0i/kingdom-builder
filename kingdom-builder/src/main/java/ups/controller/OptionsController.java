package ups.controller;



import javafx.scene.layout.Region;
import javafx.util.Builder;
import ups.gui.Gui;
import ups.gui.OptionsViewBuilder;
import ups.model.GameModel;
import ups.model.LanguageData;
import ups.model.OptionsModel;

import java.util.Objects;


/**
 * Controller of the options
 * @author Lucas
 */
public class OptionsController {

    private final Gui gui;
    private final LanguageData languageData;
    private final Builder<Region> viewBuilder;
    private final OptionsModel optionsModel;
    private final GameModel gameModel;

        public OptionsController(Gui gui, LanguageData languageData, OptionsModel optionsModel, GameModel gameModel){
            this.gui = gui;
            this.languageData = languageData;
            this.optionsModel = optionsModel;
            this.gameModel = gameModel;
            viewBuilder = new OptionsViewBuilder(this::mainMenuSceneChanger,this::gameMenuSceneChanger,this::saveChanges,optionsModel, languageData, gameModel);
        }

    /**
     * Switches scene to main menu
     */
    private void mainMenuSceneChanger() {
            resetGame();
            gui.switchToMainMenu();
        }

    /**
     * Switches scene to game menu
     */
    private void gameMenuSceneChanger() {
            gui.switchToGameMenu();
    }

    /**
     * Applies changes made
     */
    private void saveChanges(){

            if(Objects.equals(optionsModel.getLanguage(), "English")){
                setEnglish();
            } else setGerman();

            if(Objects.equals(optionsModel.getTheme(), "Default")){
                gui.switchThemeDefault();
            } else gui.switchThemeHorror();

            System.out.println("Saved Changes!");
    }

    /**
     * Get the view
     * @return the options view
     */
    public Region getView(){
        return viewBuilder.build();
    }


    /**
     * Sets language to german
     */
    private void setGerman(){

            languageData.setNewGame("Neues Spiel");
            languageData.setOptionsString("Optionen");
            languageData.setEndGameString("Ende");

            languageData.setStartGameString("Spiel starten");
            languageData.setCreatePlayerName("Spielername: ");
            languageData.setNewPlayer("Neuer Spieler");
            languageData.setSettlement("Siedlungen: ");
            languageData.setSettlementsPerTurn("Siedlungen pro Zug: ");
            languageData.setRuleCardCount("Kingdom Builder Karten: ");

            languageData.setCancel("Zurück");
            languageData.setToGameMenu("Spielmenü");
            languageData.setNextTurn("Nächster Zug");
            languageData.setTurn("Zug: ");
            languageData.setCurrentCard("Hand");
            languageData.setKingdomBuilder("Kingdom Builder Karten");
            languageData.setOasis("Oase");
            languageData.setFarm("Farm");
            languageData.setMountain("Berg");
            languageData.setWater("Wasser");
            languageData.setTown("Stadt");
            languageData.setCastle("Schloss");

            languageData.setLanguage("Sprache: ");
            languageData.setGerman("Deutsch");
            languageData.setEnglish("Englisch");
            languageData.setTheme("Design: ");
            languageData.setDefaultTheme("Standard");
            languageData.setSaveChanges("Änderungen speichern");
            languageData.setReturnToMainMenu("Zum Hauptmenü");

            languageData.setGameMenuTitle("Spielmenü");
            languageData.setReturnToGame("Zum Spiel");

            languageData.setGameOver("SPIELENDE");

    }

    /**
     * Sets language to english
     */
    private void setEnglish(){

        languageData.setNewGame("New Game");
        languageData.setOptionsString("Options");
        languageData.setEndGameString("End Game");

        languageData.setStartGameString("Start Game");
        languageData.setCreatePlayerName("Player name: ");
        languageData.setNewPlayer("New Player");
        languageData.setSettlement("Settlements: ");
        languageData.setSettlementsPerTurn("Settlements per Turn: ");
        languageData.setRuleCardCount("Kingdom Builder Cards: ");

        languageData.setCancel("Cancel");
        languageData.setToGameMenu("To Game Menu");
        languageData.setNextTurn("Next turn");
        languageData.setTurn("Turn: ");
        languageData.setCurrentCard("Hand");
        languageData.setKingdomBuilder("Kingdom Builder Cards");
        languageData.setOasis("Oasis");
        languageData.setFarm("Farm");
        languageData.setMountain("Mountain");
        languageData.setWater("Water");
        languageData.setTown("Town");
        languageData.setCastle("Castle");

        languageData.setLanguage("Language: ");
        languageData.setTheme("Theme");
        languageData.setSaveChanges("Apply Changes");
        languageData.setReturnToMainMenu("Main Menu");

        languageData.setGameMenuTitle("Game Menu");
        languageData.setReturnToGame("Return to Game");

        languageData.setGameOver("GAME OVER");
    }

    /*
     + Resets the game when switching to main menu
     * Needs a duplicate here since the player would also be able to change to the Main Menu here
     */
    public void resetGame() {
        gameModel.isActive.set(false);
        gameModel.Turn.set(1);
        if(!gameModel.Players.isEmpty()){
            gameModel.Players.clear();
        }
    }
}
