// Archivo: com/example/biblioteca/controller/GodController.java
package com.example.biblioteca.controller;

import com.example.biblioteca.dto.RecursoRequest;
import com.example.biblioteca.dto.RecursoResponse;
import com.example.biblioteca.mapper.RecursoMapper; // Importamos el Mapper
import com.example.biblioteca.model.BibliotecaModel;
import com.example.biblioteca.service.BibliotecaServicePort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/biblioteca")
public class GodController {

    private final BibliotecaServicePort service;
    private final RecursoMapper mapper; // Inyectamos el Mapper

    // Constructor con Inyección de Dependencias
    public GodController(BibliotecaServicePort service, RecursoMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    // 1. CREAR RECURSO (Cambia a RecursoRequest como entrada y RecursoResponse como salida)
    @PostMapping("/crear")
    public ResponseEntity<RecursoResponse> crearRecurso(@RequestBody RecursoRequest recursoDto) {

        // Mapeo: DTO (externo) -> Model (dominio)
        BibliotecaModel modelEntrada = mapper.toModel(recursoDto);

        // Llamada al Core de Negocio (Service) que trabaja con el Model
        BibliotecaModel modelSalida = service.crearRecurso(modelEntrada);

        // Mapeo: Model (dominio) -> DTO (salida para el cliente)
        return ResponseEntity.ok(mapper.toResponse(modelSalida));
    }

    // 2. OBTENER TODOS (Cambia la salida a una lista de RecursoResponse)
    @GetMapping("/todos")
    public ResponseEntity<List<RecursoResponse>> obtenerTodos() {

        // Llamada al Core de Negocio para obtener la lista de Models
        List<BibliotecaModel> modelos = service.obtenerTodos();

        // Mapeo: Convertir la lista de Models a lista de Response DTOs
        List<RecursoResponse> responseDtos = modelos.stream()
                .map(mapper::toResponse) // Usamos la referencia al método toResponse
                .collect(Collectors.toList());

        return ResponseEntity.ok(responseDtos);
    }

    // 3. ACTUALIZAR RECURSO
    @PutMapping("/{id}/actualizar")
    public ResponseEntity<RecursoResponse> actualizarRecurso(
            @PathVariable String id,
            @RequestBody RecursoRequest datosActualizadosDto) {

        // Mapeo: DTO -> Model
        BibliotecaModel modelEntrada = mapper.toModel(datosActualizadosDto);

        // Llamada al Core de Negocio
        BibliotecaModel modelSalida = service.actualizarRecurso(id, modelEntrada);

        // Mapeo: Model -> DTO
        return ResponseEntity.ok(mapper.toResponse(modelSalida));
    }

    // 4. BORRAR RECURSO (El DTO no aplica, sigue devolviendo un String)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> borrarRecurso(@PathVariable String id) {
        String resultado = service.borrarRecurso(id);
        return ResponseEntity.ok("Recurso con ID " + id + " eliminado: " + resultado);
    }
}