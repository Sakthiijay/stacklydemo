package beanfactory;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BeanFactory {
    
    private Map<String, BeanDefinition> beanDefinitions;
    private Map<String, Object> singletonCache;
    
    public BeanFactory() {
        this.beanDefinitions = new HashMap<>();
        this.singletonCache = new ConcurrentHashMap<>();
        
        // Register default beans
        registerDefaultBeans();
    }
    
    private void registerDefaultBeans() {
        try {
            // Register UserService - FIXED package path
            BeanDefinition userDef = new BeanDefinition();
            userDef.setBeanName("userService");
            userDef.setClassName("services.UserService");  // Changed from com.example.beanfactory.services.UserService
            userDef.setScope("singleton");
            userDef.addProperty("serviceName", "Default User Service");
            userDef.addProperty("maxUsers", 1000);
            registerBeanDefinition(userDef);
            
            // Register OrderService - FIXED package path
            BeanDefinition orderDef = new BeanDefinition();
            orderDef.setBeanName("orderService");
            orderDef.setClassName("services.OrderService");  // Changed
            orderDef.setScope("prototype");
            orderDef.addProperty("orderPrefix", "ORD");
            orderDef.addDependency("userService", "userService");
            registerBeanDefinition(orderDef);
            
            // Register ProductService - FIXED package path
            BeanDefinition productDef = new BeanDefinition();
            productDef.setBeanName("productService");
            productDef.setClassName("services.ProductService");  // Changed
            productDef.setScope("singleton");
            productDef.addProperty("category", "Electronics");
            registerBeanDefinition(productDef);
            
            // Register EmailService - FIXED package path
            BeanDefinition emailDef = new BeanDefinition();
            emailDef.setBeanName("emailService");
            emailDef.setClassName("services.EmailService");  // Changed
            emailDef.setScope("singleton");
            emailDef.addProperty("smtpHost", "smtp.gmail.com");
            emailDef.addProperty("smtpPort", 587);
            registerBeanDefinition(emailDef);
            
            // Register PaymentService - FIXED package path
            BeanDefinition paymentDef = new BeanDefinition();
            paymentDef.setBeanName("paymentService");
            paymentDef.setClassName("services.PaymentService");  // Changed
            paymentDef.setScope("prototype");
            paymentDef.addProperty("paymentGateway", "Stripe");
            paymentDef.addDependency("emailService", "emailService");
            registerBeanDefinition(paymentDef);
            
        } catch (Exception e) {
            System.err.println("Error registering beans: " + e.getMessage());
        }
    }
    
    public void registerBeanDefinition(BeanDefinition definition) {
        beanDefinitions.put(definition.getBeanName(), definition);
        System.out.println("[BeanFactory] Registered bean: " + definition.getBeanName() + 
                         " (Scope: " + definition.getScope() + ")");
    }
    
    public Object getBean(String beanName) {
        BeanDefinition definition = beanDefinitions.get(beanName);
        
        if (definition == null) {
            throw new IllegalArgumentException("Bean not found: " + beanName);
        }
        
        if (definition.isSingleton()) {
            return getSingletonBean(beanName, definition);
        } else {
            return getPrototypeBean(beanName, definition);
        }
    }
    
    private Object getSingletonBean(String beanName, BeanDefinition definition) {
        if (singletonCache.containsKey(beanName)) {
            System.out.println("[BeanFactory] Returning cached singleton: " + beanName);
            return singletonCache.get(beanName);
        }
        
        System.out.println("[BeanFactory] Creating new singleton: " + beanName);
        Object bean = createBean(definition);
        if (bean != null) {
            singletonCache.put(beanName, bean);
        }
        return bean;
    }
    
    private Object getPrototypeBean(String beanName, BeanDefinition definition) {
        System.out.println("[BeanFactory] Creating new prototype: " + beanName);
        return createBean(definition);
    }
    
    private Object createBean(BeanDefinition definition) {
        try {
            // Load class
            String className = definition.getClassName();
            System.out.println("  Loading class: " + className);
            Class<?> clazz = Class.forName(className);
            
            // Create instance
            Object bean = clazz.getDeclaredConstructor().newInstance();
            System.out.println("  Created instance of: " + clazz.getSimpleName());
            
            // Set properties
            setProperties(bean, definition);
            
            // Inject dependencies
            injectDependencies(bean, definition);
            
            System.out.println("  Successfully created bean: " + definition.getBeanName());
            return bean;
            
        } catch (ClassNotFoundException e) {
            System.err.println("  ERROR: Class not found: " + definition.getClassName());
            System.err.println("  Please ensure the class exists in the correct package");
            e.printStackTrace();
            return null;
        } catch (Exception e) {
            System.err.println("  ERROR creating bean: " + definition.getBeanName());
            System.err.println("  Message: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
    
    private void setProperties(Object bean, BeanDefinition definition) {
        try {
            for (Map.Entry<String, Object> entry : definition.getProperties().entrySet()) {
                String propertyName = entry.getKey();
                Object propertyValue = entry.getValue();
                
                String setterName = "set" + propertyName.substring(0, 1).toUpperCase() + 
                                    propertyName.substring(1);
                
                try {
                    // Try with exact parameter type
                    Method setter = bean.getClass().getMethod(setterName, propertyValue.getClass());
                    setter.invoke(bean, propertyValue);
                    System.out.println("  Set property: " + propertyName + " = " + propertyValue);
                } catch (NoSuchMethodException e) {
                    // Try with primitive int for Integer
                    if (propertyValue instanceof Integer) {
                        try {
                            Method setter = bean.getClass().getMethod(setterName, int.class);
                            setter.invoke(bean, propertyValue);
                            System.out.println("  Set property: " + propertyName + " = " + propertyValue);
                        } catch (Exception ex) {
                            System.out.println("  Could not set property: " + propertyName);
                        }
                    }
                } catch (Exception e) {
                    System.out.println("  Could not set property: " + propertyName);
                }
            }
        } catch (Exception e) {
            System.err.println("  Error setting properties: " + e.getMessage());
        }
    }
    
    private void injectDependencies(Object bean, BeanDefinition definition) {
        try {
            for (Map.Entry<String, String> entry : definition.getDependencies().entrySet()) {
                String propertyName = entry.getKey();
                String dependencyName = entry.getValue();
                
                Object dependency = getBean(dependencyName);
                
                if (dependency != null) {
                    String setterName = "set" + propertyName.substring(0, 1).toUpperCase() + 
                                        propertyName.substring(1);
                    
                    Method setter = bean.getClass().getMethod(setterName, dependency.getClass());
                    setter.invoke(bean, dependency);
                    System.out.println("  Injected dependency: " + propertyName + " -> " + dependencyName);
                }
            }
        } catch (Exception e) {
            System.err.println("  Error injecting dependencies: " + e.getMessage());
        }
    }
    
    public void displayAllBeans() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("Registered Beans:");
        System.out.println("=".repeat(50));
        
        for (BeanDefinition definition : beanDefinitions.values()) {
            System.out.println("Bean: " + definition.getBeanName());
            System.out.println("  Class: " + definition.getClassName());
            System.out.println("  Scope: " + definition.getScope());
            System.out.println("  Properties: " + definition.getProperties());
            System.out.println("  Dependencies: " + definition.getDependencies());
            System.out.println();
        }
    }
    
    public void displayCacheInfo() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("Cache Information:");
        System.out.println("=".repeat(50));
        System.out.println("Singleton Cache Size: " + singletonCache.size());
        System.out.println("Cached Singletons: " + singletonCache.keySet());
    }
    
    public void destroy() {
        System.out.println("\n[BeanFactory] Destroying bean factory...");
        singletonCache.clear();
        System.out.println("[BeanFactory] Bean factory destroyed");
    }
}