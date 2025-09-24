package pe.ffernacu.dependency_injection.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import pe.ffernacu.dependency_injection.config.GeneratorConfig;
import pe.ffernacu.dependency_injection.util.UtilGenerator;

@Service
public class GeneratorService {

    @Autowired
    private UtilGenerator utilGenerator;

    @Autowired
    private GeneratorConfig generatorConfig;

    public String getGeneratorService(){
        return generatorConfig.getMessage() + utilGenerator.getGenerator();
    }
}
