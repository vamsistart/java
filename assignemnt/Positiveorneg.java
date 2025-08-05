import java.util.Scanner;

class Positiveorneg{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter number to check: ");
        int num = scan.nextInt();
        if(num >0){
            System.out.println(num+" is positive.");
        }else if(num < 0){
            System.out.println(num+" is negative.");
        }else{
            System.out.println("Zero.");
        }
        
    }

}