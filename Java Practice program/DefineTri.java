
import java.util.Scanner;

public class DefineTri {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter all sides of the tringle: ");

        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a <= 0 || b <= 0 || c <= 0 || a + b + c != 180) {
            System.out.println("Invalid Triangle");
        }

        // Triangle classification
        else if (a < 90 && b < 90 && c < 90) {
            System.out.println("Acute Triangle");
        }

        else if (a == 90 || b == 90 || c == 90) {
            System.out.println("Right Triangle");
        }

        else {
            System.out.println("Obtuse Triangle");
        }
        
        sc.close();
    }
}