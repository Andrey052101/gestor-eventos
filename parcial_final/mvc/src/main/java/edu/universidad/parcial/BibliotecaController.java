package edu.universidad.parcial;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

import org.springframework.http.ResponseEntity;

// PUNTO 1: complete las anotaciones y el cuerpo del metodo.
public class BibliotecaController {
    public ResponseEntity<Map<String, String>> consultar(String usuario) {
        AtomicReference<String> nombreFinal = null;

        if (usuario == null) {
            nombreFinal.set("Visitante");
        } else {
            nombreFinal.set(usuario.trim());
            if (nombreFinal.get().isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "Usuario inválido"));
            }
        }

        return ResponseEntity.status(501).body(Map.of("error", "Pendiente"));

    }
}
