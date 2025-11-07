package BMI;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Client {
	public static void main(String [] args) {
		DataInputStream inputFromServer;
		DataOutputStream outputToServer;
		try {
		Socket socket = new Socket ("localhost", 8002);
		
		inputFromServer = new DataInputStream(socket.getInputStream());
		outputToServer = new DataOutputStream(socket.getOutputStream());
		
		double weight;
		double height;
		Scanner scanner = new Scanner (System.in);
		
		System.out.print("Enter your weight: ");
		weight = scanner.nextDouble();
		System.out.println("Enter your height: ");
		height = scanner.nextDouble();
		
		outputToServer.writeDouble(weight);
		outputToServer.writeDouble(height);
		
		
		double BMI = inputFromServer.readDouble();
		System.out.println("BMI e kalkuluar nga serveri per peshen dhe gjatesine e dhene eshte: "+ BMI);
		
		}
		catch(IOException ex) {
			System.err.println(ex);
		}
	}

}
