package programimiDistribuar;
import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

public class ParallelSum {
    public static void main(String[] args) {
        // Create a list
        final int N = 9000000;
        double[] list = new double[N];
        for (int i = 0; i < list.length; i++)
            list[i] = Math.random(); 

        long startTime = System.currentTimeMillis();
        System.out.println("\nThe sum is " + sum(list));
        long endTime = System.currentTimeMillis();
        
        System.out.println("Number of processors: " + Runtime.getRuntime().availableProcessors());
        System.out.println("Time: " + (endTime - startTime) + " milliseconds");
        
        //int cores = Runtime.getRuntime().availableProcessors();
        //System.out.println("Number of logical processors: " + cores);
    }

    public static double sum(double[] list) {
        RecursiveTask<Double> task = new SumTask(list, 0, list.length);
        ForkJoinPool pool = new ForkJoinPool();
        return pool.invoke(task);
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
                int mid = (low + high) / 2;
                SumTask left = new SumTask(list, low, mid);
                SumTask right = new SumTask(list, mid, high);

                left.fork(); 
                double rightResult = right.compute(); 
                double leftResult = left.join(); 

                return leftResult + rightResult;
            }
        }
    }
}
