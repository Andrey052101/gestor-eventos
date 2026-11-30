package edu.universidad.parcial;

import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
@Service
public class ProcesadorReactivo {
    // PUNTO 3: implemente ambos metodos para cualquier fuente.
    public Flux<String> procesar(Flux<Solicitud> fuente) {
        return fuente
                .filter(s -> s.activa() && s.prioridad() >= 3)
                .map(s -> "SOL-" + s.id());
    }
    public Mono<Long> contar(Flux<Solicitud> fuente) {
        return fuente
                .filter(s -> s.activa() && s.prioridad() >= 3)
                .count();
    }
}
