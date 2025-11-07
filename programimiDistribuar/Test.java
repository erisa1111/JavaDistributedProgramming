package programimiDistribuar;

public class Test implements Runnable {
	public static void main(String[] args) {
	     new Test();
//		Test task = new Test();
//     	new Thread(task).start();
	}
	//ku kemi perdor koment dmth osht gabim!!
	//qikjo menyre osht gabim se e thirr edhe niher konstruktorin
	//its like infinite recursion 

	public Test() {
//		Test task = new Test();
//	    new Thread(task).start();
		 new Thread(this).start();
	}

	public void run() {
		System.out.println("test");
	}
}
