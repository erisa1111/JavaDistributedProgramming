package ushtrim1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {

	public static void main(String[] args)  {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		DataInputStream inputFromClient;
		DataOutputStream outputToClient;
		double totalAmount;
		double amountPerMonth;
		try {
		ServerSocket serverSocket = new ServerSocket(8000);
		Socket socket = serverSocket.accept();
		
		inputFromClient = new DataInputStream(socket.getInputStream());
		outputToClient = new DataOutputStream(socket.getOutputStream());
		
		double anualIncome = inputFromClient.readDouble();	
		int months = inputFromClient.readInt();
		double loan = inputFromClient.readDouble();
		
		double interest = 0.05;
	    totalAmount = loan + (loan* interest);
	    amountPerMonth = totalAmount/12;
	    
	    outputToClient.writeDouble(totalAmount);
	    outputToClient.writeDouble(amountPerMonth);
	   
		
		
		}catch(IOException ex){
			ex.printStackTrace();
			
		}
		
		
	}

}
