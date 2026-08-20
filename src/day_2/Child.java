package day_2;
class Parent{
    int x=10;
    void show() {
        System.out.println("Parent method");
    }
}
public class Child extends Parent{
    int x=20;
    void print(){
        System.out.println(x);
        System.out.println(super.x);
    }
    void show() {
        System.out.println("Child method");
        super.show();

    }

    public static void main(String[] args) {
        Child ob=new Child();
        ob.print();
    }
}
