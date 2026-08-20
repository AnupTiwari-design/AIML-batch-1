package day_2;
public class count_digit {
    int cod(int n){
        if(n==0){
            return  0;
        }
        return 1+cod(n/10);
    }
    public static void main(String[] args) {
        count_digit ob=new count_digit();
       int r= ob.cod(123);
        System.out.println(r);
    }
}
