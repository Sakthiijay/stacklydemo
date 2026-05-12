package services;

public class ProductService {
    private String category;
    private int productCount;
    private long createdTimestamp;
    
    public ProductService() {
        System.out.println("    ProductService: Constructor called");
        this.productCount = 0;
    }
    
    public void setCategory(String category) {
        this.category = category;
    }
    
    public void setCreatedTimestamp(long createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
    }
    
    public void addProduct(String productName) {
        productCount++;
        System.out.println("    ProductService: Adding product: " + productName);
        System.out.println("      Category: " + category + ", Total: " + productCount);
    }
    
    public void displayInfo() {
        System.out.println("    ProductService Info - Category: " + category + 
                         ", Products: " + productCount +
                         ", Created: " + createdTimestamp);
    }
}