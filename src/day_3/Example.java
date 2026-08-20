package day_3;

public class Example {
    int x=10;

   static void display(){
        System.out.println("hi");
       //System.out.println(x); error
    }
    static void print(){
        System.out.println("we are laeaning static");
    }
    static {
        System.out.println("Static block executed");
    }
    public static void main(String[] args) {
        System.out.println("main method");
        display();
        print();
    }
}
