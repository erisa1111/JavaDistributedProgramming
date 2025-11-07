package programimDistribuarU;

public class ush2 extends Thread{
	 public void run() {
		 for(int i=0; i<5; i++) {
	        System.out.println("Duke Ekzekutuar...");
	        try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	    }}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ush2 th1= new ush2();
		th1.start();

	}



}
