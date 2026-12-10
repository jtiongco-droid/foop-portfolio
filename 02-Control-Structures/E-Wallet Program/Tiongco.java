import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args) {
        // INPUT
        Scanner input = new Scanner(System.in);
        double balance = input.nextDouble();
        int menuChoice = 0;
        
        while (menuChoice != 4) {
            menuChoice = input.nextInt();
            
            if (menuChoice == 1) {
                double amount = input.nextDouble();
                balance += amount;
                System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", amount, balance);
            } else if (menuChoice == 2) {
                double amount = input.nextDouble();
                if (balance >= amount) {
                    balance -= amount;
                    System.out.printf("Payment: P%.2f | Balance P%.2f%n", amount, balance);
                } else {
                    System.out.println("Payment declined. Not enough balance.");
                }
            } else if (menuChoice == 3) {
                System.out.printf("Balance: P%.2f%n", balance);
            } else if (menuChoice == 4) {
                System.out.println("Thank you!");
                System.out.printf("Final Balance: P%.2f%n", balance);
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }
}