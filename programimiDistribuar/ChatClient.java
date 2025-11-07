package programimiDistribuar;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.Scanner;

public class ChatClient extends UnicastRemoteObject implements ChatClientInterface {
    private String name;
    private ChatServerInterface server;

    protected ChatClient(String name, ChatServerInterface server) throws Exception {
        super();
        this.name = name;
        this.server = server;
        server.registerClient(this);
    }

    public String receiveMessage(String message) {
        System.out.println(message);
        return message;
    }

    public void startChat() throws Exception {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String msg = scanner.nextLine();
            server.sendMessage(name, msg);
        }
    }

    public static void main(String[] args) throws Exception {
        Registry registry = LocateRegistry.getRegistry("192.168.1.148", 1099);
        ChatServerInterface server = (ChatServerInterface) registry.lookup("ChatServer");

        Scanner scanner = new Scanner(System.in);
        System.out.print("Emri yt: ");
        String name = scanner.nextLine();

        ChatClient client = new ChatClient(name, server);
        System.out.println("I bashkangjite chat-it si " + name);
        client.startChat();
    }
}