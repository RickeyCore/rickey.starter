package by.rickey.config;

import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "rickey.greeter")
@NoArgsConstructor
public class GreeterProperties {
    private Boolean enabled;

    @PostConstruct
    public void init() {
        System.out.println("GreeterProperties initialized "+this);
    }
}