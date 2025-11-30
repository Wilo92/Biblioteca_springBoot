package com.example.biblioteca.service;

import com.example.biblioteca.model.BibliotecaModel;
import java.util.List;

// Este es el PUERTO PRINCIPAL
public interface BibliotecaServicePort {
    BibliotecaModel crearRecurso(BibliotecaModel nuevoRecurso);
    List<BibliotecaModel> obtenerTodos();
    BibliotecaModel actualizarRecurso(String id, BibliotecaModel datosActualizados);
    String borrarRecurso(String id);
}