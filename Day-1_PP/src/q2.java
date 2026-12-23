import java.util.Scanner;

public class q2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a 4-digit year: ");
        int year = scanner.nextInt();

        if (year<1000 || year>9999) {
            System.out.println("Invalid input. Enter a 4-digit year.");
            scanner.close();
            return;
        }

        boolean isLeap=(year%400==0) || (year%4==0 && year%100!= 0);
        if (isLeap) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }
        scanner.close();
    }
}