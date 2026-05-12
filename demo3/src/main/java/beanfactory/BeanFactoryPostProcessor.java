package beanfactory;

import java.lang.reflect.Field;
import java.util.Map;

public class BeanFactoryPostProcessor {
    
    private BeanFactory beanFactory;
    
    public BeanFactoryPostProcessor(BeanFactory beanFactory) {
        this.beanFactory = beanFactory;
    }
    
    public void postProcessBeanFactory() {
        System.out.println("\n[BeanFactoryPostProcessor] Processing bean definitions...");
        
        try {
            Field field = BeanFactory.class.getDeclaredField("beanDefinitions");
            field.setAccessible(true);
            @SuppressWarnings("unchecked")
            Map<String, BeanDefinition> definitions = (Map<String, BeanDefinition>) field.get(beanFactory);
            
            for (Map.Entry<String, BeanDefinition> entry : definitions.entrySet()) {
                BeanDefinition def = entry.getValue();
                
                // Add timestamp property to all beans
                def.addProperty("createdTimestamp", System.currentTimeMillis());
                System.out.println("  Modified definition for: " + def.getBeanName());
            }
            
            System.out.println("[BeanFactoryPostProcessor] Processing completed");
            
        } catch (Exception e) {
            System.err.println("Error in post processor: " + e.getMessage());
        }
    }
}