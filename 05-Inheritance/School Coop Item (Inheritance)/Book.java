public class Book extends CoopItem{
    // PRIVATE
    private String author;
    
    // CONSTRUCTOR
    public Book(){}
    public Book(String name, double price, String author) {
        super(name, price);
        this.author = author;
    }
    
    // GETTERS
    public String getAuthor() {
        return author;
    }
    
    // OVERRIDE
    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Author " + author);
    }
}