/*Using switch, accept month number and year; display month name, days and quarter, considering leap years.*/
import java.util.Scanner;
public class ps10 {
    public static void main(String[] args) {
        System.out.print("Enter month number and year: ");
        Scanner sc = new Scanner(System.in);
        int month = sc.nextInt();
        int year = sc.nextInt();

        String monthName;
        int days;
        String quarter;

        switch (month) {
            case 1:
                monthName = "January";
                days = 31;
                quarter = "Q1";
                break;
            case 2:
                monthName = "February";
                if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
                    days = 29; // Leap year
                } else {
                    days = 28; // Non-leap year
                }
                quarter = "Q1";
                break;
            case 3:
                monthName = "March";
                days = 31;
                quarter = "Q1";
                break;
            case 4:
                monthName = "April";
                days = 30;
                quarter = "Q2";
                break;
            case 5:
                monthName = "May";
                days = 31;
                quarter = "Q2";
                break;
            case 6:
                monthName = "June";
                days = 30;
                quarter = "Q2";
                break;
            case 7:
                monthName = "July";
                days = 31;
                quarter = "Q3";
                break;
            case 8:
                monthName = "August";
                days = 31;
                quarter = "Q3";
                break;
            case 9:
                monthName = "September";
                days = 30;
                quarter = "Q3";
                break;
            case 10:
                monthName = "October";
                days = 31;
                quarter = "Q4";
                break;
            case 11:
                monthName = "November";
                days = 30;
                quarter = "Q4";
                break;
            case 12:
                monthName = "December";
                days = 31;
                quarter = "Q4";
                break;
            default:
                System.out.println("Invalid month number.");
                sc.close();
                return;
    }
        System.out.println("Month: " + monthName);
        System.out.println("Days: " + days);
        System.out.println("Quarter: " + quarter);
        sc.close();
    }
}
