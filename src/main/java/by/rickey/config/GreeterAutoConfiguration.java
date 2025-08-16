package by.rickey.config;

import by.rickey.Greeter;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnClass(Greeter.class)
@EnableConfigurationProperties(GreeterProperties.class)
@ConditionalOnProperty(prefix = "rickey.greeter", name = "enabled", havingValue = "true")
public class GreeterAutoConfiguration {

    @Bean
    public Greeter getGreeter(){
        return new Greeter();
    }

    @PostConstruct
    public void init() {
        System.out.println("GreeterAutoConfiguration initialized " + this);
    }


}
