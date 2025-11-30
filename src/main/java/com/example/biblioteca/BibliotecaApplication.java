package com.example.biblioteca;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Esta anotación le indica a Spring Boot que esta es la clase de arranque.
@SpringBootApplication
public class BibliotecaApplication {

    // Este es el método de arranque estándar de Java.
    public static void main(String[] args) {
        // Le indica a Spring Boot que inicie la aplicación.
        SpringApplication.run(BibliotecaApplication.class, args);
    }

}