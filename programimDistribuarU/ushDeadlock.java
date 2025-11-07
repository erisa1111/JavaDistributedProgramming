package programimDistribuarU;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ushDeadlock {
    private static final Lock lockA = new ReentrantLock();
    private static final Lock lockB = new ReentrantLock();

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            try {
                lockA.lock();
                System.out.println("Thread 1: Locked lockA");
                
                Thread.sleep(100);

                System.out.println("Thread 1: Waiting for lockB...");
                lockB.lock();
                System.out.println("Thread 1: Locked lockB");
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lockB.unlock();
                lockA.unlock();
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                lockB.lock();
                System.out.println("Thread 2: Locked lockB");

                Thread.sleep(100);

                System.out.println("Thread 2: Waiting for lockA...");
                lockA.lock();
                System.out.println("Thread 2: Locked lockA");
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                lockA.unlock();
                lockB.unlock();
            }
        });

        thread1.start();
        thread2.start();
    }
}
