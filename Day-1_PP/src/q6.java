import java.util.Scanner;

public class q6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter dividend: ");
        int a=sc.nextInt();
        System.out.print("Enter divisor: ");
        int b=sc.nextInt();
        if (b==0) {
            System.out.println("Cannot divide by zero.");
            sc.close();
            return;
        }

        System.out.println("Quotient: " + (a/b));
        System.out.println("Remainder: " + (a%b));
        sc.close();
    }
}