import java.util.Scanner;

public class q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter N (non-zero): ");
        int n=sc.nextInt();

        if (n==0) {
            System.out.println("N cannot be 0.");
            sc.close();
            return;
        }

        double sum=0.0;
        for (int i=1; i<=Math.abs(n); i++) {
            sum+=1.0/i;
        }
        if (n<0) sum=-sum;

        System.out.println("Harmonic value: " + sum);
        sc.close();
    }
}