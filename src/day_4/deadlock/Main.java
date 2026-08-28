package day_4.deadlock;

public class Main {
    public static void main(String[] args) {
        Object lock1=new Object();
        Object lock2=new Object();

        task1 t1=new task1(lock1,lock2);
        task2 t2=new task2(lock1,lock2);
        t1.start();
        t2.start();
    }
}
