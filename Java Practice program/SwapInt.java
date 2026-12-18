/*Swap two integers without a third variable using arithmetic operators and separately using XOR. Consider arithmetic overflow
*/
import java.util.Scanner;
public class SwapInt {
    public static void main(String[] args) {

        System.out.print("Enter two integers to swap:");

        Scanner sc = new Scanner(System.in);
        
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Before swapping: a = " + a + ", b = " + b);

        int temp = a;
        a = b;
        b = temp;

        System.out.println("After swapping: a = " + a + ", b = " + b);

    sc.close();
    }
}