package Detyra1;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class Detyra_trete {
	// e kemi nji tunel ku kalojn veturat, edhe dy vetura lejohen me kalu njeheresh
		private static Tunnel tunnel = new Tunnel();

		// kena nje counter per me dit sa vetura kan kalu
		private static int carsPassed = 0;

		// numrri qe i vendoset seciles veture per emertim (Car1, Car2,Car3, ..)
		private static int carNumber = 1;

		public static void main(String[] args) {
			// Krijojm nje executor qe bon menaxhimin e threads automatikisht
			ExecutorService executor = Executors.newCachedThreadPool();

			// nisim 100 vetura (threads) qe do kalojne tunelin
			for (int i = 0; i < 100; i++) {
				
				executor.execute(new PassInTunnel());
			}

			// E mbyllim executorin – nuk pranon ma threads t'reja
			executor.shutdown();

			// Presim derisa te perfundojne krejt threads
			while (!executor.isTerminated()) {
				//tu prit si shofer n'kolone HAHAHAHA 
			}
		}

		// Kjo klase e perfaqeson nje veture qe po kalon n’tunel
		public static class PassInTunnel implements Runnable {
			
			// Emri i vetures, p.sh. Car1, Car2, etj.
			String carName = "Car" + carNumber++;

			@Override
			public void run() {
				
				// vetura kalon ne tunel
				tunnel.pass();

				// Rrisim counterin qe me dit sa kan kalu (synchronized  mos me u perzi threads)
				synchronized (this) {
					carsPassed++;
				}

				// Printo kur nje veture e kalon tunelin
//				System.out.println("");
//				System.out.println("this round these cars passed:");
				System.out.println(carName + " has passed! Total cars passed: " + carsPassed);
			}
		}

		// Kjo klase e simulon tunelin me nje semafor qe lejon vetem 2 threads n’kohe
		public static class Tunnel {
			// Vetem 2 vetura lejohen me kalu pernjehere
			private static Semaphore semaphore = new Semaphore(2);

			public void pass() {
				
				try {
					// Merr leje me kalu tunelin (nese s’ka vend, pret)
					semaphore.acquire();

					// e simulojm kalimin me sleep 100ms 
					Thread.sleep(100);
				} catch (InterruptedException e) {
					// Nese thread-i nderpritet, printo errorin
					e.printStackTrace();
				} finally {
					// E lirojm lejen ose (permission) qe dikush tjeter me kalu
					semaphore.release();
				}
			}
		}
	}