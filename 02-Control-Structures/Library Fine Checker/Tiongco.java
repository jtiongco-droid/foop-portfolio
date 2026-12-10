import java.util.Scanner;

public class Tiongco {
    public static void main(String [] args) {
        Scanner input = new Scanner(System.in);
        // INPUT
        // System.out.print("Name: ");
        String name = input.nextLine();
        // System.out.print("Type: ");
        char type = input.next().charAt(0);
        // System.out.print("Days Overdue: ");
        int daysOverdue = input.nextInt();
        
        double ratePerDay = 0.0;
        
        if (type == 'R') {
            ratePerDay = 20.00;
        }
        else if (type == 'F') {
            ratePerDay = 10.00;
        }
        else {
            ratePerDay = 5.00;
        }
        
        double fine = daysOverdue * ratePerDay;
        
        System.out.printf("Borrower: %s%n", name);
        System.out.printf("Days Overdue: %d%n", daysOverdue);
        System.out.printf("Fine: P%.2f%n", fine);
        if (fine >= 100.00) {
            System.out.print("Borrowing: Suspended");
        } else {
            System.out.print("Borrowing: Allowed");
        }
    }
}