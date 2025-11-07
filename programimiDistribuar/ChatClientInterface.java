package programimiDistribuar;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ChatClientInterface extends Remote {
    String receiveMessage(String message) throws RemoteException;
}