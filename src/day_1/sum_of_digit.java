package day_1;
import java.util.Scanner;
public class sum_of_digit {
    int sod(int n){
        int sum=0;
        while(n!=0){
            int d=n%10;
            sum=sum+d;
            n=n/10;
        }
        return  sum;
    }
    public static void main(String[] args) {
        sum_of_digit sd=new sum_of_digit();
        Scanner sc=new Scanner(System.in);
        System.out.println("Eneter the no");
        int n=sc.nextInt();
        System.out.println(sd.sod(n));

    }
}
