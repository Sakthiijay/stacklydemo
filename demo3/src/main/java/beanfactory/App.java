package beanfactory;

import services.UserService;
import services.OrderService;
import services.ProductService;
import services.EmailService;
import services.PaymentService;

public class App {
    
    public static void main(String[] args) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("BEAN FACTORY IMPLEMENTATION DEMO");
        System.out.println("=".repeat(70));
        
        // Create Bean Factory
        System.out.println("\n[1] Creating Bean Factory");
        System.out.println("-".repeat(50));
        BeanFactory beanFactory = new BeanFactory();
        
        // Display registered beans
        beanFactory.displayAllBeans();
        
        // Run Bean Factory Post Processor
        System.out.println("\n[2] Running Bean Factory Post Processor");
        System.out.println("-".repeat(50));
        BeanFactoryPostProcessor postProcessor = new BeanFactoryPostProcessor(beanFactory);
        postProcessor.postProcessBeanFactory();
        
        // Singleton Bean Demo
        System.out.println("\n[3] SINGLETON BEAN DEMO");
        System.out.println("-".repeat(50));
        
        System.out.println("\nGetting UserService first time:");
        UserService user1 = (UserService) beanFactory.getBean("userService");
        if (user1 != null) {
            user1.displayInfo();
            user1.createUser("John Doe");
        } else {
            System.err.println("Failed to get UserService bean");
            return;
        }
        
        System.out.println("\nGetting UserService second time:");
        UserService user2 = (UserService) beanFactory.getBean("userService");
        if (user2 != null) {
            user2.displayInfo();
            user2.createUser("Jane Smith");
        }
        
        System.out.println("\nAre both references same? " + (user1 == user2));
        
        // Prototype Bean Demo
        System.out.println("\n[4] PROTOTYPE BEAN DEMO");
        System.out.println("-".repeat(50));
        
        System.out.println("\nGetting OrderService first time:");
        OrderService order1 = (OrderService) beanFactory.getBean("orderService");
        if (order1 != null) {
            order1.displayInfo();
            order1.createOrder("Laptop");
        }
        
        System.out.println("\nGetting OrderService second time:");
        OrderService order2 = (OrderService) beanFactory.getBean("orderService");
        if (order2 != null) {
            order2.displayInfo();
            order2.createOrder("Smartphone");
        }
        
        System.out.println("\nAre both references different? " + (order1 != order2));
        
        // Dependency Injection Demo
        System.out.println("\n[5] DEPENDENCY INJECTION DEMO");
        System.out.println("-".repeat(50));
        
        PaymentService paymentService = (PaymentService) beanFactory.getBean("paymentService");
        if (paymentService != null) {
            paymentService.displayInfo();
            paymentService.processPayment("ORD-001", 299.99);
        }
        
        // Product Service Demo
        System.out.println("\n[6] PRODUCT SERVICE DEMO");
        System.out.println("-".repeat(50));
        
        ProductService productService = (ProductService) beanFactory.getBean("productService");
        if (productService != null) {
            productService.displayInfo();
            productService.addProduct("iPhone");
            productService.addProduct("MacBook");
            productService.addProduct("iPad");
        }
        
        // Multiple Bean Operations
        System.out.println("\n[7] MULTIPLE BEAN OPERATIONS");
        System.out.println("-".repeat(50));
        
        System.out.println("\nProcessing multiple orders:");
        for (int i = 1; i <= 3; i++) {
            System.out.println("\n--- Order " + i + " ---");
            OrderService order = (OrderService) beanFactory.getBean("orderService");
            if (order != null) {
                order.createOrder("Product-" + i);
            }
            
            PaymentService payment = (PaymentService) beanFactory.getBean("paymentService");
            if (payment != null) {
                payment.processPayment("ORD-" + i, 100.00 * i);
            }
        }
        
        // Email Service Demo
        System.out.println("\n[8] EMAIL SERVICE DEMO");
        System.out.println("-".repeat(50));
        
        EmailService emailService = (EmailService) beanFactory.getBean("emailService");
        if (emailService != null) {
            emailService.displayInfo();
            emailService.sendEmail("admin@example.com", "System Alert", "Bean Factory is running");
            emailService.sendEmail("user@example.com", "Welcome", "Welcome to the system");
        }
        
        // Display Cache Information
        beanFactory.displayCacheInfo();
        
        // Summary
        System.out.println("\n" + "=".repeat(70));
        System.out.println("BEAN FACTORY SUMMARY");
        System.out.println("=".repeat(70));
        System.out.println("Key Features Implemented:");
        System.out.println("1. Bean Definition Registry");
        System.out.println("2. Singleton Scope with Caching");
        System.out.println("3. Prototype Scope (New Instance Each Time)");
        System.out.println("4. Dependency Injection (Setter Injection)");
        System.out.println("5. Property Setting");
        System.out.println("6. Bean Factory Post Processor");
        System.out.println("\nBean Scopes:");
        System.out.println("  - Singleton: Single instance per factory");
        System.out.println("  - Prototype: New instance each request");
        System.out.println("\nDependency Injection Types:");
        System.out.println("  - Setter Injection");
        System.out.println("  - Property Injection");
        System.out.println("=".repeat(70));
        
        // Destroy Bean Factory
        beanFactory.destroy();
        
        System.out.println("\n" + "=".repeat(70));
        System.out.println("DEMO COMPLETED");
        System.out.println("=".repeat(70));
    }
}