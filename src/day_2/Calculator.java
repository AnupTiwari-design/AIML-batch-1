package day_2;
public class Calculator {
 static    void calci(int a,int b){
        System.out.println(a+b);
    }
  static   void calci(double a,double b){
        System.out.println(a/b);
    }
 static    void calci(int a,int b,int c){
        System.out.println(a+b/c);
    }

    public static void main(String[] args) {
       // Calculator oc=new Calculator();
        calci(2,8);
        calci(4.9,9.9);
        calci(5,6,9);
    }
}
