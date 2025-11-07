package Detyra2;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;

public class Server {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//this is port, first of all we should keep in mind to change the value 
		//after each session so we dont get an error saying that the port is already used
		
		int port =8005 ; //next for example try it with 8006
		//this is a hashmap that contains some names i put in like Shkemb Erisa Lule
		//those are students that have grades
		  HashMap<String, Double> studentet = new HashMap<>();
	        studentet.put("Shkemb", 10.0);
	        studentet.put("Erisa", 8.0);
	        studentet.put("Lule", 9.0);
		//i added a try catch cuz then it doesnt work, by java its by default to always
	        // have a try catch block when we use server sockets
		try {
		ServerSocket serversocket = new ServerSocket(port);
		//i printed when the server starts to run
		System.out.println("Serveri is running");
		//while there is the socket open
		while (true) {
			//then i created a client socket thats supposed to listen to the port 
			// and use accept method to get any input
			Socket clientSocket = serversocket.accept();
			//data input is meant to get the data that are incomming in the socket 
			DataInputStream input = new DataInputStream (clientSocket.getInputStream());
			// data output is meant to sedn the data that the server will respond to the client
			DataOutputStream output = new DataOutputStream(clientSocket.getOutputStream());
			// this is a variable i declared as emri, and it stored the vlaue it gets from the input, by using
			//the method to read the data reeadUTF for strings
			String emri =input.readUTF();
			//then i print the name of the requestsed student 
			System.out.println("Received request for student: " + emri);
			
			//i store the value grade from the hashmap
			//after i look for its presence in the map with the method getOrDefault
			//if the name is not there  i return -1
		double grade = studentet.getOrDefault(emri, -1.0);
		// here i output the value i get from the line above
		output.writeInt((int)grade);
        System.out.println("grade sent: "+ grade);	
        
        
			
		}
		}catch(IOException ex){
			System.err.println(ex);
			
		}

	}

}
