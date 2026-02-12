import java.util.Scanner;
public class Task2 {
    public static void main(String[] args){
        BankAccount b1 = new BankAccount();
        b1.accountNumber = 552427;
        b1.accountHolderName = "Abdur Rahman";
        b1.balance = 1500;
        b1.displayBalance();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter deposit amount: ");
        double amount = input.nextDouble();
        b1.deposit(amount);
        System.out.print("Enter amount to be withdraw: ");
        amount = input.nextDouble();
        b1.withdraw(amount);
        b1.displayBalance();
    }
}
class BankAccount{
    int accountNumber;
    String accountHolderName;
    double balance;
    void deposit(double amount){
        balance += amount;
    }
    void withdraw(double amount){
        balance -= amount;
    }
    void displayBalance(){
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Account Holder Name: " + accountHolderName);
        System.out.println("Balance: " + balance);
    }
}