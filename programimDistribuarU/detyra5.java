package programimDistribuarU;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class detyra5 {
	public static void main(String[] args) {
   
        List<Integer> numbers = new ArrayList<>();
        for (int i = 1; i <= 1000; i++) {
            numbers.add(i);
        }

        ExecutorService executor = Executors.newFixedThreadPool(4);

     
        long startTime = System.currentTimeMillis();
        executor.submit(new Runnable() {
            @Override
            public void run() {
            	int sum = numbers.parallelStream().mapToInt(Integer::intValue).sum();
                System.out.println("Shuma: " + sum);
             
            }
        });
        long endTime = System.currentTimeMillis();

        executor.shutdown();

        System.out.println("koha qe nevojitet: " + (endTime - startTime) + " ms");
    }
}