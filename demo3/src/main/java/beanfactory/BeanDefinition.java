package beanfactory;

import java.util.HashMap;
import java.util.Map;

public class BeanDefinition {
    private String beanName;
    private String className;
    private String scope;
    private Map<String, Object> properties;
    private Map<String, String> dependencies;
    
    public BeanDefinition() {
        this.properties = new HashMap<>();
        this.dependencies = new HashMap<>();
        this.scope = "singleton";
    }
    
    public String getBeanName() {
        return beanName;
    }
    
    public void setBeanName(String beanName) {
        this.beanName = beanName;
    }
    
    public String getClassName() {
        return className;
    }
    
    public void setClassName(String className) {
        this.className = className;
    }
    
    public String getScope() {
        return scope;
    }
    
    public void setScope(String scope) {
        this.scope = scope;
    }
    
    public Map<String, Object> getProperties() {
        return properties;
    }
    
    public void addProperty(String name, Object value) {
        this.properties.put(name, value);
    }
    
    public Map<String, String> getDependencies() {
        return dependencies;
    }
    
    public void addDependency(String propertyName, String beanName) {
        this.dependencies.put(propertyName, beanName);
    }
    
    public boolean isSingleton() {
        return "singleton".equalsIgnoreCase(scope);
    }
    
    public boolean isPrototype() {
        return "prototype".equalsIgnoreCase(scope);
    }
}