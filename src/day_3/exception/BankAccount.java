package day_3.exception;
class InsufficientBalanceException extends Exception{
    InsufficientBalanceException(String message){
        super(message);

    }

}
public class BankAccount {
    static double balance = 5000;
   static void withdraw(double amount)throws InsufficientBalanceException{
        if(amount>balance){
            throw new InsufficientBalanceException("balance is low");
        }
        balance = balance - amount;
        System.out.println("Withdrawal successful");
        System.out.println("Remaining balance: ₹" + balance);


    }

    public static void main(String[] args) {
        try {
            withdraw(10000.0);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }
    }
}
