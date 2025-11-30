package com.example.biblioteca.repository;

import com.example.biblioteca.model.BibliotecaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
// Le decimos a Spring que maneje objetos BibliotecaModel con ID de tipo String
public interface BibliotecaRepository extends JpaRepository<BibliotecaModel, String> {
    // Todos los métodos CRUD (guardar, buscar, eliminar) se heredan automáticamente.
}