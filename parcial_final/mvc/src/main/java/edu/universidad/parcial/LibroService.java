package edu.universidad.parcial;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

// INFRAESTRUCTURA ENTREGADA. No modificar.
@Service
public class LibroService {
    private final Map<Long, Libro> datos = new ConcurrentHashMap<>();
    private final AtomicLong consecutivo = new AtomicLong();
    public Libro crear(LibroRequest entrada) {
        if (entrada == null || entrada.titulo() == null || entrada.titulo().isBlank()
                || entrada.paginas() == null || entrada.paginas() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Datos invalidos");
        }
        long id = consecutivo.incrementAndGet();
        Libro nuevo = new Libro(id, entrada.titulo().strip(), entrada.paginas());
        datos.put(id, nuevo);
        return nuevo;
    }
    public Libro buscar(Long id) {
        Libro recurso = datos.get(id);
        if (recurso == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No encontrado");
        return recurso;
    }
    public void eliminar(Long id) {
        if (datos.remove(id) == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No encontrado");
    }
}
