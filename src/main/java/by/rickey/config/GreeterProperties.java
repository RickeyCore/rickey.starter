package by.rickey.config;


import jakarta.annotation.PostConstruct;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Getter
@Setter
@ConfigurationProperties(prefix = "rickey.greeter")
@NoArgsConstructor
public class GreeterProperties {
    private Boolean enabled;

    @PostConstruct
    public void init() {
        System.out.println("GreeterProperties initialized "+this);
    }
}

