package programimiDistribuar;

import java.rmi.*;
import java.rmi.registry.LocateRegistry;
import java.rmi.server.UnicastRemoteObject;
interface Hello1 extends Remote {
    String sayHello() throws RemoteException;
}
 
// Server Class (Implementation)
class HelloImpl extends UnicastRemoteObject implements Hello1 {
    protected HelloImpl() throws RemoteException {
        super();
    }
 
    @Override
    public String sayHello() throws RemoteException {
        return "Hello from RMI Server!";
    }
}
 
// Server Program
public class ServerTest {
    public static void main(String[] args) {
        try {
            // Create an instance of the implementation
            HelloImpl obj = new HelloImpl();
 
            // Start RMI registry on port 1099
            LocateRegistry.createRegistry(9011);
 
            // Bind the object to the name "HelloService"
            Naming.rebind("HelloService", obj);
 
            System.out.println("Server ready...");
        } catch (Exception e) {
            System.out.println("Server exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
