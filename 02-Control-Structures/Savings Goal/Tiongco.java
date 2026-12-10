import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // INPUT
        String item = input.nextLine();
        double price = input.nextDouble();
        double amountSaved = input.nextDouble();
        
        // VALUES
        double totalSaved = 0.0;
        int week = 0;
        
        // LOOP
        while (totalSaved < price) {
            week++;
            totalSaved += amountSaved;
            System.out.printf("Week %d: P%.2f%n", week, totalSaved);
        }
        
        // VALUES (AFTER)
        double extra = totalSaved - price;
        
        // OUTPUT
        System.out.printf("Item: %s%n", item);
        System.out.printf("Weeks Needed: %d%n", week);
        System.out.printf("Extra Money: P%.2f%n", extra);
    }
}