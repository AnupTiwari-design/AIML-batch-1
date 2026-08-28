package day_5;
import java.util.Scanner;
public class Liner_Search {
  public static boolean search(int arr[],int key){
      int n=arr.length;
      for (int i = 0; i <n; i++) {
          if(arr[i]==key){
              return true;
          }

      }
      return false;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter  length of array =");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter total "+ n +"elments in arary");
        for (int i = 0; i <n ; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println("enter key to seacrh");
        int key=sc.nextInt();
        if(search(arr,key)==true){
            System.out.println("element fount");
        }
        else{
            System.out.println("not found");
        }


    }
}
