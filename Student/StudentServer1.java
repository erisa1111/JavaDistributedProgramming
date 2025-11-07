package Student;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class StudentServer1 {
	public static void main (String [] args) {
		
		ObjectInputStream inputFromClient; // input we re gonna get from client
		ObjectOutputStream outputToFile; //output we re gonna write down in a file 
		int port=9011;//port on which we operate
		
		try {
			//socket of the server where it listens for connections
		    ServerSocket serverSocket = new ServerSocket (8050);
		    // we listen for any possible client connection to our port
		    Socket socket = serverSocket.accept();
		    
		    inputFromClient = new ObjectInputStream (socket.getInputStream());
		    outputToFile = new ObjectOutputStream (new FileOutputStream("student.dat", true));
		    
		    try {
		        Object object= inputFromClient.readObject();
		        outputToFile.writeObject(object);
		    
		    }
		    catch(ClassNotFoundException err) {
		    	System.err.println(err);
		    }
		    
		    
		    
		}
		catch(IOException ex){
			System.err.println(ex);
		}
		
	}

}

