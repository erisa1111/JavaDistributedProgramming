package Detyra2;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;

//this class implements the interface i did
public class ServerRMI implements GradeFromServerInterface {

    // hashmap that stores the names and grades
    private HashMap<String, Double> studentet;

    public ServerRMI() {
        // e inicializojm mapin me disa studenta
        studentet = new HashMap<>();
        studentet.put("Shkemb", 10.0);
        studentet.put("Erisa", 8.0);
        studentet.put("Lule", 9.0);
    }

    // method that returns the grade for a specific name we give as input from client
    public double getGrade(String name) throws RemoteException {
        System.out.println("Kerkese prej klientit per studentin: " + name);
        return studentet.getOrDefault(name, -1.0);
    }

    public static void main(String[] args) {
        try {
            //i created an instance of the server with rmi
            ServerRMI server = new  ServerRMI();

            // we export the object to get used from the client
            GradeFromServerInterface stub = (GradeFromServerInterface) UnicastRemoteObject.exportObject((Remote) server, 0);

            // we create a regirsty in port 1099 u should change the port when testing like lets say 2001
            Registry registry = LocateRegistry.createRegistry(2000);

            //  i registered the object with this name "GradeService"
            // so when a client tries to connect it looks up for this specific name
            registry.rebind("GradeService", (Remote) stub);

            System.out.println("Serveri RMI is ready!");
        } catch (Exception e) {
            System.err.println("Serveri RMI has problems: " + e.toString());
            e.printStackTrace();
        }
    }
}
