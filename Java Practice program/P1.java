import java.util.Scanner;

public class P1 {

    public static void main(String[] args)
    
    {
        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter five different digits: " );
        int n = sc.nextInt();

        int d1 = n/10000;
        int d2 = (n/1000 )%10;
        int d3 = (n/100 )%10;
        int d4 = (n/10 )%10;
        int d5 = (n/1)%10;

        int sum = (d1 + d2 + d3 + d4 + d5);
        int product = (d1*d2*d3*d4*d5);

        int rev = (d5*10000 + d4*1000 + d3*100 + d2*10 + d1);
        System.out.println("The sum of all five numbers is: "+sum);

        System.out.println("The Product of all five numbers is: "+product);
        System.out.println("The Reverse of given number :"+rev);

    }
        
   }
    


