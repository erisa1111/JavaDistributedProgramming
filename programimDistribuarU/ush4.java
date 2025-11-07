package programimDistribuarU;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ush4 {
	

    public static class Erisa implements Runnable {
        private Patookie patookie;

        public Erisa(Patookie patookie) {
            this.patookie = patookie;
        }

        public void run() {
            try {
                while (true) {
                    patookie.add(5);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }

    public static class Merjeme implements Runnable {
        private Patookie patookie;

        public Merjeme(Patookie patookie) {
            this.patookie = patookie;
        }

        public void run() {
            try {
                while (true) {
                    patookie.substract(5);
                    Thread.sleep(1000);
                }
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }

    private static class Patookie {
        private final Lock lock = new ReentrantLock();
        private final Condition addValue = lock.newCondition();
        private final Condition substractValue = lock.newCondition();
        private int sum = 0;

        public int getSum() {
            return sum;
        }

        public void substract(int amount) throws InterruptedException {
            lock.lock();
            try {
                while (sum < amount) {
                    System.out.println("Waiting to add a new value...");
                    addValue.await();
                }
                sum -= amount;
                System.out.println("You subtracted " + amount + " from the sum. New sum: " + getSum());
                addValue.signalAll(); // Notify adders that subtraction is done
            } finally {
                lock.unlock();
            }
        }

        public void add(int amount) throws InterruptedException {
            lock.lock();
            try {
                while (sum > 100) {
                    System.out.println("Waiting to subtract a value...");
                    substractValue.await();
                }
                sum += amount;
                System.out.println("You added " + amount + " to the sum. Total sum: " + getSum());
                substractValue.signalAll(); // Notify subtractors that addition is done
            } finally {
                lock.unlock();
            }
        }
    }

    public static void main(String[] args) {
        Patookie patookie = new Patookie();
        Thread thread1 = new Thread(new Erisa(patookie));
        Thread thread2 = new Thread(new Merjeme(patookie));

        thread1.start();
        thread2.start();
    }
}