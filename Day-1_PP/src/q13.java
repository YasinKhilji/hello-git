import java.util.Scanner;

public class q13 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter x and y: ");
        int x=sc.nextInt();
        int y=sc.nextInt();

        double dist=Math.sqrt(Math.pow(x, 2)+Math.pow(y, 2));
        System.out.println("Distance = "+dist);
        sc.close();
    }
}