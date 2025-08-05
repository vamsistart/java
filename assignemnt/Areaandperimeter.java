
import java.util.Scanner;

public class Areaandperimeter{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter length and width for float:");
        float length = scan.nextFloat();
        float width = scan.nextFloat();
         float area = length * width;
        float perimeter = 2 * (length + width);
        System.out.println("Using float:");
        System.out.println("Area = " + area);
        System.out.println("Perimeter = " + perimeter);

        System.out.println("Enter length and width for double:");
        double lengthDouble = scan.nextDouble();
        double widthDouble = scan.nextDouble();
        double areaDouble = lengthDouble * widthDouble;
        double perimeterDouble = 2 * (lengthDouble + widthDouble);
        System.out.println("\nUsing double:");
        System.out.println("Area = " + areaDouble);
        System.out.println("Perimeter = " + perimeterDouble);
    }
}
