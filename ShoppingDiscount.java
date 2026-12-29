package Lab1;
import java.util.Scanner;

public  class ShoppingDiscount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter purchase amount: ");
        double amount = sc.nextDouble();

        double discount = 0;

        if (amount <= 0) {
            System.out.println("Invalid Amount");
        }
        else {
            if (amount < 1000)
                discount = 0;
            else if (amount < 5000)
                discount = 5;
            else if (amount < 10000)
                discount = 10;
            else
                discount = 15;

            double discountAmount = amount * discount / 100;
            double finalAmount = amount - discountAmount;

            System.out.println( "Original Amount = Rs." + amount);
            System.out.println("Discount = " + discount + "%");
            System.out.println("Discount Amount = Rs." + discountAmount);
            System.out.println("Final Amount = Rs." + finalAmount);
        }

        sc.close();
    }
}