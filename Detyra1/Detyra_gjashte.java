package Detyra1;
import java.util.concurrent.*;
import java.util.*;

public class Detyra_gjashte {
	public static void main(String[] args) {
	// krijojme ni treg me kapacitet 2 per secilen frut
			Tregu tregu = new Tregu(2);

			// krijojme fermerat qe do sjellin fruta
			Thread f1 = new Thread(new Fermeri("Fermeri A", "Molle", tregu));
			Thread f2 = new Thread(new Fermeri("Fermeri B", "Rrush", tregu));
			Thread f3 = new Thread(new Fermeri("Fermeri C", "Dardhe", tregu));
			Thread f4 = new Thread(new Fermeri("Fermeri D", "Kivi", tregu));

			// krijojme klientat qe blejn fruta
			Thread c1 = new Thread(new Customer("Klienti 1", tregu));
			Thread c2 = new Thread(new Customer("Klienti 2", tregu));
			Thread c3 = new Thread(new Customer("Klienti 3", tregu));
			Thread c4 = new Thread(new Customer("Klienti 1", tregu));

			// startojme threadat e fermerave
			f1.start();
			f2.start();
			f3.start();
			f4.start();

			// startojme klientat
			c1.start();
			c2.start();
			c3.start();
			c4.start();
			// nese don, aktivizo edhe tjeret
			// c5.start(); c6.start(); c7.start(); c8.start(); c9.start();
		}
	}

	// klasa Tregu, mban stockun e frutave
	class Tregu {
		private Map<String, BlockingQueue<String>> stoku;

		public Tregu(int fruit_capacity) {
			stoku = new HashMap<>();
			stoku.put("Molle", new ArrayBlockingQueue<>(fruit_capacity));
			stoku.put("Dardhe", new ArrayBlockingQueue<>(fruit_capacity));
			stoku.put("Kivi", new ArrayBlockingQueue<>(fruit_capacity));
			stoku.put("Dredhez", new ArrayBlockingQueue<>(fruit_capacity));
			stoku.put("Banane", new ArrayBlockingQueue<>(fruit_capacity));
			stoku.put("Rrush", new ArrayBlockingQueue<>(fruit_capacity));
			stoku.put("Shalqi", new ArrayBlockingQueue<>(fruit_capacity));
			stoku.put("Portokall", new ArrayBlockingQueue<>(fruit_capacity));
		}

		// metoda per me shit fruta n’treg
		public void sellFruit(String fruit, String farmer) throws InterruptedException {
			BlockingQueue<String> queue = stoku.get(fruit);
			queue.put(fruit); // e shtojme frutin n’stock
			System.out.println(farmer + "  ka sjellur nje  " + fruit +" ne treg");
		}

		// metoda per me ble fruta prej tregut
		public void buyFruit(String fruit, String customer) throws InterruptedException {
			BlockingQueue<String> queue = stoku.get(fruit);
			String fruit_bought = queue.take(); // marrim nje frut prej stockut
			System.out.println(customer + " bleu nje " + fruit_bought);
		}
	}

	// klasa Fermeri, sjell fruta n’treg
	class Fermeri implements Runnable {
		private Tregu tregu;
		private String fruit;
		private String farmer_name;

		public Fermeri(String name, String fruit, Tregu tregu) {
			this.tregu = tregu;
			this.fruit = fruit;
			this.farmer_name = name;
		}

		@Override
		public void run() {
			try {
				while (true) {
					tregu.sellFruit(fruit, farmer_name);
					Thread.sleep((long) (Math.random() * 100)); // pushim i shkurte
				}
			} catch (InterruptedException e) {
				System.out.println("shitja e " + farmer_name + " u nderpre.");
			}
		}
	}

	// klasa Customer, blen fruta n’treg
	class Customer implements Runnable {
		private Tregu tregu;
		private String customer_name;
		private String[] fruits = { "Molle", "Dardhe", "Portokall", "Shalqi", "Dredhez", "Kivi", "Banane", "Rrush" };
		List<String> fruitList = new ArrayList<>(Arrays.asList(fruits));

		public Customer(String customer_name, Tregu tregu) {
			this.customer_name = customer_name;
			this.tregu = tregu;
		}

		@Override
		public void run() {
			try {
				while (true) {
					Collections.shuffle(fruitList); // i perziejm frutat random
					for (String fruit : fruitList) {
						tregu.buyFruit(fruit, customer_name);
						Thread.sleep(100); // pushim pak mas seciles blerje
					}
				}
			} catch (InterruptedException e) {
				System.out.println("blerja e " + customer_name + " u nderpre.");
			}
		}
	}






























