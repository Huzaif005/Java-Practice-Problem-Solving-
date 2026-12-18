/* Accept three positive integer triangle sides, validate and classify as equilateral, isosceles or scalene. Also determine
whether it is right-angled.*/

import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("======Tringle Classification======");
        System.out.print("Enter three positive integers for triangle sides: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        
        if (a <= 0 && b <= 0 && c <= 0 ||
            (long)a + b <= c ||
            (long)b + c <= a ||
            (long)a + c <= b) {

            System.out.println("Invalid Triangle");
        }
        else {
            if (a == b && b == c) {
                System.out.println("Equilateral");
            }
            else if (a == b || b == c || a == c) {
                System.out.println("Isosceles");
            }
            else {
                System.out.println("Scalene");
            }
            if ((long)a * a + (long)b * b == (long)c * c ||
                (long)a * a + (long)c * c == (long)b * b ||
                (long)b * b + (long)c * c == (long)a * a) {
                System.out.println("Right Angled Triangle");
            }
            else {
                System.out.println("Not Right Angled Triangle");
            }
        }
        sc.close();
    }
}


