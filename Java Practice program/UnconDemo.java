/*Using BufferedReader , accept marks in six subjects. Calculate total, percentage (assuming each subject is out of 100)
and average; display to two decimal places.*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class UnconDemo {

    public static void main(String[] args)throws IOException{
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);
        System.out.println("=======Marks Sheat of Huzef=======");
        
        int m1,m2,m3,m4,m5,m6;

        System.out.print("Marks Obtained in Math: ");
        m1 = Integer.parseInt(br.readLine());

        System.out.print("Marks Obtained in Science: ");
        m2 = Integer.parseInt(br.readLine());

        System.out.print("Marks Obtained in Marathi: ");
        m3 = Integer.parseInt(br.readLine());

        System.out.print("Marks Obtained in English: ");
        m4 = Integer.parseInt(br.readLine());

        System.out.print("Marks Obtained in Hindi: ");
        m5 = Integer.parseInt(br.readLine());

        System.out.print("Marks Obtained in Social Science: ");
        m6 = Integer.parseInt(br.readLine());

        int total = m1+m2+m3+m4+m5+m6;
        double avg = total / 6.0;
        double parsentage = (total/600.0)*100;

        System.out.println("=======Declaring your Result=======");

        System.out.println("Total Marks Obtained in All Subjects is: "+total);
        System.out.println("Total Marks Obtained in All Subjects is: "+avg);
        System.out.println("Total Marks Obtained in All Subjects is: "+parsentage);

        isr.close();
        br.close();
    } 

}