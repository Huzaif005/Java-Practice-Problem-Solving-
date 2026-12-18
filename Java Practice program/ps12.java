/*Accept three integers using command-line arguments. Calculate sum, product and average. Report an incorrect argument count.*/
import java.util.Scanner;
public class ps12 {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Three Numbers: ");
    int num1 = sc.nextInt();
    int num2 = sc.nextInt();
    int num3 = sc.nextInt();
    if (args.length != 3) {
        System.out.println("Incorrect argument count");
    }
    else {
        int sum = num1 + num2 + num3;
        int product = num1*num2*num3;
        int average = sum/3;
        System.out.println("Addition of three numbers is: " + sum);
        System.out.println("Multiplication of three numbers is:" + product);
        System.out.println("Average of three numbers is:" +average);
    sc.close();
    }
}
}
