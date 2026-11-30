package edu.universidad.parcial;

import java.time.Duration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
// PUNTO 4: complete las anotaciones y el cuerpo del metodo.
@RestController
public class PrestamoController {
    @GetMapping(value = "/api/v1/reactive/prestamos", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> eventos() {
        return Flux.interval(Duration.ofSeconds(1))
                .take(4)
                .map(i -> "Prestamo " + (i + 1));
    }
}
