package day_1;

import java.util.Scanner;

public class check {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a value to check");
        int n= sc.nextInt();
        if((n&1)==0){
            System.out.println("even no");
        }
        else {
            System.out.println("odd no ");
        }
    }
}
