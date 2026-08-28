package day_4.deadlock;

public class task1 extends Thread {
    Object lock1;
    Object lock2;

    public task1(Object lock1, Object lock2) {
        this.lock1 = lock1;
        this.lock2 = lock2;
    }

    public void run() {
        synchronized (lock1) {
            System.out.println("Thread 1: Holding Lock 1");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread 1: Waiting for Lock 2");
            synchronized (lock2) {
                System.out.println("Thread 1: Holding Lock 1 and Lock 2");

            }
        }
    }
}
