package programimiDistribuar;

public class test1 implements Runnable {
	public static void main(String[] args) {
		new test1();
//		test1 task=new test1();
//		Thread t = new Thread(task);
//		t.start();
	}

	public test1() {
		Thread t = new Thread(this);
		t.start();
		//t.start();
	}

	public void run() {
		System.out.println("test");
	}
}
