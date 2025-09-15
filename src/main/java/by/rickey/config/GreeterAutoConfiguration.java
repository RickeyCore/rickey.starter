package by.rickey.config;

import by.rickey.Greeter;
import jakarta.annotation.PostConstruct;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(GreeterProperties.class)
@ConditionalOnClass(Greeter.class)
@ConditionalOnProperty(prefix = "rickey.greeter", name = "enabled", havingValue = "true", matchIfMissing = true)
public class GreeterAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public Greeter getGreeter(){
        return new Greeter();
    }

    @PostConstruct
    public void init() {
        System.out.println("GreeterAutoConfiguration initialized " + this);
    }

}
