import java.util.Scanner;

public class Tiongco {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        // INPUT
        System.out.print("ValueOne: ");
        double valueone = input.nextDouble();
        System.out.print("ValueTwo: ");
        double valuetwo = input.nextDouble();
        System.out.print("Cash: ");
        double cash = input.nextDouble();
        
        // CODE
        double total = valueone * valuetwo;
        double change = cash - total;
        
        // OUTPUT
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", cash);
        System.out.printf("Change: P%.2f%n", change);
    }
}