import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Calculator Menu:");
        System.out.println("1. Add");
        System.out.println("2. Subtract");
        System.out.println("3. Multiply");
        System.out.println("4. Divide");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        System.out.print("Enter first number: ");
        double num1 = scanner.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = scanner.nextDouble();
        double result;

        switch (choice) {
            case 1:
                result = num1 + num2;
                System.out.println("Addition: " + result);
                break;

            case 2:
                result = num1 - num2;
                System.out.println("Subtraction: " + result);
                break;

            case 3:
                result = num1 * num2;
                System.out.println("Multiplication: " + result);
                break;

            case 4:
                if (num2 != 0) {
                    result = num1 / num2;
                    System.out.println("Division: " + result);
                } else {
                    System.out.println("Error: Cannot divide by zero.");
                }
                break;

            default:
                System.out.println("Invalid choice. Please enter a number from 1 to 4.");
        }

        scanner.close();
    }
}
