package Detyra1;

public class detyra_peste {
	public static void main(String[] args) {
		// Nisim loop prej 0 deri 29
		for(int i = 0; i < 30; i++) {
			
			// Kjo osht menyra e pare, e trashegojm klasen Thread
			Is_Prime_Number1 thread1 = new Is_Prime_Number1(i);
			thread1.start(); // e nisim threadin
			
			// Kjo osht menyra e dyte – perdorim Runnable
			Thread thread2 = new Thread(new Is_Prime_Number2(i));
			thread2.start(); // e nisim threadin
		}
	}

	// Klase që trashëgon prej Thread – menyra 1
	static class Is_Prime_Number1 extends Thread {
		private int number;

		public Is_Prime_Number1(int number) {
			this.number = number; // e ruajm numrin qysh vjen prej main-it
		}

		// Funksioni qe kontrollon a osht numer prim
		public static boolean isPrime(int n) {
			if (n <= 1) return false; // numrat <= 1 nuk jon prim
			for (int i = 2; i <= Math.sqrt(n); i++) {
				if (n % i == 0) return false; // nese ska mbetje, s’osht prim
			}
			return true;
		}

		// Ky run() thirret kur threadi startohet
		public void run() {
			if (isPrime(number)) {
				System.out.println(number + " osht prim - Me Thread");
			} else {
				System.out.println(number + " nuk osht prim - Me Thread");
			}
		}
	}

	// Klase qe implementon Runnable – menyra 2
	static class Is_Prime_Number2 implements Runnable {
		private int number;

		public Is_Prime_Number2(int number) {
			this.number = number; // ruajm numrin
		}

		// run() metoda kur thirret threadi
		@Override
		public void run() {
			if (isPrime(number)) {
				System.out.println(number + " osht numër prim - Me Runnable");
			} else {
				System.out.println(number + " nuk osht numër prim - Me Runnable");
			}
		}

		// Kjo metode llogarit a osht numer prim, njejt si te tjetra
		public boolean isPrime(int n) {
			if (n <= 1) return false;
			for (int i = 2; i <= Math.sqrt(n); i++) {
				if (n % i == 0) return false;
			}
			return true;
		}
	}
}