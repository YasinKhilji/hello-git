import java.util.Scanner;

public class q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter power N (0 <= N < 31): ");
        int n=sc.nextInt();

        if (n<0 || n>=31) {
            System.out.println("N must be between 0 and 30.");
            sc.close();
            return;
        }

        int val=1;
        for (int i=0; i<=n; i++) {
            System.out.println("2^" + i + " = " + val);
            val*=2;
        }
        sc.close();
    }
}