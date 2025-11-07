package Detyra1;
import java.util.concurrent.*;

public class Detyra_pare {
	
	public static void main(String[]  args) {
		
   // Krijojm nje "executor" qe i menaxhon threads - s'ka limit, sa t'na duhen i krijon vet	
	ExecutorService executor = Executors.newCachedThreadPool(); 
	//executor.execute(new IncreaseValue());
	 
	// Ktu e bojna nje loop prej 0 deri 9 (pra 10 here)
	for(int i=0; i<10; i++) {
		executor.execute(new IncreaseValue());
	}
	// Pasi i nisim krejt threads, i thojm executor-it "stop", mos krijo ma tjer
	executor.shutdown();
	
	while(!executor.isTerminated()) {
		//presim deri sa te perfundojn te gjith threads
	}
	// Kur krejt threads kan perfundu, printojm vleren perfundimtare
	System.out.println("Vlera perfundimtare eshte:"+ IncreaseValue.return_value());
	}

}

class IncreaseValue implements Runnable {
	// Kjo eshte vlera qe kena me bo increment – statike, pra e perbashket për krejt threads
	private static int value =0;

	@Override
	public void run() {
		// TODO Auto-generated method stub
		// Kur nje thread starton, e thirr kete metode qe e rrit vleren per 1
		increment_value();
		
	}
	public static void increment_value() {
		// E rrit vleren per 1
		value++;
	}
	public static int return_value() {
		// E kthen vleren aktuale
		return value;
	}
//	
//	Ky kod nuk eshte "thread-safe" – dmth, nese shume threads bojne value++ ne te
//	njejten kohe, mund te ndodhe qe ndonje rritje te humbet (p.sh. pritje
//    që rezultati me qene 10, po del 7 ose 8). Per me e bo safe, duhet me perdor synchronized
}

