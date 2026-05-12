package services;

public class OrderService {
    private String orderPrefix;
    private UserService userService;
    private static int orderCounter = 0;
    private long createdTimestamp;
    
    public OrderService() {
        System.out.println("    OrderService: Constructor called");
    }
    
    public void setOrderPrefix(String orderPrefix) {
        this.orderPrefix = orderPrefix;
        System.out.println("    OrderService: orderPrefix set to: " + orderPrefix);
    }
    
    public void setUserService(UserService userService) {
        this.userService = userService;
        System.out.println("    OrderService: userService injected");
    }
    
    public void setCreatedTimestamp(long createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
    }
    
    public void createOrder(String product) {
        orderCounter++;
        String orderId = orderPrefix + "-" + orderCounter;
        System.out.println("    OrderService: Creating order: " + orderId);
        System.out.println("      Product: " + product);
        
        if (userService != null) {
            userService.createUser("Customer_" + orderCounter);
        }
    }
    
    public void displayInfo() {
        System.out.println("    OrderService Info - Prefix: " + orderPrefix + 
                         ", Orders Created: " + orderCounter +
                         ", Created: " + createdTimestamp);
    }
}