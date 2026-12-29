package Lab1;

import java.util.Scanner;

public class MarksGrading {

    public static void main(String[] args) {

        int m1, m2, m3, m4, m5;
        float avg;

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter marks of 5 subjects out of 100:");

        m1 = sc.nextInt();
        m2 = sc.nextInt();
        m3 = sc.nextInt();
        m4 = sc.nextInt();
        m5 = sc.nextInt();

        avg = (m1 + m2 + m3 + m4 + m5) / 5;

        if (avg >= 90 && avg <= 100)
            System.out.println("You got A grade");

        else if (avg >= 80 && avg < 90)
            System.out.println("You got B grade");

        else if (avg >= 70 && avg < 80)
            System.out.println("You got C grade");

        else if (avg >= 60 && avg < 70)
            System.out.println("You got D grade");

        else if (avg >= 50 && avg < 60)
            System.out.println("You got E grade");

        else
            System.out.println("You failed");

        sc.close();
    }
}
