package programimiDistribuar;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class SynchronizedSum {
    private static Account accountWithoutSync = new Account(false);
    private static Account accountWithSync = new Account(true);

    public static void main(String[] args) {
        System.out.println("Running without synchronization...");
        runThreads(accountWithoutSync);
        System.out.println("Sum without synchronization: " + accountWithoutSync.getBalance());

        System.out.println("\nRunning with synchronization...");
        runThreads(accountWithSync);
        System.out.println("Sum with synchronization: " + accountWithSync.getBalance());
    }

    private static void runThreads(Account account) {
        ExecutorService executor = Executors.newCachedThreadPool();

        // Create and launch 1,000 threads
        for (int i = 0; i < 1000; i++) {
            executor.execute(new AddOneTask(account));
        }

        executor.shutdown();

        // Wait until all tasks are finished
        while (!executor.isTerminated()) {
        }
    }

    // A thread for adding 1 to the sum
    public static class AddOneTask implements Runnable {
        private final Account account;

        public AddOneTask(Account account) {
            this.account = account;
        }

        public void run() {
            account.increment();
        }
    }

    // An inner class for Account (wrapper for sum)
    public static class Account {
        private int sum = 0;
        private final Lock lock = new ReentrantLock();
        private final boolean useSync;

        public Account(boolean useSync) {
            this.useSync = useSync;
        }

        public int getBalance() {
            return sum;
        }

        public void increment() {
            if (useSync) {
                lock.lock(); // Acquire the lock for synchronization
            }

            try {
                int newSum = sum + 1;

                // Adding a small delay to emphasize race conditions
                Thread.sleep(2);

                sum = newSum;
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            } finally {
                if (useSync) {
                    lock.unlock(); // Release the lock
                }
            }
        }
    }
}