package Detyra2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Client {
	public static void main(String [] args) {
		// i declare a scanner to make sure i have a way to give input 
		Scanner scanner = new Scanner(System.in);	
		//host isgonna be localhost because im testing in my computer
		String hosti = "localhost";
		//port should be the same as in Server class, also should change every session
		int port= 8005; //next for example try it with 8006
		
		try {
			// this is the socket where this client will communicate with the server
			// since this is the client i give it parameters like hosti and port
		Socket socket= new Socket(hosti, port);
		while(true) {
			//same as in class server these are meant to get and send data from the socket
			//to each other server / client
		DataInputStream input = new DataInputStream (socket.getInputStream());
		DataOutputStream output = new DataOutputStream (socket.getOutputStream());
		
		// i declare a variable name where i store the value i get from the scanner for example
		//Erisa, Shkemb, or any name
		String name= scanner.nextLine();
		// i output the value of name to the socket so i can send to the server
		// with method writeUTF
		output.writeUTF(name);
		// is store the  value i get from the server which is grade
		int grade = input.readInt();

		// i check if grade is -1 i should print a message that there isnt found any student with that name and return -1
		if (grade == -1) {
	        System.out.println("There isnt found a student with that name :  "+ name+ " therefore grade is :"+ grade);	
	        }
		// else i print the name of the student and its grade
			else {
				System.out.println("Grade for student: "+" name  is "+ grade);
			}
		
		//socket.close();
		
		}}
		catch(IOException ex) {
			System.err.println(ex);
		}
	}

}
