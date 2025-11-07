package programimDistribuarU;
import java.util.concurrent.RecursiveTask;
import java.util.concurrent.ForkJoinPool;

class shuma extends RecursiveTask<Long> {
    private static final int target = 10000;
    private int start, end;
    
    public shuma(int start, int end) {
        this.start = start;
        this.end = end;
    }
    
    @Override
    protected Long compute() {
        if (end - start <= target) {
            long sum = 0;
            for (int i = start; i <= end; i++) {
                sum += i;
            }
            return sum;
        } else {
            int mid = (start + end) / 2;
            shuma leftTask = new shuma(start, mid);
            shuma rightTask = new shuma(mid + 1, end);
            leftTask.fork();
            long rightResult = rightTask.compute();
            long leftResult = leftTask.join();
            return leftResult + rightResult;
        }
    }
}

public class detyra2 {
    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();
        shuma task = new shuma(1, 1000000);
        long result = pool.invoke(task);
        System.out.println("Sum of numbers from 1 to 1000000: " + result);
    }
}
