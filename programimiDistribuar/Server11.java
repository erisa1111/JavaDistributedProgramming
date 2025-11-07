package programimiDistribuar;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Server11 {
    public static void main(String[] args) {
        try {
            // Krijo registry në portin 1099
            LocateRegistry.createRegistry(1099);

            // Krijo një instancë të CalculatorImpl
            Calculator1 calc = new CalculatorImpl();

            // Regjistro objektin në RMI Registry
            Naming.rebind("CalculatorService", calc);

            System.out.println("Serveri eshte gati.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}