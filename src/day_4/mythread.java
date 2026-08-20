package day_4;
public class mythread extends Thread{
  public void run(){
      System.out.println("thread is running");
    }

    public static void main(String[] args) {
        mythread ob=new mythread();
        ob.start();
    }
}
