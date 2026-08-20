package day_1;
import java.util.Scanner;
public class swap {
    public static void main(String[] args) {
        System.out.println("Enter two values to swap");
        Scanner ob=new Scanner(System.in);
        int a=ob.nextInt();
        int b= ob.nextInt();
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println("after swap a="+a);
        System.out.println("after swap b="+b);

    }
}
