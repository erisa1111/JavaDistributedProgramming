package programimDistribuarU;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// Task class implementing Runnable
class Task implements Runnable {
    private final int taskId;
    
    public Task(int taskId) {
        this.taskId = taskId;
    }
    
    @Override
    public void run() {
        System.out.println("Thread " + Thread.currentThread().getName() + " is executing Task " + taskId);
        try {
            Thread.sleep(1000); // Simulating work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Task " + taskId + " was interrupted");
        }
    }
}

public class FixedThreadPoolExample {
    public static void main(String[] args) {
        // Create a fixed thread pool with 3 threads
        ExecutorService executor = Executors.newFixedThreadPool(3);
        
        // Submit 6 tasks to the thread pool
        for (int i = 1; i <= 6; i++) {
            executor.submit(new Task(i));
        }
        
        // Properly shutdown the executor service
        executor.shutdown();
    }
}
