import java.util.Scanner;

public class Tiongco{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // INPUT
        // System.out.print("Name: ");
        String name = input.nextLine();
        // System.out.print("Weekly Allowance: ");
        double weeklyAllowance = input.nextDouble();
        
        // FINAL
        final int schoolDays = 5;
        
        // CODE
        double dailyAllowance = weeklyAllowance / schoolDays;
        
        // OUTPUT
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weekly Allowance: P%.2f%n", weeklyAllowance);
        System.out.printf("Daily Allowance: P%.2f%n", dailyAllowance);
        input.close();
    }
}