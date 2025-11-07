package programimDistribuarU;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class detyra3 {
    public static void main(String[] args) {
       
        
    	 List<Integer> numbers = IntStream.rangeClosed(1, 1000000).boxed().collect(Collectors.toList());
        long startTime = System.currentTimeMillis();
        int sum = numbers.parallelStream().mapToInt(Integer::intValue).sum();
       long endTime = System.currentTimeMillis();
        
        System.out.println("Sum: " + sum);
        System.out.println("Time taken with parallel stream: " +(startTime-endTime)+ "milisekonda" );
    }
}
