
import java.util.Scanner;

public class SimpleStatistics {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num, count = 0, sum = 0;
        int max = 0, min = 0;

        while (true) {

            System.out.print("Enter number: ");
            num = sc.nextInt();

            if (num == 0) {
                break;
            }

            if (num < 0) {
                continue;
            }

            if (count == 0) {
                max = num;
                min = num;
            }

            count++;
            sum += num;

            if (num > max) {
                max = num;
            }

            if (num < min) {
                min = num;
            }
        }

        if (count == 0) {
            System.out.println("No positive numbers entered");
        } else {
            System.out.println("Count = " + count);
            System.out.println("Sum = " + sum);
            System.out.println("Average = " + (double) sum / count);
            System.out.println("Maximum = " + max);
            System.out.println("Minimum = " + min);
        }

        sc.close();
    }
}
