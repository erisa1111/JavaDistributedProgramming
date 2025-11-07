package programimiDistribuar;
 import java.math.BigDecimal;
 import javafx.animation.*;
import java.math.RoundingMode;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CalculatePi {

	 private static final int SCALE = 50;
	    private static final long TERMS = 1000000L;
	    private static final int THREADS = 4;

	    public static void main(String[] args) throws InterruptedException, ExecutionException{
	        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
	        Future<BigDecimal>[] results = new Future[THREADS];

	        for (int i = 0; i < THREADS; i++) {
	            final int threadIndex = i;
	            results[i] = executor.submit(() -> {
	                BigDecimal sum = BigDecimal.ZERO;
	                for (long k = threadIndex; k < TERMS; k += THREADS) {
	                    BigDecimal term = BigDecimal.valueOf((k % 2 == 0) ? 1 : -1)
	                            .divide(BigDecimal.valueOf(2 * k + 1), SCALE, RoundingMode.HALF_EVEN);
	                    sum = sum.add(term);
	                }
	                return sum;
	            });
	        }

	        BigDecimal pi = BigDecimal.ZERO;
	        for (Future<BigDecimal> result : results) {
	            pi = pi.add(result.get());
	        }
	        executor.shutdown();
	        System.out.println("Calculated PI: " + pi.multiply(BigDecimal.valueOf(4)));
	    }

}
