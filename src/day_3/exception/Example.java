package day_3.exception;

import java.util.Scanner;
public class Example {
    public static void main(String[] args) {
        int a,b;
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value");

        a=sc.nextInt();
        b=sc.nextInt();
        try{
            System.out.println(a/b);
        }
        catch (ArithmeticException e){
            System.out.println("canot divide");
        }
        try{
            int arr[]={1,2,3,4,5};
            System.out.println(arr[3]);
            System.out.println(arr[0]/0);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        finally {
            System.out.println("finally block always execute");
        }
        System.out.println("hi");

    }
}
