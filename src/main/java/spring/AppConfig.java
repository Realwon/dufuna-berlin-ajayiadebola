
package spring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;

@Configuration
@ComponentScan(basePackages = "spring")
public class AppConfig {

    @Bean
    public PropertyService propertyService() {
        return new PropertyService();
    }
}
