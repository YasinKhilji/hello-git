import java.util.Scanner;

public class q14 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a, b, c: ");
        double a=sc.nextDouble();
        double b=sc.nextDouble();
        double c=sc.nextDouble();

        if (a==0) {
            System.out.println("Not a quadratic equation (a cannot be 0).");
            sc.close();
            return;
        }

        double delta=b*b-4*a*c;

        if (delta>0) {
            double root1=(-b+Math.sqrt(delta))/(2*a);
            double root2 = (-b - Math.sqrt(delta))/(2*a);
            System.out.println("Root 1 of x = "+root1);
            System.out.println("Root 2 of x = " + root2);
        } else if (delta==0) {
            double root=-b/(2*a);
            System.out.println("Root 1 of x = " + root);
            System.out.println("Root 2 of x = " + root);
        } else {
            double real=-b/(2 * a);
            double imag=Math.sqrt(-delta)/(2 * a);
            System.out.println("Root 1 of x = " + real + " + " + imag + "i");
            System.out.println("Root 2 of x = " + real + " - " + imag + "i");
        }

        sc.close();
    }
}