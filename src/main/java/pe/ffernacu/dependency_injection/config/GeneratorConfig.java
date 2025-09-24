package pe.ffernacu.dependency_injection.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GeneratorConfig {

    @Bean
    public String getMessage(){
        return new String("se creo un configuration bean");
    }
}
