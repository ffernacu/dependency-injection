package pe.ffernacu.dependency_injection.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.ffernacu.dependency_injection.service.GeneratorService;

@RestController
@RequestMapping("api/generator")
@RequiredArgsConstructor
public class GeneratorController {

    private final GeneratorService generatorService;

    @GetMapping
    public ResponseEntity<String> getGenerator(){
        return  ResponseEntity.ok().body(generatorService.getGeneratorService());
    }
}
