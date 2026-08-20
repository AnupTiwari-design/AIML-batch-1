package day_3.exception;

public class Throw_ex {
   static void checkAge(int age){
        if(age<18){
            throw new ArithmeticException("Age must be 18");
        }
       System.out.println("you are eligible");
    }

    public static void main(String[] args) {
        checkAge(15);
    }
}
