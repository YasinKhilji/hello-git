import java.util.Scanner;

public class q15 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter temperature t (in Fahrenheit): ");
        double t=sc.nextDouble();
        System.out.print("Enter wind speed v (in mph): ");
        double v=sc.nextDouble();

        double w=35.74+0.6215*t+(0.4275*t-35.75)*Math.pow(v,0.16);
        System.out.println("Wind chill = " +w);
        sc.close();
    }
}