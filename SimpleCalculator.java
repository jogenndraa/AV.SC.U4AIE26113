package Lab1;

import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character:");
        char op = sc.next().charAt(0);

        System.out.println("Enter 2 values:");
        int a, b;

        a = sc.nextInt();
        b = sc.nextInt();

        switch (op) {

            case '+':
                System.out.println("Addition: " + (a + b));
                break;

            case '-':
                System.out.println("Subtraction: " + (a - b));
                break;

            case '*':
                System.out.println("Multiplication: " + (a * b));
                break;

            case '/':
                System.out.println("Division: " + (a / b));
                break;

            case '%':
                System.out.println("Remainder: " + (a % b));
                break;

            default:
                System.out.println("Invalid operator!");
        }

        sc.close();
    }
}
