import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args) {
        // INPUT
        Scanner input = new Scanner(System.in);
        int days = input.nextInt();
        
        // FINAL VALUES
        final double TURON_PRICE = 15.00;
        final int TURON_LIMIT = 120;
        
        // VALUES
        int totalTuron = 0;
        int soldOutDays = 0;
        
        // LOOP
        for (int day = 1; day <= days; day++) {
            int pieces = input.nextInt();
            System.out.println("Day " + day + ": " + pieces + " pieces");
            totalTuron += pieces;
            if (pieces >= TURON_LIMIT) {
                soldOutDays++;
            }
        }
        
        // VALUES (AFTER LOOP)
        double sales = totalTuron * TURON_PRICE;
        double average = (double) totalTuron / days;
        
        // OUTPUT
        System.out.printf("Total Pieces: %d%n", totalTuron);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.printf("Sold-Out Days: %d%n", soldOutDays);
    }
}