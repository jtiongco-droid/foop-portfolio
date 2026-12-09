import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        // System.out.print("Shirt: ");
        int shirt = input.nextInt();
        input.nextLine();
        // System.out.print("Buyer: ");
        String buyer = input.nextLine();
        // System.out.print("Size: ");
        char size = input.next().charAt(0);
        // System.out.print("Amount Paid: ");
        double amount_paid = input.nextDouble();
        
        double official_shirt = 285.00;
        int pack_size = 5;
        
        int packs_five = shirt / pack_size;
        int loose_shirts = shirt % pack_size;
        double total_cost = shirt * official_shirt;
        double balance = total_cost - amount_paid;
        double semi_finish = amount_paid / total_cost;
        double paid_decimal = semi_finish * 100;
        int percent_paid = (int) paid_decimal;
        boolean fullyPaid = amount_paid >= total_cost;
        
        System.out.printf("Buyer: %s%n", buyer);
        System.out.printf("Size: %c%n", size);
        System.out.printf("Shirts: %d%n", shirt);
        System.out.printf("Packs of 5: %d%n", packs_five);
        System.out.printf("Loose Shirts: %d%n", loose_shirts);
        System.out.printf("Total Cost: P%.2f%n", total_cost);
        System.out.printf("Amount Paid: P%.2f%n", amount_paid);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percent_paid);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
    }
}