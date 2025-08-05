import java.util.Scanner;

public class Divisibilitycheck {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter number to check: ");
        int number = scan.nextInt();
        if (number % 5 == 0 && number % 11 == 0) {
            System.out.println(number + " is divisible by both 5 and 11.");
        } else {
            System.out.println(number + " is NOT divisible by both 5 and 11.");
        }
    }
}
