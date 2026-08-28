package day_4.deadlock;

public class task2 extends Thread {

    Object lock1;
    Object lock2;

    public task2(Object lock1, Object lock2) {
        this.lock1 = lock1;
        this.lock2 = lock2;
    }

    public void run() {

        synchronized (lock2) {

            System.out.println("Thread 2: Holding Lock 2");

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("Thread 2: Waiting for Lock 1");

            synchronized (lock1) {

                System.out.println("Thread 2: Holding Lock 2 and Lock 1");
            }
        }
    }
}