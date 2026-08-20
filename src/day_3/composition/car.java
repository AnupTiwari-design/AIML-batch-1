package day_3.composition;

public class car  {
    Engine e;
    car(){
        e=new Engine();
    }
    void drive(){
        System.out.println("car is driving");
        e.start();

    }

    public static void main(String[] args) {
    car c=new car();
    c.drive();

}}
