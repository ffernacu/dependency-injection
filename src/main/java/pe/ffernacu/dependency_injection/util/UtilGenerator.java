package pe.ffernacu.dependency_injection.util;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "directory.app")
public class UtilGenerator {
    private String name;
    private String type;

    public String getGenerator(){
        return ", se genero un component bean: "+ "("+ name + ", " + type+ ")";
    }
}
