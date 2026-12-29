package Lab1;
import java.util.Scanner;

public class LargestOfThree {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.println("Enter three numbers:");

        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        if(a==b && b==c)
        	System.out.println("All are equal");
        else{
            if(a>b) {
        	    if(a>c)
        	    	System.out.println("A is largest");
        	    else
        		    System.out.println("C is largest");
        }
           else {
        	    if(b>c)
        		    System.out.println("B is largest");
        	    else
        		    System.out.println("C is largest");
        }
      }
        sc.close();
    }
}