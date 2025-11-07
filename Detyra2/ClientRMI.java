package Detyra2;


import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class ClientRMI {

    public static void main(String[] args) {
        try {
            // i connected on regirstry with on local host so it means on my computer on port 1099
            Registry registry = LocateRegistry.getRegistry("localhost", 2000);//change to 2001

            // on the regirsty we declared we look for the object with name GradeSErvice
            GradeFromServerInterface stub = (GradeFromServerInterface) registry.lookup("GradeService");

            // again scanner to get the input from the client 
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.print("write the name : ");
                String name = scanner.nextLine();

                // just a special case if the user wants to exit from the scanner
//                if (name.equalsIgnoreCase("exit")) {
//                    System.out.println("Klienti po mbyllet...");
//                    break;
//                }

                // i called the method that is in server getGrade
                double grade =(int) stub.getGrade(name);
                

                // if the student is not found
                if (grade == -1) {
                    System.out.println("the student is not found: " + name + ", grade: -1");
                } else {
                	// if it is found then it returns the grade for that student
                    System.out.println("student s grade " + name + " is: " + (int)grade);
                }
            }

            // mbyll scannerin
            //scanner.close();

        } catch (Exception e) {
            System.err.println("there is an error sorry: " + e.toString());
            e.printStackTrace();
        }
    }
}

