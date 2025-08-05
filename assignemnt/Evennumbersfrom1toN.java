import java.util.Scanner;

public class Evennumbersfrom1toN {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter n value: ");
        int n = scanner.nextInt();
        System.out.println("Even numbers from 1 to " + n + ":");

        for (int i = 1; i <= n; i++) {
            if (i % 2 != 0) {
                continue; 
            }
            System.out.println(i);
        }

        scanner.close();
    }
}
