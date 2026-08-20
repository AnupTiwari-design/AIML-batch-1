package day_4;

public class Task1 extends Thread {

    public void run(){
        for (int i=1;i<=5;i++){
            System.out.println("Task 1: " + i);
            try {
                Thread.sleep(500);

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }


}
