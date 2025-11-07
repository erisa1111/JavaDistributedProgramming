package BMI;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
	
	public static void main (String [] args) {
		try {
		ServerSocket serverSocket = new ServerSocket (8002);
		Socket socket = serverSocket.accept();
		DataInputStream inputFromClient;
		DataOutputStream outputToClient;
		InetAddress inetAddress;
		
		inputFromClient =new DataInputStream(socket.getInputStream());
		outputToClient = new DataOutputStream(socket.getOutputStream());
		inetAddress = socket.getInetAddress();
		String addresa = inetAddress.getHostName();
		String emri = inetAddress.getHostAddress();
		double BMI;
	    double weight;
	    double height;
	    
	    weight = inputFromClient.readDouble();
	    height = inputFromClient.readDouble();
	    
	    BMI = weight*height/700;
	    
	    outputToClient.writeDouble(BMI);
	  
		
		
		}
		catch(IOException ex) {
			System.err.println(ex);
			
		}
		
	}

}
