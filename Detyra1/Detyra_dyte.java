package Detyra1;

import java.util.concurrent.*;
import java.util.concurrent.locks.*;
import java.util.Random;
import java.util.Random.*;

public class Detyra_dyte {
	// Krijojme nje objekt global "product" qe do menaxhoje stokun
		private static Product product = new Product();
		
		public static void main(String[] args) {
			// Kjo krijon nje executor qe krijon threads sa t'na duhen
			ExecutorService executor = Executors.newCachedThreadPool(); 
			
			// E bojm 10 here nje porosi, secila ne nje thread
			for (int i = 0; i < 10; i++) {
				// Nisim nje thread qe e bon nje porosi
				executor.execute(new Order());
			}
			
			// I thojme executor-it me u ndal masi t'kryehen threads qe jon nis
			executor.shutdown();
			
			// Presim sa te perfundojne krejt threads
			while (!executor.isTerminated()) {
				// Ktu veq rrijm tu prit haha
			}
			
			// Printojme sa ka met stok mas krejt porosive
			System.out.println("stock value is now " + product.getStockValue());
		}

		// Kjo klase e perfaqeson nje porosi qe bohet prej nje thread-i
		public static class Order implements Runnable {

			@Override
			public void run() {
				// Gjeneron rastesisht sa produkte dmth sasia qe po porosit ky thread (1 deri 10)
				int randomQuantity = (int)(Math.random() * 10) + 1;
				
				// Printo sasine qe e ka porosit ky thread
				System.out.println("Thread " + Thread.currentThread().getName() + " ordered " + randomQuantity + " items");
				
				// Thirr metoden qe zvoglon stokun
				product.orderProduct(randomQuantity);
			}
		}

		// Kjo klase menaxhon stokun dhe ka nje "lock" qe  mos me u perzi threads ndermjet veti
		public static class Product {
			private static Lock lock = new ReentrantLock(); // Kjo osht si dry apo cles per mos me leju dy threads me hy bashk
			
			private int stock = 100; // E fillojme me 100 "produkte" ne stok

			public int getStockValue() {
				// Kthen vleren sa ka met stok
				return stock;
			}

			public void orderProduct(int productItems) {
				// E marrim lock-in para se me ndryshu stokun
				lock.lock();
				try {
					// Zvoglojme stokun dhe sleep per me prit sikur proces real
					int newstock = stock - productItems;
					Thread.sleep(100); // pak pritje me e bo ma real hehe
					stock = newstock; // e vendosim stokun e ri
				}
				catch (InterruptedException ex) {
					// nese na nderpre thread-i, sbojm kurgjo
				}
				finally {
					// gjithmon e lirojme lock-in
					lock.unlock();
				}
			}
		}
	}