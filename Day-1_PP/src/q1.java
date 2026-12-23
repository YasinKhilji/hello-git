import java.util.Scanner;

public class q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of coin flips: ");
        int n = sc.nextInt();
        int h = 0,t = 0;

        for (int i=0;i<n;i++) {
            if (Math.random()<0.5) t++;
            else h++;
        }
        System.out.println("Head count: "+h+" Percentage of Heads: " +(h * 100.0/n));
        System.out.println("Tail count: "+t+" Percentage of Tails: " +(t*100.0/n));
    }
}