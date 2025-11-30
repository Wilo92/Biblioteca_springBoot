package com.example.biblioteca.controller;

import com.example.biblioteca.model.BibliotecaModel;
// Importamos la Interfaz que definimos en el Paso 1
import com.example.biblioteca.service.BibliotecaServicePort;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/biblioteca")
public class GodController {

    // 1. INYECCIÓN DEL PUERTO (la INTERFAZ)
    private final BibliotecaServicePort service;

    public GodController(BibliotecaServicePort service) {
        this.service = service;
    }

    // Los métodos permanecen igual, pero el flujo es ahora a través del Puerto.

    @PostMapping("/crear")
    public BibliotecaModel crear(@RequestBody BibliotecaModel nuevoRecurso) {
        return service.crearRecurso(nuevoRecurso);
    }

    @GetMapping("/todos")
    public List<BibliotecaModel> todos() {
        return service.obtenerTodos();
    }

    @PutMapping("/{id}/actualizar")
    public BibliotecaModel actualizar(@PathVariable String id, @RequestBody BibliotecaModel datosActualizados) {
        return service.actualizarRecurso(id, datosActualizados);
    }

    @DeleteMapping("/{id}")
    public String borrar(@PathVariable String id) {
        return service.borrarRecurso(id);
    }
}