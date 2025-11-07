package programimiDistribuar;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.ArrayList;

public class ChatServer extends UnicastRemoteObject implements ChatServerInterface {
    private List<ChatClientInterface> clients;

    protected ChatServer() throws RemoteException {
        super();
        clients = new ArrayList<>();
    }

    public synchronized void registerClient(ChatClientInterface client) throws RemoteException {
        clients.add(client);
        System.out.println("Klient i ri u regjistrua.");
    }

    public synchronized void sendMessage(String name, String message) throws RemoteException {
        String fullMessage = name + ": " + message;
        System.out.println("Mesazh: " + fullMessage);
        for (ChatClientInterface client : clients) {
            client.receiveMessage(fullMessage);
        }
    }

    public static void main(String[] args) throws Exception {
        ChatServer server = new ChatServer();
        Registry registry = LocateRegistry.createRegistry(1099);
        registry.rebind("ChatServer", server);
        System.out.println("Serveri i chat-it eshte gati...");
    }
}
