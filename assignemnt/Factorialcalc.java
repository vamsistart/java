import java.util.Scanner;

public class Factorialcalc {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = scanner.nextInt();

        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            long factorialFor = 1;
            for (int i = 1; i <= num; i++) {
                factorialFor *= i;
            }
            long factorialWhile = 1;
            int i = 1;
            while (i <= num) {
                factorialWhile *= i;
                i++;
            }
            System.out.println("Factorial of " + num + " using for loop = " + factorialFor);
            System.out.println("Factorial of " + num + " using while loop = " + factorialWhile);
        }

        scanner.close();
    }
}
