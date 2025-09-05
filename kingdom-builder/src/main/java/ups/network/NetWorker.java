package ups.network;

import java.io.Serializable;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.rmi.registry.*;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;
import java.util.function.Consumer;
import javafx.application.Platform;
import javafx.scene.paint.Color;
import ups.controller.GameController;
import ups.model.FieldTileConstructible;
import ups.model.GameModel;
import ups.model.Player;

/**
 * NetWorker is an implementation of a Pseudo-P2P Network architecture,
 * in which all members of the network export their interfaces,
 * but only a "host" who has created a room is registered on the Java RMI registry
 * This allows us to mirror actions done by a player onto all other machines, once everything is properly synchronised.
 */
public class NetWorker implements GameNetworkInterface, Serializable {

    private Consumer<GameNetworkInterface> Interfaces;
    private final Consumer<GameNetworkInterface> registerCall = Interface -> {};
    private final Consumer<GameNetworkInterface> unregisterCallback = client -> {};



    public Map<Player, GameNetworkInterface> ConnectedPlayers = new HashMap<Player, GameNetworkInterface>();
    private List<GameNetworkInterface> connectionInterfaces = new ArrayList<>();
    private List<GameNetworkInterface> connectionInterfacesNotMyself = new ArrayList<>();
    public Remote selfReference;
    private int constructX;
    private int constructY;
    private final GameController gameController;
    private final GameModel gameModel;
    private LazyModel sentModel;

    /**
     * Constructor of the NetWorker class
     * WHEN TESTING ON THE SAME MACHINE, START DIFFERENT INSTANCE WITH A DIFFERENT PORT
     * @param gameController
     * @param gameModel
     */
    public NetWorker(GameController gameController, GameModel gameModel) {
        this.gameController = gameController;
        this.gameModel = gameModel;
        try {
            selfReference = UnicastRemoteObject.exportObject(this, 25569);
        } catch (Exception e) {
            System.out.println("GameNetworkInterface exception: " + e);
            e.printStackTrace();
        }
    }

    /**
     * Synchronises the GameModel with a received LazyModel from another machine
     */
    public void LazyModelSync() {
        gameModel.TerrainCardDeck.addAll(sentModel.TerrainCardDeck);
        gameModel.RuleCardDeck.addAll(sentModel.RuleCardDeck);

        for (LazyModel.LazyPlayer player : sentModel.Players) {
            gameController.addNetworkedPlayer(player.name, Color.web(player.color), player.connection);
        }

        gameModel.setHousesPerTurn(sentModel.housesPerTurn);
        gameModel.setMaxHousesPerPlayer(sentModel.maxHousesPerPlayer);
    }

    /**
     * Broadcast a construction made on (x, y) to all other machines
     * @param x
     * @param y
     */
    public void BroadcastConstruct(int x, int y) {
        for (GameNetworkInterface connectionInterface : connectionInterfaces) {
            try {
                connectionInterface.NetConstruct(x, y);
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /**
     * Broadcast to all other machines that a turn is finished
     * @throws RemoteException
     */
    public void BroadcastTurn() throws RemoteException {
        for (GameNetworkInterface connectionInterface : connectionInterfaces) {
            connectionInterface.NetTurn();
        }
    }


    @Override
    public void NetModel(LazyModel sentGameModel) throws RemoteException {
        this.sentModel = sentGameModel;
        Platform.runLater(this::LazyModelSync);
    }

    @Override
    public void NetConstruct(int x, int y) {
        this.constructX = x;
        this.constructY = y;
        Platform.runLater(this::constructWithLocalCoords);

    }

    private void constructWithLocalCoords() {
        this.gameController.directConstruct((FieldTileConstructible) gameModel.Field[constructY][constructX]);
    }

    @Override
    public void NetTurn() {
        Platform.runLater(gameController::Turn);
    }

    @Override
    public void NetStart() throws RemoteException {
        System.out.println("HOST HAS STARTED GAME");
        Platform.runLater(gameController::startGameJoined);
    }

    public void BroadcastModel(LazyModel sentGameModel) {
        for (GameNetworkInterface networker : connectionInterfaces) {
            try {
                networker.NetModel(sentGameModel);
            } catch (RemoteException e) {
                throw new RuntimeException(e);
            }
        }

    }

    /**
     * Broadcast to all other machines that we have started the game
     * @throws RemoteException
     */
    public void BroadcastStart() throws RemoteException {
        System.out.println("BROADCASTING GAME START...");
        for (GameNetworkInterface networker : connectionInterfaces) {
            networker.NetStart();
        }
    }

    /**
     * Function called on the host machine to "join" it's session.
     * @param joiningClient When joining, reference your own GameNetworkInterface-Stub
     */
    @Override
    public void joinThis(GameNetworkInterface joiningClient) throws RemoteException {

        // JoinThis does NOT join a host
        // instead is used by other GameNetworkInterfaces to join the GameNetworkInterface it is called on
        connectionInterfaces.add(joiningClient);

        //Tell everyone else that we have joined.
        for (GameNetworkInterface networker : connectionInterfaces) {
            // Change the player List on all other peers connected to a network
            List<GameNetworkInterface> networkersExcludingCurrent = new ArrayList<GameNetworkInterface>(connectionInterfaces);
            networkersExcludingCurrent.remove(networker);
            networkersExcludingCurrent.add(this);

            networker.updateConnectedInterfaces(networkersExcludingCurrent);
        }

        Platform.runLater(gameController::PlayerJoinHandler);
    }

    /**
     * Function called by the host to update all other connected peers of another player joining
     * @param connectionInterfaces
     */
    @Override
    public void updateConnectedInterfaces(List<GameNetworkInterface> connectionInterfaces) {
        this.connectionInterfaces = connectionInterfaces;
        List<GameNetworkInterface> networkersExcludingMe = connectionInterfaces;

        connectionInterfacesNotMyself = networkersExcludingMe;
    }

    /**
     * Function called by a peer on a local network to open a room,
     * essentially only binds its unique NetworkInterface to a registry, therefore exposing it.
     * Effectively makes it a Pseudo-Server
     * @param hostName the name of the room to register into the registry
     */
    public boolean host(String hostName) {
        try {
            // Binding the remote object (stub) in the registry
            Registry registry = LocateRegistry.createRegistry(1099);

            registry.bind(hostName, this);
            System.out.println("GameNetworkInterface ready, Hostname: " + hostName);

            return true;
        } catch (Exception e) {
            System.out.println("GameNetworkInterface exception: " + e);
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Connect is called by a peer to connect to an open room
     * @param hostName the registry key to look the host up on, always "DEFAULT"
     * @return the stub of the machine we have connected to
     */
    public GameNetworkInterface connect(String hostName) {
        try {
            Registry registry = LocateRegistry.getRegistry();

            GameNetworkInterface host = (GameNetworkInterface) registry.lookup(hostName);

            host.joinThis(this);
            System.out.println("Connected to: " + hostName);
            return host;
        } catch (Exception e) {
            System.err.println("Client exception: " + e);
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Returns the latest connection made to a machine
     * @return stub of the latest connection made
     */
    public GameNetworkInterface getLatestConnection() {
        return connectionInterfaces.get(0);
    }
}
