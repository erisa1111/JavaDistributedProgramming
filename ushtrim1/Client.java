package ushtrim1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Client {
	public static void main(String [] args) {
		
		try {
		Socket socket = new Socket ("localhost", 8000);
		
		DataInputStream inputFromServer;
		DataOutputStream outputToServer;
		
		Scanner scanner = new Scanner (System.in);
		System.out.print("Enter anual income: ");
		double anualIncome= scanner.nextDouble();
		System.out.print("Enter months:");
		int months = scanner.nextInt();
		System.out.print("Enter loan: ");
		double loan = scanner.nextDouble();
		
		
		
		outputToServer = new DataOutputStream(socket.getOutputStream());
		inputFromServer = new DataInputStream(socket.getInputStream());
		
		outputToServer.writeDouble(anualIncome);
		outputToServer.writeInt(months);
		outputToServer.writeDouble(loan);
		
		double totalAmount = inputFromServer.readDouble();
		double amountPerMonth = inputFromServer.readDouble();
		System.out.println("Rezultati nga serveri eshte, shuma totale  "+ totalAmount + "shuma per muaj "+ amountPerMonth);
		
		
		
		}
		catch(IOException ex) {
			System.err.println(ex);
			
		}
	}

}
