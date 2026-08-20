package day_1;

public class Example {
    void add(int a,int b){
        System.out.println( a+b);
        System.out.println("hello");
        return  ;

    }
    int mul(int a,int b){
        return a*b;
    }
    public static void main(String[] args) {
        Example ob=new Example();//created object of class
        ob.add(2,5);
       int resu= ob.mul(2,4);
        System.out.println(resu);
        ob.add(8,10);
        System.out.println(ob.mul(2,10));
        Example ob1=new Example();
        ob1.add(3,9);

    }
}
