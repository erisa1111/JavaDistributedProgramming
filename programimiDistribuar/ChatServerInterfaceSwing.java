package programimiDistribuar;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ChatServerInterfaceSwing extends Remote {
    void sendMessage(String name, String message) throws RemoteException;
    void registerClient(ChatClientInterface client) throws RemoteException;
}