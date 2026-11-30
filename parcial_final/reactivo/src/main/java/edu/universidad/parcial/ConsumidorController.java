package edu.universidad.parcial;

import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
@RestController
public class ConsumidorController {
    private final EstadoClienteService servicio;
    public ConsumidorController(EstadoClienteService servicio) { this.servicio = servicio; }
    @GetMapping("/api/v1/reactive/estado-remoto")
    public Mono<String> consultar() { return servicio.consultarEstado(); }
}
