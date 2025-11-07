package programimiDistribuar;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.RemoteException;
import java.util.List;
import java.util.ArrayList;

public class ChatServerSwing extends UnicastRemoteObject implements ChatServerInterface {
    private final List<ChatClientInterface> clients;

    protected ChatServerSwing() throws RemoteException {
        clients = new ArrayList<>();
    }

    public synchronized void registerClient(ChatClientInterface client) {
        clients.add(client);
        System.out.println("Klient i ri i regjistruar.");
    }

    public synchronized void sendMessage(String name, String message) {
        String fullMessage = name + ": " + message;
        System.out.println(fullMessage);
        clients.forEach(client -> {
            try {
                client.receiveMessage(fullMessage);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        });
    }

    public static void main(String[] args) throws Exception {
        ChatServer server = new ChatServer();
        Registry registry = LocateRegistry.createRegistry(2800);
        registry.rebind("ChatServer", server);
        System.out.println("Serveri eshte gati...");
    }
}