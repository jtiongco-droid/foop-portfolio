public class CoopItem {
    // PRIVATE
    private String name;
    private double price;
    
    // CONSTRUCTOR
    public CoopItem(){}
    public CoopItem(String name, double price) {
        this.name = name;
        this.price = price;
    }
    
    // GETTERS
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    // SETTERS
    public void setPrice(double price) {
        if (price > 0) {
        this.price = price;
        }
    }
    
    // SHORTCUT
    public void showInfo() {
        System.out.println("Item: " + name);
        System.out.printf("Price: P%.2f%n", price);
    }
}