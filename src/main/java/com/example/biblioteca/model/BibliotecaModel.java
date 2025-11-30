package com.example.biblioteca.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.util.Date;

@Entity // Marca la clase como una Entidad/Tabla de base de datos
public class BibliotecaModel {

    // 1. Clave Primaria (ID)
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    // 2. Atributos Privados (Encapsulamiento)
    private String nombre;
    private int numero;
    private double valor;
    private String descripcion;
    private Date fechaCreacion; // Usamos Date en lugar de String
    private String estado;

    // 3. Constructor Vacío (Obligatorio para JPA)
    public BibliotecaModel() {
    }

    // 4. Getters y Setters para acceso encapsulado

    public String getId() {
        return id;
    }

    // No se define setId para que JPA maneje la generación. Si es manual, se puede añadir.
    // public void setId(String id) { this.id = id; }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Date fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}