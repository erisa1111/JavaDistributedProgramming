package Student;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class MultipleClients {
	public static void main (String [] args) {
		int countClients=0;
		 InetAddress inetAddress;
		try {
		    ServerSocket  serverSocket = new ServerSocket(8000);
		    while(true) {
		    	
		    Socket socket = serverSocket.accept();
		    countClients++;
		    
		    System.out.println("New client connected to the server");
		    
		   inetAddress= socket.getInetAddress();
		   System.out.println("Client host name is : "+ inetAddress.getHostName());
		   System.out.println("Client s address is : "+ inetAddress.getHostAddress());
		   
		   Thread thread = new Thread(new HandleClient(socket));
		   thread.start();
		    
		    
		    }
		    
	     }catch (IOException ex) {
	    	 System.err.println(ex);
	     }  
    }
	static class HandleClient implements Runnable{
		Socket socket;
		DataInputStream inputFromClient;
		DataOutputStream outputToClient;
		public HandleClient(Socket socket) {
			this.socket=socket;
		}
		@Override
		public void run() {
			// TODO Auto-generated method stub
			try {
				inputFromClient = new DataInputStream (socket.getInputStream());
				outputToClient = new DataOutputStream(socket.getOutputStream());
				
				double input = inputFromClient.readDouble();
				double result = input *5;
				outputToClient.writeDouble(result);
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			
		}
		
		
	}
	

}

