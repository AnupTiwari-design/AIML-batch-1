package day_4;

public class Mytask implements Runnable{
   public void run(){
       System.out.println("Task is running");
    }

    public static void main(String[] args) {
        Mytask task=new Mytask();//use to create object of mytask
        Thread t=new Thread(task);//
        t.start();

    }

}
