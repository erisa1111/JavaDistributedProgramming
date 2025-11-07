package ushtrim;

import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            // Lookup the remote object
            Hello hello = (Hello) Naming.lookup("rmi://localhost/HelloService");
 
            // Call the remote method
            String message = hello.sayHello("Erisa");
 
            System.out.println("Message from server: " + message);
        } catch (Exception e) {
            System.out.println("Client exception: " + e.toString());
            e.printStackTrace();
        }
    }
}
 
