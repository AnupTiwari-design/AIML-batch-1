package day_4;

public class mythread2 extends Thread{
    counter c;
    mythread2(counter c){
        this.c=c;
    }
    public void run(){
        for (int i = 0; i < 1000; i++) {
            c.increment();
        }
    }
}
