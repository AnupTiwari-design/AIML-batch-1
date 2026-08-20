package day_4;
class counter{
    int count=0;
   synchronized void increment(){
        count++;
    }

}

public class SMain {
    public static void main(String[] args) {
        counter c=new counter();
        mythread1 t1=new mythread1(c);
        mythread2 t2=new mythread2(c);
        t1.start();
        t2.start();
        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println("Final Count: " + c.count);

    }
}
