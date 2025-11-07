package programimiDistribuar;

import java.rmi.Naming;

public class Client2 {
    public static void main(String[] args) {
        try {
            // Kërko objektin nga distanca
            Calculator1 calc = (Calculator1) Naming.lookup("rmi://localhost/CalculatorService");

            // Thirrja e metodave
            System.out.println("5 + 3 = " + calc.add(5, 3));
            System.out.println("10 - 4 = " + calc.subtract(10, 4));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}