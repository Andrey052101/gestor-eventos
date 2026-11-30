package edu.universidad.parcial;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
// Infraestructura de verificacion del punto 3. No modificar.
@RestController
@RequestMapping("/api/v1/pruebas")
public class PruebasController {
    private final ProcesadorReactivo procesador;
    public PruebasController(ProcesadorReactivo procesador) { this.procesador = procesador; }
    private Flux<Solicitud> fuente() {
        return Flux.just(
            new Solicitud(11, 4, true),
            new Solicitud(12, 2, true),
            new Solicitud(13, 5, false),
            new Solicitud(14, 3, true)
        );
    }
    @GetMapping("/procesar")
    public Mono<List<String>> procesar() { return procesador.procesar(fuente()).collectList(); }
    @GetMapping("/contar")
    public Mono<Long> contar() { return procesador.contar(fuente()); }
}
