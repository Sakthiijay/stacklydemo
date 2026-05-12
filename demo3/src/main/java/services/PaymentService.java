package services;

public class PaymentService {
    private String paymentGateway;
    private EmailService emailService;
    private int paymentsProcessed;
    private long createdTimestamp;
    
    public PaymentService() {
        System.out.println("    PaymentService: Constructor called");
        this.paymentsProcessed = 0;
    }
    
    public void setPaymentGateway(String paymentGateway) {
        this.paymentGateway = paymentGateway;
    }
    
    public void setEmailService(EmailService emailService) {
        this.emailService = emailService;
    }
    
    public void setCreatedTimestamp(long createdTimestamp) {
        this.createdTimestamp = createdTimestamp;
    }
    
    public void processPayment(String orderId, double amount) {
        paymentsProcessed++;
        System.out.println("    PaymentService: Processing payment for order: " + orderId);
        System.out.println("      Amount: $" + amount);
        System.out.println("      Gateway: " + paymentGateway);
        
        if (emailService != null) {
            emailService.sendEmail("customer@example.com", 
                                 "Payment Confirmation", 
                                 "Payment of $" + amount + " processed for order " + orderId);
        }
        
        System.out.println("      Total payments: " + paymentsProcessed);
    }
    
    public void displayInfo() {
        System.out.println("    PaymentService Info - Gateway: " + paymentGateway + 
                         ", Payments: " + paymentsProcessed +
                         ", Created: " + createdTimestamp);
    }
}