package services;

public class UserService {
    private String serviceName;
    private int maxUsers;
    private long createdTimestamp;
    
    public UserService() {
        System.out.println("    UserService: Constructor called");
    }
    
    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
        System.out.println("    UserService: serviceName set to: " + serviceName);
    }
    
    public void setMaxUsers(int maxUsers) {
        this.maxUsers = maxUsers;
        System.out.println("    UserService: maxUsers set to: " + maxUsers);
    }
    
    public void setCreatedTimestamp(long createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
    }
    
    public void createUser(String username) {
        System.out.println("    UserService: Creating user: " + username);
        System.out.println("      Service: " + serviceName + ", Max Users: " + maxUsers);
    }
    
    public void displayInfo() {
        System.out.println("    UserService Info - Name: " + serviceName + 
                         ", Max Users: " + maxUsers +
                         ", Created: " + createdTimestamp);
    }
}