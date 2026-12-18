import java.util.Scanner;
public class Menu{

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("========= Menu ==========");
        System.out.println("1.Addition");
        System.out.println("2.Substraction");
        System.out.println("3.Multiplication");
        System.out.println("4.Division");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        System.out.print("Enter first number: ");
        double a = sc.nextDouble();

        System.out.print("Enter second number: ");
        double b = sc.nextDouble();

        switch (choice){

            case 1:
                System.out.println(" Addition of two numbers is  = " + (a + b));
                break;

            case 2:
                System.out.println("Substraction of two numbers is  = " + (a - b));
                break;

            case 3:
                System.out.println("Multiplication of two numbers is = " + (a * b));
                break;

            case 4:
                System.out.println("Devision of two number is = " + (a / b));
                break;

            default:
                System.out.println("Invalid choice! Please select 1 to 4.");

        }

        sc.close();
    }
}