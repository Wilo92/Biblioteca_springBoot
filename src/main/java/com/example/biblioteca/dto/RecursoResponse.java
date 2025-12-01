// Archivo: com/example/biblioteca/dto/RecursoResponse.java
package com.example.biblioteca.dto;

import java.util.Date;

public class RecursoResponse {

    // Atributos
    private String id;
    private String nombre;
    private String autor;
    private Integer anioPublicacion;
    private Date fechaCreacion;
    private String estado;

    // Constructor vacío
    public RecursoResponse() {}

    // --- GETTERS (Necesarios para que Spring convierta a JSON) ---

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

    // --- SETTERS (Necesarios para que el RecursoMapper pueda construir el DTO) ---

    public void setId(String id) { // <--- ¡ESTE ES EL MÉTODO QUE FALTABA!
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAutor(String autor) {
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