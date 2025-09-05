package ups.network;

import javafx.scene.paint.Color;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
/*
public class Client implements GameNetworkInterface {
    @Override
    public boolean NetworkTileClicked(int x, int y) throws RemoteException {
        return false;
    }

    public void UpdateGameData() throws RemoteException {
        try {
            // Getting the registry
            Registry registry = LocateRegistry.getRegistry(null);

            // Looking up the registry for the remote object
            GameNetworkInterface stub = (GameNetworkInterface) registry.lookup("Hans");

            // Calling the remote method using the obtained object
            stub.NetworkTileClicked(4, 5);

            System.out.println("Remote method invoked");
        } catch (Exception e) {
            System.err.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }

    public int joinLobby() {
        return -1;
    }

    public void changePlayerColor (int playerNumber, Color newColor){};
    public void changePlayerName (String name, Color newColor){};




}
*/
