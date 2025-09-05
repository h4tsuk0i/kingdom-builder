package ups.controller;

import javafx.application.HostServices;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.scene.layout.Region;
import javafx.util.Builder;
import ups.gui.Gui;
import ups.gui.MainMenuViewBuilder;
import ups.gui.MultiplayerMenuViewBuilder;
import ups.model.GameModel;
import ups.model.LanguageData;
import ups.network.GameNetworkInterface;

public class MultiplayerMenuController {

    private final Builder<Region> viewBuilder;
    private final GameModel gameModel;
    private final GameController gameController;
    private final LanguageData languageData;
    private final Gui gui;
    private final BooleanProperty connected = new SimpleBooleanProperty(false);

    public MultiplayerMenuController(
            GameModel gameModel,
            GameController gameController,
            LanguageData languageData,
            Gui gui)
    {
        this.gameModel = gameModel;
        this.languageData = languageData;
        this.gui = gui;
        this.gameController = gameController;

        viewBuilder = new MultiplayerMenuViewBuilder(this::changeSceneOne, this::changeSceneTwo, this::changeSceneThree, languageData, connected);
    }

    private void sceneChanger(){
        gui.switchToMainMenu();
    }

    private void changeSceneOne() {
        int timeout = 3;
        Boolean isConnected = gameController.JoinNetworkPlay();
        for (int i = 0; i < timeout; i++) {
            if (!isConnected) {
                connected.set(true);
                isConnected = gameController.JoinNetworkPlay();
            }
        }
    }



    private void changeSceneTwo() {
        gameController.netWorker.connect("Hans");
    }

    private void changeSceneThree() {gui.switchToMainMenu();}

    public Region getView(){
        return viewBuilder.build();
    }
}
