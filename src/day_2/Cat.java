package day_2;

public class Cat extends Animal {
    void sounds(){
        System.out.println("cats meow");
    }

    public static void main(String[] args) {
        Cat ob=new Cat();
        ob.properties();
        ob.sounds();
    }
}
