import java.util.Scanner;

public class Ternary{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter num1 and num2: ");
        int num1 = scan.nextInt();
        int num2 = scan.nextInt();
        int max = (num1 > num2) ? num1 : num2;

        System.out.println("Number 1 = " + num1);
        System.out.println("Number 2 = " + num2);
        System.out.println("Greatest number is = " + max);
    }
}
