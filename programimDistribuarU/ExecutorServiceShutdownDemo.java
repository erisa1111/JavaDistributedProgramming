package programimDistribuarU;

import java.util.concurrent.*;

public class ExecutorServiceShutdownDemo {

    public static void main(String[] args) {
      
        ExecutorService executorService = Executors.newCachedThreadPool();

     
        for (int i = 0; i < 6; i++) {
            final int taskId = i;
            executorService.submit(() -> {
                System.out.println("Task " + taskId + " is being executed by " + Thread.currentThread().getName());
                try {
                    
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println("Task " + taskId + " has completed.");
            });
        }

        
        executorService.shutdown();

        try {
            // 5 seconds
            if (!executorService.awaitTermination(5, TimeUnit.SECONDS)) {
                System.out.println("Timeout reached before all tasks completed. Forcing shutdown...");
                executorService.shutdownNow(); 
            } else {
                System.out.println("All tasks completed successfully.");
            }
        } catch (InterruptedException e) {
            
            System.out.println("Thread interrupted while waiting for tasks to complete.");
          
            executorService.shutdownNow();
        }
    }
}
