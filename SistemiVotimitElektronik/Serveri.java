package SistemiVotimitElektronik;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ConcurrentHashMap;

public class Serveri {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int porti = 8006;
		ConcurrentHashMap<String, String> user_votes = new ConcurrentHashMap<String, String>();
		
		ConcurrentHashMap<String, Integer> votat_per_parti = new ConcurrentHashMap<>();
		String [] partite = {"A", "B", "C", "D"};
		
		// e inicializojme secilen parti me vota 0 ne fillim
		for (int i=0; i<partite.length; i++) {
			votat_per_parti.put(partite[i], 0);
		}
		
		
		try (ServerSocket serverSocket = new ServerSocket(porti)) {
            System.out.println("Serveri eshte duke pritur votues...");
            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("Klient i ri u lidh: " + socket);

                
                new Thread(() -> {
                	try 
                		   
                		 {
                		 ObjectInputStream objectInputStream = new ObjectInputStream(socket.getInputStream());
                		    while (true) {
                		    	Object obj = objectInputStream.readObject();
                		    	if (obj instanceof Votuesi) {
                		    	    Votuesi votuesi = (Votuesi) obj;
                		    	    String username = votuesi.getUsername();
                		    	    String partia = votuesi.getPartia();
                		    	    user_votes.put(username, partia);
                		    	    votat_per_parti.merge(partia, 1, Integer::sum);

                		    	}}
                		} catch (IOException | ClassNotFoundException e) {
                		    System.err.println("Gabim me klientin: " + e.getMessage());
                		}                }).start();
            }
        } catch (IOException ex) {
            System.err.println( ex.getMessage());
        }
    }
}
