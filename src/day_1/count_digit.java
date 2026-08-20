package day_1;
import java.util.Scanner;
public class count_digit {
    int no_of_digit(int n){
        int count =0;
        if(n==0){
            return 1;
        }
        else{
            while (n!=0){
                count++;
                n=n/10;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        count_digit cd=new count_digit();
        int n;
        Scanner ob=new Scanner(System.in);
        System.out.println("Enter a no =");
        n=ob.nextInt();
        System.out.println(cd.no_of_digit(n));
    }
}
