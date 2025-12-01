// Archivo: com/example/biblioteca/mapper/RecursoMapper.java
package com.example.biblioteca.mapper;

import com.example.biblioteca.dto.RecursoRequest;
import com.example.biblioteca.dto.RecursoResponse;
import com.example.biblioteca.model.BibliotecaModel;
import org.springframework.stereotype.Component;

// Usamos @Component para que Spring pueda inyectar este Mapper.
@Component
public class RecursoMapper {

    // --- Mapeo de Entrada (DTO -> DOMINIO) ---
    public BibliotecaModel toModel(RecursoRequest dto) {
        BibliotecaModel model = new BibliotecaModel();

        // Mapea solo los campos del Request DTO
        model.setNombre(dto.getNombre());
        model.setAutor(dto.getAutor());
        model.setAnioPublicacion(dto.getAnioPublicacion());

        // Los campos de sistema (id, estado, fecha) se establecen en el Service.
        return model;
    }

    // --- Mapeo de Salida (DOMINIO -> DTO) ---
    public RecursoResponse toResponse(BibliotecaModel model) {
        RecursoResponse dto = new RecursoResponse();

        // Mapea todos los campos del Modelo al Response DTO
        dto.setId(model.getId());
        dto.setNombre(model.getNombre());
        dto.setAutor(model.getAutor());
        dto.setAnioPublicacion(model.getAnioPublicacion());
        dto.setFechaCreacion(model.getFechaCreacion());
        dto.setEstado(model.getEstado());

        return dto;
    }
}