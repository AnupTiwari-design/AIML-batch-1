package day_3;
class Parent{
    void display(){
        System.out.println("hello");
    }
}

public class child extends Parent{
    void display(){
        System.out.println("hi");
    }

    public static void main(String[] args) {
        child c=new child();
        c.display();


    }
}
