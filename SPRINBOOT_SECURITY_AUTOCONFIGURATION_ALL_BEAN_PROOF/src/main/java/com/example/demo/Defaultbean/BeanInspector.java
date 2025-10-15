package com.example.demo.Defaultbean;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class BeanInspector implements CommandLineRunner {

    private final ApplicationContext context;

    public BeanInspector(ApplicationContext context) {
        this.context = context;
    }
    
    

    @Override
    public void run(String... args) {
        String[] beanNames = context.getBeanDefinitionNames();
        for (String beanName : beanNames) {
            if (beanName.contains("security") || beanName.contains("AuthenticationManager") 
                || beanName.contains("UserDetailsService")) {
                System.out.println("Security Bean Loaded: " + beanName);
            }
        }
    }
}
