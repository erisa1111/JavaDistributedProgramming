package programimDistribuarU;

public class two_threads {

    public static void main(String[] args) {
     
        Thread th1 = new Thread(new FirstThread());
        Thread th2 = new Thread(new SecondThread());

        System.out.println(" State of thread 1 after creating it: " + th1.getState());
        System.out.println(" State of thread 2 after creating it: " + th2.getState());

      
        th1.start();
        th2.start();

        System.out.println(" State of thread 1 after calling it: "+ th1.getState());
        System.out.println(" State of thread 1 after calling it: " + th2.getState());
    }
}


class FirstThread implements Runnable {
    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class SecondThread implements Runnable {
    public void run() {
        for (int i = 65; i < 75; i++) {
            System.out.println((char) i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}