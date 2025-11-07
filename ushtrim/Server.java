package ushtrim;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.registry.LocateRegistry;
import java.rmi.Naming;
 
// Server Object Interface
interface Hello extends Remote {
    String sayHello(String name) throws RemoteException;
}
 
// Server Class (Implementation)
class HelloImpl extends UnicastRemoteObject implements Hello {
    protected HelloImpl() throws RemoteException {
        super();
    }
 
    @Override
    public String sayHello(String name) throws RemoteException {
        return "Hello from RMI Server!"+ name;
    }
}
 
// Server Program
public class Server {
    public static void main(String[] args) {
        try {
            // Create an instance of the implementation
            HelloImpl obj = new HelloImpl();
 
            // Start RMI registry on port 1099
            LocateRegistry.createRegistry(1092);
 
            // Bind the object to the name "HelloService"
            Naming.rebind("HelloService", obj);
 
            System.out.println("Server ready...");
        } catch (Exception e) {
            System.out.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}