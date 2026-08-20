package day_1;
public class Pallindrome_check {
    boolean pallindrome(int n){
        int temp= n;
        int rev=0;
        while(temp!=0){
            int d=temp%10;
            rev=rev*10+d;
            temp=temp/10;
        }
        if(rev==n){
            return true;
        }
        else {
            return false;
        }
    }
    public static void main(String[] args) {
        Pallindrome_check ob=new Pallindrome_check();
        System.out.println(ob.pallindrome(1221));
    }
}
