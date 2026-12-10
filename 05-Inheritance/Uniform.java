public class Uniform extends CoopItem{
    // PRIVATE
    private String size;
    
    // CONSTRUCTOR
    public Uniform(){}
    public Uniform(String name, double price, String size) {
        super(name, price);
        setSize(size);
    }
    
    // GETTERS
    public String getSize() {
        return size;
    }
    
    // SETTERS
    public void setSize(String size) {
        if ("S".equals(size) || "M".equals(size) || "L".equals(size) || "XL".equals(size)) {
            this.size = size;
        } else {
            System.out.println("Invalid size: " + size + ". Only S, M, L, or XL is allowed.");
        }
    }
    
    // OVERRIDE
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Size: " + size);
    }
}