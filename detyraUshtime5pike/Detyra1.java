package detyraUshtime5pike;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class Detyra1 {
    //Account account = new Account();
	// i kom deklaru sekondad per withdraw edhe per deposit
	//veq qe me keep track edhe me tregu ne console per me pa se sa 
	//aktualisht po presim ne mes threads
	//psh ne withdraw pritet nga 3 sekonda per secilin withdraw e shohim ne output se kemi vlera 0,3,6,9,12...
	// per cdo deposit pritet nga 2 sekonda pra do te shohim vlerat e sekondave si 0,2,4,6,8,10...
	public static int seconds_w;
	public static int seconds_d;
	public static void main(String[] args) {
	   //e inicializojm variablen account
       Account account = new Account();
       //ekzekutori me perkatesisht 2 threads
        ExecutorService executor = Executors.newFixedThreadPool(2);
        Random random = new Random();
//   threadi i pare per taskun e deposites
        executor.execute(new DepositClass(account, random));
        // threadi i dyte per taskun e withdraw
        executor.execute(new WithdrawClass(account, random));

}
	
//klasa account e cila i ka dy metoda withdraw edhe deposit

static class Account {
	 private final ReentrantLock lock = new ReentrantLock();
	 private final Condition kushti = lock.newCondition();
	
	private int balance=0;
	
	public void deposit(int amount, String thread_name) {
		System.out.println();
		System.out.println("Po ndodhe nje deposite");
	//perdorim lock
        lock.lock();
        try {
        	//rritet balanci per nje vlere te caktuar random nga 10-50
            balance += amount;
            System.out.println( thread_name +" depozitoi " + amount + " euro. "+"shuma e balancit eshte" + balance + " euro.");
            System.out.println("sekondad per deposit: "+seconds_d);
           //kushti per me i sinjalizu te gjith threadat e tjere qe po presin per me u ekzekutu
            kushti.signalAll(); 
        } finally {
        	//gjithmone e lirojm lock-un
            lock.unlock();
        }
    }
	
	//metoda per terheqje
	 public void withdraw(int amount,  String thread_name) {
		
		 System.out.println();
			System.out.println("Po ndodhe nje withdraw");
			
	        lock.lock();
	        try {
	        	//nese balanci eshte ma pak se sa shuma qe po dojm me terhek, duhet me prit per me u bo depositime te reja
	            while (balance < amount) {
	                System.out.println(thread_name+" po pret per depositim te parave sepse nuk ka mjaftueshem. U kerkuan " + amount + " Balanci eshte  " + balance);
	                //kushti per me prit
	                kushti.await();
	            }
	            //zbresim vleren qe po dojm me terhek nga balanci
	            balance =balance- amount;
	            System.out.println(thread_name+" terhoqi "+amount+" euro. Balanci i mbetur eshte "+balance +" euro");
	            System.out.println("sekondad per withdraw: "+seconds_w);
	        } catch (InterruptedException e) {
	            Thread.currentThread().interrupt();
	        } finally {
	            lock.unlock();
	        }
	    }
	
}
//klasa withdraw qe e kryen nje task duke e implementu metoden e withdraw te marre nga Account
static class WithdrawClass implements Runnable {
    private final Account account;
    private final Random random;

    //konstruktori
    public WithdrawClass(Account account, Random random) {
        this.account = account;
        this.random = random;
    }

    @Override
    public void run() {
        while (true) {
        	//caktoje nje vlere random nga 10-30 per me terhek nga balanci
            int shuma = 10 + random.nextInt(20);
            //terheqe ate shume apo vlere 
            account.withdraw(shuma, "Thread2");
            try {
            	//prit 3 seconda deri sa te ekzekutohet threadi i  nje withdraw te rradhes
                Thread.sleep(3000);
                //ruaje vleren e sekondave per me pa se si po inkrementohen sekondad gjate procesit 
                seconds_w= seconds_w+3;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}


 static class DepositClass implements Runnable{

	 private final Account account;
     private final Random random;

     public DepositClass(Account account, Random random) {
         this.account = account;
         this.random = random;
     }

     @Override
     public void run() {
         while (true) {
             int shuma = 10 + random.nextInt(40);
             account.deposit(shuma, "Thread1");
             try {
            	 //prit 2 sekonda deri sa te ekzekutohet threadi per depositen e rradhes
                 Thread.sleep(2000);
                 //ruaje vleren e sekondave per me pa se si po inkrementohen sekondad gjate procesit 
                 seconds_d=seconds_d+2;
             } catch (InterruptedException e) {
                 Thread.currentThread().interrupt();
                 break;
             }
         }
     }
 }}