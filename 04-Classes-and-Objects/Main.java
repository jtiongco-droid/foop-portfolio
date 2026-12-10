import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        // ENCAPSULATION = OBJECT 1
        Scanner input = new Scanner(System.in);
        String name = input.nextLine();
        double price = input.nextDouble();
        int stock = input.nextInt();
        double newPrice = input.nextDouble();
        CoopItem item = new CoopItem(name, price, stock, newPrice);
        item.showInfo();
    }
}