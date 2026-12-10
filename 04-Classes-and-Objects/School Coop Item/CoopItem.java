public class CoopItem {
    private String name;
    private double price;
    private int stock;
    private double newPrice;
    
    // CONSTRUCTORS W/OUT PARAMETERS
    public CoopItem(){}
    public CoopItem(String name, double price, int stock, double newPrice) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.newPrice = newPrice;
    }
    
    // SHORTCUT
    public void showInfo() {
        System.out.printf("Item: %s%n", name);
        System.out.printf("Price: P%.2f%n", price);
        System.out.printf("Stock: %d%n", stock);
        System.out.printf("After price update:%n");
        System.out.printf("Item: %s%n", name);
        if (newPrice > 0) {
        System.out.printf("Price: P%.2f%n", newPrice);
        } else {
        System.out.printf("Price: P%.2f%n", price);
        }
        System.out.printf("Stock: %d%n", stock);
    }
    
    // SETTERS
    public void setName(String name) {
        this.name = name;
    }
    
    public void setPrice(double price) {
        this.price = price;
    }
    
    public void setStock(int stock){
        this.stock = stock;
    }
    
    // GETTERS
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public int getStock() {
        return stock;
    } 
    
}
