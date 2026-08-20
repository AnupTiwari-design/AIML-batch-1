package day_2;

public class Puppy extends Dog{
    void called(){
        System.out.println("it is puppy class");
    }

    public static void main(String[] args) {
        Puppy ob=new Puppy();
        ob.properties();
        ob.sound();
        ob.called();
    }
}
