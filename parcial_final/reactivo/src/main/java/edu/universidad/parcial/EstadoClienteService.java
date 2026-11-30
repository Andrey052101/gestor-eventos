package edu.universidad.parcial;

import java.time.Duration;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class EstadoClienteService {
    private final WebClient cliente;
    public EstadoClienteService(WebClient cliente) { this.cliente = cliente; }
    public Mono<String> consultarEstado() {
        // PUNTO 5: el codigo defectuoso se entrega comentado para que
        // los otros ejercicios puedan compilar y ejecutarse desde el inicio.
        // Reemplace este comentario y el retorno provisional por el codigo corregido.
        /*
        return cliente.get()
                .uri("/api/v1/fuente/estado")
                .retrieve()
                .bodyToFlux(String.class)
                .timeout(Duration.ofSeconds(3))
                .map(valor -> "Estado: " + valor)
                .onErrorResume(error -> Mono.just("Fuente no disponible"));
        */
        // return Mono.error(new UnsupportedOperationException("Pendiente"));
        return cliente.get()
                .uri("/api/v1/fuente/estado")
                .retrieve()
                .bodyToMono(String.class)
                .timeout(Duration.ofSeconds(3))
                .map(valor -> "Estado: " + valor)
                .onErrorResume(error -> Mono.just("Fuente no disponible"));
    }
}
