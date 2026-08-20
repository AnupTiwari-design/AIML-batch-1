package day_4;

public class mythread1 extends Thread {

    counter c;
    mythread1(counter c){
        this.c=c;
    }
    public void run(){
        for (int i = 0; i < 1000; i++) {
            c.increment();
        }
    }

}
