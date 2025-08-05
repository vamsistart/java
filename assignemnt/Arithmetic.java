import java.util.Scanner;

class Arithmetic{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
         System.out.println("Enter num1 and num2: ");
        int num1 = scan.nextInt();
        int num2 = scan.nextInt();

        int add = num1+num2;
        System.out.println("Addition of "+num1+" "+num2+" = "+add);

        int sub = num1 - num2;
        System.out.println("Subtraction of "+num1+" "+num2+" = "+sub);

        int mul = num1 * num2;
        System.out.println("Multiplication of "+num1+" "+num2+" = "+mul);

        int mod = num1 % num2;
        System.out.println("Modulus of "+num1+" "+num2+" = "+mod);

        int divide = num1 / num2;
        System.err.println("Division of "+num1 +" "+num2+" = "+divide);
    }
}