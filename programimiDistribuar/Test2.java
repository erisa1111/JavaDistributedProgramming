package programimiDistribuar;

public class Test2 implements Runnable {
	public static void main(String[] args) throws InterruptedException {
		new Test2();
	}

	public Test2() throws InterruptedException {
		//Thread thread = new Thread(this);
		Thread.sleep(1000);
	}

	public synchronized void run() {
	}
}
