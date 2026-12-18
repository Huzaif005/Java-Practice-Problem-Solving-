/* Display primes in a user-specified positive integer range, their count and sum.*/
import java.util.Scanner;
public class ps11 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting and ending range:");
        int start = sc.nextInt();
        int end = sc.nextInt();
        int count = 0;
        int sum = 0;
        if (start <= 0 && end <= 0 && start > end) {
            System.out.println("Invalid Range");
        }
        else {
            System.out.println("Prime Numbers:");
            for (int i = start; i <= end; i++) {
                boolean isPrime = true;
                if (i <= 1) {
                    isPrime = false;
                }
                for (int j = 2; (long)j * j <= i; j++) {
                    if (i % j == 0) {
                        isPrime = false;
                        break;
                    }
                }
                if (isPrime) {
                    System.out.print(i + " ");
                    count++;
                    sum += i;
                }
            }
            System.out.println("\nCount = " + count);
            System.out.println("Sum = " + sum);
        }
        sc.close();
    }
}
