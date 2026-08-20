package day_3;

public class Engine implements car,Bike{
    public void on(){
        System.out.println("car started");

    }

    public void off() {
        System.out.println("car is off");

    }
    public void start(){
        System.out.println("bike started");
    }
    public void stop(){
        System.out.println("bike stops");
    }
    public static void main(String[] args) {
        Engine e=new Engine();
        e.on();
        e.off();
        e.brand();
        e.start();
        e.stop();
    }
}
