package ups.network;


import ups.model.GameModel;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * This Interface defines functions that can be called via java RMI invocation
 * It is also used to track connections between peers on a network
 */
public interface GameNetworkInterface extends Remote {

    /**
     * Network Function, passes a serializable gameModel to the machine it is called on
     * @param gameModel The serializable model to pass
     * @throws RemoteException
     */
    void NetModel(LazyModel gameModel) throws RemoteException;

    /**
     * Network Function, forces the construction function on the machine it is called on
     * @param x X-Coordinate to construct on
     * @param y Y-Coordinate to construct on
     * @throws RemoteException
     */
    void NetConstruct(int x, int y) throws RemoteException;

    /**
     * Network Function, forces a turn on the machine it is called on.
     * @throws RemoteException
     */
    void NetTurn() throws RemoteException;

    /**
     * Network Function, forces the game to start on the machine it is called on
     * @throws RemoteException
     */
    void NetStart() throws RemoteException;

    /**
     * Network Function, joins the machine it is called on and passes a reference to itself in the parameters
     * @param self a reference to the GameNetworkInterface of itself
     * @throws RemoteException
     */
    void joinThis(GameNetworkInterface self) throws RemoteException;

    /**
     * Network Function, updates the list of connected machines on the machine it is called on
     * @param connectionInterfaces the list of machines to pass
     * @throws RemoteException
     */
    void updateConnectedInterfaces(List<GameNetworkInterface> connectionInterfaces) throws RemoteException;

}
