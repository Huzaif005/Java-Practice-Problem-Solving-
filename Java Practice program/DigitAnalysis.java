
import java.util.Scanner;

public class DigitAnalysis {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();

        if (num <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {

            int temp = num;

            int count = 0;
            int sum = 0;
            int product = 1;
            int largest = 0;
            int smallest = 9;

            while (temp > 0) {

                int digit = temp % 10;

                count++;
                sum += digit;
                product *= digit;

                if (digit > largest) {
                    largest = digit;
                }

                if (digit < smallest) {
                    smallest = digit;
                }

                temp = temp / 10;
            }

            System.out.println("Digit Count = " + count);
            System.out.println("Sum of Digits = " + sum);
            System.out.println("Product of Digits = " + product);
            System.out.println("Largest Digit = " + largest);
            System.out.println("Smallest Digit = " + smallest);
        }

        sc.close();
    }
    
}
