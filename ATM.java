package Lab1;
import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter account balance: ");
        double balance = sc.nextDouble();

        System.out.println("Enter withdrawal amount: ");
        int amount = sc.nextInt();

        if (balance < 0)
            System.out.println("Invalid Balance");
        else if (amount <= 0)
            System.out.println("Invalid Withdrawal Amount");
        else if (amount % 100 != 0)
            System.out.println("Amount must be a multiple of 100");
        else if (amount > balance)
            System.out.println("Insufficient Balance");
        else {
            balance = balance - amount;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance = Rs." + balance);
        }

        sc.close();
    }
}