package SistemiVotimitElektronik;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;

public class Client {
	public static void main(String[] args) {
		int number_of_votes = 100;
		String[] partite = { "A", "B", "C", "D" };

		for (int i = 0; i < number_of_votes; i++) {
			int numri_klientit = i;
			new Thread(() -> {
				try {
					// Sleep between 0 and 100 milliseconds (random delay)
					Thread.sleep(new java.util.Random().nextInt(100));

					try (Socket socket = new Socket("localhost", 8031);
							ObjectOutputStream objectOutputStream = new ObjectOutputStream(socket.getOutputStream())) {

						Random rand = new Random();
						String username = "klienti" + numri_klientit;
						String partia = partite[rand.nextInt(partite.length)];

						Votuesi votuesi = new Votuesi(username, partia);
						objectOutputStream.writeObject(votuesi);
						objectOutputStream.flush();

						System.out.println("Thread " + Thread.currentThread().getName() + " dergoi voten: " + username
								+ " -> " + partia);

					}
				} catch (IOException ex) {
					System.err.println("Gabim ne thread " + Thread.currentThread().getName() + ": " + ex.getMessage());
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}).start();
		}
	}
}