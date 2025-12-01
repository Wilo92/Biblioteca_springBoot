// Archivo: com/example/biblioteca/model/BibliotecaModel.java
package com.example.biblioteca.model;

import jakarta.persistence.*;
import java.util.Date;

// La entidad debe tener campos privados y métodos públicos (Encapsulación)
@Entity
public class BibliotecaModel {

    // Campos internos y de la DB
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    // Campos del negocio
    private String nombre;
    private String autor;
    private Integer anioPublicacion;

    // Campos de auditoría/estado
    private Date fechaCreacion;
    private String estado;

    // Constructor vacío (necesario para JPA/Hibernate)
    public BibliotecaModel() {}

    // --- GETTERS Y SETTERS ---

    // Getters
    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getAutor() {
        return autor;
    }

    public Integer getAnioPublicacion() {
        return anioPublicacion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    // Setters

    // El ID no se suele setear manualmente, pero es bueno tenerlo para pruebas si es necesario
    public void setId(String id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAutor(String autor) { // <--- ESTE ES EL MÉTODO QUE FALTABA
        this.autor = autor;
    }

    public void setAnioPublicacion(Integer anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}