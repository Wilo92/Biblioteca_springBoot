package com.example.biblioteca.service.impl;

import com.example.biblioteca.model.BibliotecaModel;
import com.example.biblioteca.repository.BibliotecaRepository;
import com.example.biblioteca.service.BibliotecaServicePort;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class BibliotecaServiceImpl implements BibliotecaServicePort { // <<< IMPLEMENTA EL PUERTO

    private final BibliotecaRepository repository;

    public BibliotecaServiceImpl(BibliotecaRepository repository)
    {
        this.repository = repository;
    }

    @Override
    public BibliotecaModel crearRecurso(BibliotecaModel nuevoRecurso){
        if (nuevoRecurso.getNombre()==null || nuevoRecurso.getNombre().isEmpty()){
            throw new RuntimeException("El nombre es obligatorio");

        }
        nuevoRecurso.setFechaCreacion(new Date());
        nuevoRecurso.setEstado("CREADO");
        return repository.save(nuevoRecurso);
    }

    @Override
    public List<BibliotecaModel>obtenerTodos(){
        return repository.findAll();
    }
    @Override
    public BibliotecaModel actualizarRecurso(String id, BibliotecaModel datosActualizados) {
        Optional<BibliotecaModel> recursoOptional = repository.findById(id);

        if (recursoOptional.isEmpty()) {
            throw new RuntimeException("Recurso con ID " + id + " no existe.");
        }

        BibliotecaModel existente = recursoOptional.get();

        // Aplica lógica de actualización
        if (datosActualizados.getNombre() != null) {
            existente.setNombre(datosActualizados.getNombre());
        }

        existente.setEstado("ACTUALIZADO");

        return repository.save(existente);
    }

    // ESTE ES EL MÉTODO QUE FALTABA Y CAUSABA EL ERROR:
    @Override
    public String borrarRecurso(String id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("No se puede borrar: el recurso con ID " + id + " no existe.");
        }
        repository.deleteById(id);
        return "OK";
    }
}