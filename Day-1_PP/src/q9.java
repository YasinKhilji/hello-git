import java.util.Scanner;

public class q9 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter an alphabet: ");
        char ch=sc.next().charAt(0);

        char lower=Character.toLowerCase(ch);
        if (!Character.isLetter(lower)) {
            System.out.println("Not an alphabet.");
        } else if (lower=='a' || lower=='e' || lower=='i' || lower=='o' || lower=='u') {
            System.out.println(ch + " is a Vowel.");
        } else {
            System.out.println(ch + " is a Consonant.");
        }
        sc.close();
    }
}