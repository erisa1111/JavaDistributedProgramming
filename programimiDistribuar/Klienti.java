package programimiDistribuar;

import java.rmi.Naming;
import java.rmi.Remote;
import java.rmi.RemoteException;


public class Klienti {
    public static void main(String[] args) {
        try {
            // Lookup the remote object
            Hello1 hello = (Hello1) Naming.lookup("rmi://localhost/HelloService");
 
            // Call the remote method
            String message = hello.sayHello();
 
            System.out.println("Message from server: " + message);
        } catch (Exception e) {
            System.out.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
 
