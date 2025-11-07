package programimDistribuarU;
import java.util.Arrays;
import java.util.Random;

import jdk.internal.org.jline.utils.ShutdownHooks.Task;

public class detyra4 {
    public static void main(String[] args) {
        int[] largearray = new int[1000000];
        Random random = new Random();
        
        for (int i = 0; i < largearray.length; i++) {
            largearray[i] = random.nextInt(1000000);
        }
        
        long startTime = System.currentTimeMillis();
        Arrays.parallelSort(largearray);
        
        long endTime = System.currentTimeMillis();
        
        System.out.println("Array sorted using parallelSort.");
        System.out.println("Time taken: " + (endTime - startTime) + " ms");
        
    }
}
