package programimDistribuarU;
import java.util.concurrent.*;

public class ExecutorServiceShutdownDemo1 {

	public static void main(String[] args) {
      
        ExecutorService executorService = Executors.newFixedThreadPool(3);

       
        for (int i = 0; i < 5; i++) {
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

     
        try {
            while (true) {
            
                System.out.println("Active threads: " + ((ThreadPoolExecutor) executorService).getActiveCount());

                if (((ThreadPoolExecutor) executorService).getActiveCount() == 0) {
                    System.out.println("All tasks are complete, shutting down executor...");
                    executorService.shutdown(); 
                    break;
                }

         
                Thread.sleep(1000);
            }

  
            if (!executorService.awaitTermination(2, TimeUnit.SECONDS)) {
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