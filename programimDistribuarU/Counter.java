package programimDistribuarU;

public class Counter{
	
	int count=0;
	public Counter() {
	
	    Thread thread1 = new Thread(new Increment());
		Thread thread2 = new Thread(new Increment());
		thread1.start();
		thread2.start();
		 try {
		        thread1.join(); 
		        thread2.join(); 
		    } catch (InterruptedException e) {
		        e.printStackTrace();
		    }

		    System.out.println(count); 
		}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new Counter();
		
		

	}
	public synchronized void increment() {
		count=count+1;
	}
	class Increment implements Runnable{


		@Override
		public void run() {
			// TODO Auto-generated method stub
		
			for (int i=0; i<1000; i++) {
				increment();
		
		}
			System.out.println("Thread: "+count);
	     
		
	}}



}




