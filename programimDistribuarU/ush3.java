package programimDistribuarU;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ush3 {
	int count=0;
	static Lock lock = new ReentrantLock();

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		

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
     
	
}}}

