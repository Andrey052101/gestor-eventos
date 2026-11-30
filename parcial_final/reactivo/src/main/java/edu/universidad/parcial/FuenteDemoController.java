package edu.universidad.parcial;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
@RestController
public class FuenteDemoController {
    @GetMapping("/api/v1/fuente/estado")
    public Mono<String> fuente() { return Mono.just("SERVICIO_ACTIVO"); }
}
