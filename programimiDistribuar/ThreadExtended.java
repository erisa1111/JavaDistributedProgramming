package programimiDistribuar;

public class ThreadExtended extends Thread {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

	}
	public void run() {
		for(int i=0; i<5; i++) {
			System.out.println("hello: " + i + " thread: "+ Thread.currentThread().getName());
			try {
				Thread.sleep(100);
			}
			catch(InterruptedException e){
				e.printStackTrace();
			}
		}
		
	}

}
