package edu.universidad.parcial;

import org.springframework.web.bind.annotation.*;
// Endpoint de verificacion entregado. No modificar.
@RestController
@RequestMapping("/api/libros")
public class LibroConsultaController {
    private final LibroService servicio;
    public LibroConsultaController(LibroService servicio) { this.servicio = servicio; }
    @GetMapping("/{id}")
    public Libro buscar(@PathVariable("id") Long id) { return servicio.buscar(id); }
}
