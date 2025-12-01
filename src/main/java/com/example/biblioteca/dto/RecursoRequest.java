// Archivo: com/example/biblioteca/dto/RecursoRequest.java
package com.example.biblioteca.dto;


public class RecursoRequest {

    private String nombre;
    private String autor;
    private Integer anioPublicacion;


    public RecursoRequest() {}

    public String getNombre(){
        return  nombre;
    }

    public String getAutor() { // <--- ¡Asegúrate de que este método exista!
        return autor;
    }

    public Integer getAnioPublicacion() {
        return anioPublicacion;
    }

    // 4. SETTERS (Aunque el Request DTO a veces no los necesita, son buena práctica)

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnioPublicacion(Integer anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }
}