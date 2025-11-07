package programimiDistribuar;
import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

public class ParallelSum1 {
    public static void main(String[] args) {
        // Create a list
        final int N = 9000000;
        double[] list = new double[N];
        for (int i = 0; i < list.length; i++)
            list[i] = Math.random(); // Filling array with random values

        long startTime = System.currentTimeMillis();
        System.out.println("\nThe sum is " + sum(list));
        long endTime = System.currentTimeMillis();
        
        System.out.println("Number of processors: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Time: " + (endTime - startTime) + " milliseconds");
    }

    public static double sum(double[] list) {
        ForkJoinPool pool = new ForkJoinPool();
        return pool.invoke(new SumTask(list, 0, list.length));
    }

    private static class SumTask extends RecursiveTask<Double> {
        private static final int THRESHOLD = 10000;
        private final double[] list;
        private final int low;
        private final int high;

        public SumTask(double[] list, int low, int high) {
            this.list = list;
            this.low = low;
            this.high = high;
        }

        @Override
        public Double compute() {
            if (high - low < THRESHOLD) {
                double sum = 0;
                for (int i = low; i < high; i++)
                    sum += list[i];
                return sum;
            } else {
                int third1 = low + (high - low) / 3;
                int third2 = low + 2 * (high - low) / 3;

                SumTask task1 = new SumTask(list, low, third1);
                SumTask task2 = new SumTask(list, third1, third2);
                SumTask task3 = new SumTask(list, third2, high);

                task1.fork();
                task2.fork();
                double result3 = task3.compute(); // Compute one part immediately
                double result1 = task1.join();
                double result2 = task2.join();

                return result1 + result2 + result3;
            }
        }
    }
}

