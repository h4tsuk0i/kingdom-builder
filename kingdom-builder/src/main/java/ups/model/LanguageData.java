package ups.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * Class used to change languages
 * @author Lucas
 */

public class LanguageData {

    // main menu strings
    StringProperty newGame = new SimpleStringProperty("New Game");
    StringProperty optionsString = new SimpleStringProperty("Options");
    StringProperty endGameString = new SimpleStringProperty("End Game");

    //start menu strings
    StringProperty createPlayerName = new SimpleStringProperty("Player Name: ");
    StringProperty startGameString = new SimpleStringProperty("Start Game");
    StringProperty newPlayer = new SimpleStringProperty("New Player");
    StringProperty settlement = new SimpleStringProperty("Settlements: ");
    StringProperty settlementsPerTurn = new SimpleStringProperty("Settlements Per Turn: ");
    StringProperty ruleCardCount = new SimpleStringProperty("Kingdom Builder Cards: ");
    StringProperty cancel = new SimpleStringProperty("Cancel");

    // game view string
    StringProperty toGameMenu = new SimpleStringProperty("Game Menu");
    StringProperty nextTurn = new SimpleStringProperty("Next Turn");
    StringProperty turn = new SimpleStringProperty("Turn: ");
    StringProperty currentCard = new SimpleStringProperty("Hand");
    StringProperty kingdomBuilder = new SimpleStringProperty("Kingdom Builder Cards: ");
    StringProperty farm = new SimpleStringProperty("Farm");
    StringProperty oasis = new SimpleStringProperty("Oasis");
    StringProperty mountain = new SimpleStringProperty("Mountain");
    StringProperty water = new SimpleStringProperty("Water");
    StringProperty castle = new SimpleStringProperty("Castle");
    StringProperty town = new SimpleStringProperty("Town");

    // options strings
    StringProperty language = new SimpleStringProperty("Language: ");
    StringProperty german = new SimpleStringProperty("German");
    StringProperty english = new SimpleStringProperty("English");
    StringProperty theme = new SimpleStringProperty("Theme: ");
    StringProperty defaultTheme = new SimpleStringProperty("Default");
    StringProperty horror = new SimpleStringProperty("Horror");
    StringProperty saveChanges = new SimpleStringProperty("Apply Changes");
    StringProperty returnToMainMenu = new SimpleStringProperty("Main Menu");

    // game menu strings
    StringProperty gameMenuTitle = new SimpleStringProperty("Game Menu");
    StringProperty returnToGame = new SimpleStringProperty("Return to Game");

    // end game screen strings
    StringProperty gameOver = new SimpleStringProperty("GAME OVER");


    public String getEndGameString() {
        return endGameString.get();
    }

    public StringProperty endGameStringProperty() {
        return endGameString;
    }

    public String getOptionsString() {
        return optionsString.get();
    }

    public StringProperty optionsStringProperty() {
        return optionsString;
    }

    public String getNewGame() {
        return newGame.get();
    }

    public StringProperty newGameProperty() {
        return newGame;
    }


    public void setNewGame(String newGame) {
        this.newGame.set(newGame);
    }


    public void setOptionsString(String optionsString) {
        this.optionsString.set(optionsString);
    }

    public void setEndGameString(String endGameString) {
        this.endGameString.set(endGameString);
    }

    public String getCreatePlayerName() {
        return createPlayerName.get();
    }

    public StringProperty createPlayerNameProperty() {
        return createPlayerName;
    }

    public void setCreatePlayerName(String createPlayerName) {
        this.createPlayerName.set(createPlayerName);
    }

    public String getStartGameString() {
        return startGameString.get();
    }

    public StringProperty startGameStringProperty() {
        return startGameString;
    }

    public void setStartGameString(String startGameString) {
        this.startGameString.set(startGameString);
    }

    public String getCancel() {
        return cancel.get();
    }

    public StringProperty cancelProperty() {
        return cancel;
    }

    public void setCancel(String cancel) {
        this.cancel.set(cancel);
    }

    public String getToGameMenu() {
        return toGameMenu.get();
    }

    public StringProperty toGameMenuProperty() {
        return toGameMenu;
    }

    public void setToGameMenu(String toGameMenu) {
        this.toGameMenu.set(toGameMenu);
    }

    public String getNextTurn() {
        return nextTurn.get();
    }

    public StringProperty nextTurnProperty() {
        return nextTurn;
    }

    public void setNextTurn(String nextTurn) {
        this.nextTurn.set(nextTurn);
    }

    public String getTurn() {
        return turn.get();
    }

    public StringProperty turnProperty() {
        return turn;
    }

    public void setTurn(String turn) {
        this.turn.set(turn);
    }

    public String getCurrentCard() {
        return currentCard.get();
    }

    public StringProperty currentCardProperty() {
        return currentCard;
    }

    public void setCurrentCard(String currentCard) {
        this.currentCard.set(currentCard);
    }

    public String getKingdomBuilder() {
        return kingdomBuilder.get();
    }

    public StringProperty kingdomBuilderProperty() {
        return kingdomBuilder;
    }

    public void setKingdomBuilder(String kingdomBuilder) {
        this.kingdomBuilder.set(kingdomBuilder);
    }

    public String getLanguage() {
        return language.get();
    }

    public StringProperty languageProperty() {
        return language;
    }

    public void setLanguage(String language) {
        this.language.set(language);
    }

    public String getTheme() {
        return theme.get();
    }

    public StringProperty themeProperty() {
        return theme;
    }

    public void setTheme(String theme) {
        this.theme.set(theme);
    }

    public String getSaveChanges() {
        return saveChanges.get();
    }

    public StringProperty saveChangesProperty() {
        return saveChanges;
    }

    public void setSaveChanges(String saveChanges) {
        this.saveChanges.set(saveChanges);
    }

    public String getReturnToMainMenu() {
        return returnToMainMenu.get();
    }

    public StringProperty returnToMainMenuProperty() {
        return returnToMainMenu;
    }

    public void setReturnToMainMenu(String returnToMainMenu) {
        this.returnToMainMenu.set(returnToMainMenu);
    }

    public String getGameMenuTitle() {
        return gameMenuTitle.get();
    }

    public StringProperty gameMenuTitleProperty() {
        return gameMenuTitle;
    }

    public void setGameMenuTitle(String gameMenuTitle) {
        this.gameMenuTitle.set(gameMenuTitle);
    }


    public String getReturnToGame() {
        return returnToGame.get();
    }

    public StringProperty returnToGameProperty() {
        return returnToGame;
    }

    public void setReturnToGame(String returnToGame) {
        this.returnToGame.set(returnToGame);
    }

    public String getGameOver() {
        return gameOver.get();
    }

    public StringProperty gameOverProperty() {
        return gameOver;
    }

    public void setGameOver(String gameOver) {
        this.gameOver.set(gameOver);
    }

    public String getNewPlayer() {
        return newPlayer.get();
    }

    public StringProperty newPlayerProperty() {
        return newPlayer;
    }

    public void setNewPlayer(String newPlayer) {
        this.newPlayer.set(newPlayer);
    }

    public String getGerman() {
        return german.get();
    }

    public StringProperty germanProperty() {
        return german;
    }

    public void setGerman(String german) {
        this.german.set(german);
    }

    public String getEnglish() {
        return english.get();
    }

    public StringProperty englishProperty() {
        return english;
    }

    public void setEnglish(String english) {
        this.english.set(english);
    }

    public String getDefaultTheme() {
        return defaultTheme.get();
    }

    public StringProperty defaultThemeProperty() {
        return defaultTheme;
    }

    public void setDefaultTheme(String defaultTheme) {
        this.defaultTheme.set(defaultTheme);
    }

    public String getHorror() {
        return horror.get();
    }

    public StringProperty horrorProperty() {
        return horror;
    }

    public void setHorror(String horror) {
        this.horror.set(horror);
    }

    public String getFarm() {
        return farm.get();
    }

    public StringProperty farmProperty() {
        return farm;
    }

    public void setFarm(String farm) {
        this.farm.set(farm);
    }

    public String getSettlement() {
        return settlement.get();
    }

    public StringProperty settlementProperty() {
        return settlement;
    }

    public void setSettlement(String settlement) {
        this.settlement.set(settlement);
    }

    public String getSettlementsPerTurn() {
        return settlementsPerTurn.get();
    }

    public StringProperty settlementsPerTurnProperty() {
        return settlementsPerTurn;
    }

    public void setSettlementsPerTurn(String settlementsPerTurn) {
        this.settlementsPerTurn.set(settlementsPerTurn);
    }

    public String getRuleCardCount() {
        return ruleCardCount.get();
    }

    public StringProperty ruleCardCountProperty() {
        return ruleCardCount;
    }

    public void setRuleCardCount(String ruleCardCount) {
        this.ruleCardCount.set(ruleCardCount);
    }

    public String getOasis() {
        return oasis.get();
    }

    public StringProperty oasisProperty() {
        return oasis;
    }

    public void setOasis(String oasis) {
        this.oasis.set(oasis);
    }

    public String getMountain() {
        return mountain.get();
    }

    public StringProperty mountainProperty() {
        return mountain;
    }

    public void setMountain(String mountain) {
        this.mountain.set(mountain);
    }

    public String getWater() {
        return water.get();
    }

    public StringProperty waterProperty() {
        return water;
    }

    public void setWater(String water) {
        this.water.set(water);
    }

    public String getCastle() {
        return castle.get();
    }

    public StringProperty castleProperty() {
        return castle;
    }

    public void setCastle(String castle) {
        this.castle.set(castle);
    }

    public String getTown() {
        return town.get();
    }

    public StringProperty townProperty() {
        return town;
    }

    public void setTown(String town) {
        this.town.set(town);
    }
}

