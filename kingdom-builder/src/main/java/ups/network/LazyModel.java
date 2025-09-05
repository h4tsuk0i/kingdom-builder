package ups.network;

import ups.model.GameModel;
import ups.model.Player;
import ups.model.RuleCard;
import ups.model.TerrainCard;

import java.io.Serializable;
import java.rmi.Remote;
import java.util.ArrayList;
import java.util.List;

/**
 * LazyModel is a serializable GameModel for network functionality
 */
public class LazyModel implements Serializable {

    /**
     * LazyPlayer is a Serializable Player
     */
    public class LazyPlayer implements Serializable {
        public String color;
        public String name;
        public Remote connection = null;

        /**
         * LazyPlayer constructor, turns a non-serializable Player into a serializable LazyPlayer
         * @param player the player to convert
         */
        LazyPlayer(Player player) {
            this.connection = player.getAssociatedNetworkInterface();
            this.color = player.getColor().toString();
            this.name = player.getName();
        }

    }

    public List<TerrainCard> TerrainCardDeck = new ArrayList<TerrainCard>();
    public List<LazyPlayer> Players = new ArrayList<LazyPlayer>();
    public List<RuleCard> RuleCardDeck = new ArrayList<RuleCard>();

    public int housesPerTurn;
    public int maxHousesPerPlayer;

    /**
     * LazyModel constructor, turns a non-serializable GameModel into a serializable LazyModel
     * @param gameModel the game Model to convert
     */
    public LazyModel (GameModel gameModel) {

        this.TerrainCardDeck = new ArrayList<TerrainCard>(gameModel.TerrainCardDeck);
        this.RuleCardDeck = new ArrayList<RuleCard>(gameModel.RuleCardDeck);

        for (Player player : gameModel.Players) {
            Players.add(new LazyPlayer(player));
        }

        this.Players = Players;

        this.housesPerTurn = gameModel.getHousesPerTurn();
        this.maxHousesPerPlayer = gameModel.getMaxHousesPerPlayer();
    }


}
