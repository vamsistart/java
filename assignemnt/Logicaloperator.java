import java.util.Scanner;

public class Logicaloperator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter number to check: ");
        int number = scan.nextInt();

        if (number >= 10 && number <= 100) {
            System.out.println("Number is IN range.");
        } else {
            System.out.println("Number is OUT of the range.");
        }
    }
}
