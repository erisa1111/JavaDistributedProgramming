package programimDistribuarU;

public class ush1 extends Thread{
	
	 public void run() {
		 for(int i=0; i<10; i++) {
	        System.out.println(i);
	        System.out.println();
	    }}
	 

	  
	public static void main(String[] args) {

		 ush1 thread = new ush1();
	        thread.start();

	}

}
