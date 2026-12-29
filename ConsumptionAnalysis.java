package Lab1;
import java.util.Scanner;

public class ConsumptionAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter electricity units: ");
        int Eunits = sc.nextInt();

        System.out.print("Enter water consumption: ");
        int Wunits = sc.nextInt();

        if (Eunits < 100 && Wunits < 5000)
            System.out.println("Low Consumption");
        else if ((Eunits >= 100 && Eunits <= 300)
                || (Wunits >= 5000 && Wunits <= 10000))
            System.out.println("Moderate Consumption");
        else
            System.out.println("High Consumption");

        sc.close();
    }
}
