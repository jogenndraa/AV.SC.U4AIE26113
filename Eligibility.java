package Lab1;

import java.util.Scanner;

public class Eligibility {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int age;

        System.out.println("Enter your age:");
        age = sc.nextInt();

        if (age >= 60) {

            System.out.println("You are Eligible to vote");
            System.out.println("You are Eligible to apply for driving license");
            System.out.println("You are a Senior Citizen");

        }
        else if (age >= 18 && age < 60) {

            System.out.println("You are Eligible to vote");
            System.out.println("You are Eligible to apply for driving license");
            System.out.println("You are not a Senior Citizen");

        }
        else {

            System.out.println("You are not Eligible to vote");
            System.out.println("You are not Eligible to apply for driving license");
            System.out.println("You are not a Senior Citizen");

        }

        sc.close();
    }
}
