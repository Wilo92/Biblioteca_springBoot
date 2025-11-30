# API REST de Biblioteca (Arquitectura Hexagonal)

Este proyecto implementa una API REST simple para gestionar recursos de una biblioteca (CRUD completo) utilizando el framework **Spring Boot** y el patrón de diseño **Arquitectura Hexagonal** (Puertos y Adaptadores).

---

## Arquitectura y Diseño

El proyecto fue diseñado siguiendo la **Arquitectura Hexagonal** para asegurar el desacoplamiento entre el Core de Negocio y las tecnologías externas (web y base de datos).

| Capa | Componente Principal | Rol en el Diseño |
| :--- | :--- | :--- |
| **Adaptador de Entrada** | `GodController.java` | Recibe peticiones HTTP y llama al Puerto Principal. |
| **Puerto Principal** | `BibliotecaServicePort.java` | **Interfaz (Contrato)**. Define la funcionalidad del Core de Negocio. |
| **Core de Negocio** | `BibliotecaServiceImpl.java` | **Lógica de Negocio**. Implementa el Puerto y coordina la persistencia. |
| **Adaptador de Salida** | `BibliotecaRepository.java` | **Persistencia**. Adaptador que usa Spring Data JPA para comunicarse con la DB. |

---

## Tecnologías Utilizadas

* **Framework:** Spring Boot 3.3.1
* **Lenguaje:** Java 21
* **Base de Datos (Desarrollo):** H2 Database (en memoria)
* **Persistencia:** Spring Data JPA / Hibernate
* **Gestor de Dependencias:** Maven

---

##  Cómo Ejecutar el Proyecto

### Requisitos Previos

* Java Development Kit (JDK) 21 o superior.
* Maven 3.x
* IntelliJ IDEA (o cualquier IDE de tu preferencia).

### Pasos de Ejecución

1.  **Clonar/Abrir el Proyecto:** Abre el proyecto en IntelliJ IDEA.
2.  **Configuración de Maven:** Si es necesario, recarga las dependencias de Maven para asegurar que `h2database` esté disponible.
3.  **Configuración de la Base de Datos:** Las credenciales están definidas en `src/main/resources/application.properties`.
    * Puerto de la aplicación: `8080`
4.  **Iniciar la Aplicación:** Ejecuta la clase principal **`BibliotecaApplication.java`** (busca el método `main` y usa el botón de "Run").

El servidor Tomcat iniciará en el puerto **`8080`**.

---

##  Endpoints de la API

La API expone los siguientes endpoints, accesibles desde `http://localhost:8080/api/biblioteca`:

| Método | Endpoint | Descripción | Body/Parámetros |
| :--- | :--- | :--- | :--- |
| **POST** | `/api/biblioteca/crear` | Crea un nuevo recurso. | Objeto `BibliotecaModel` (JSON) |
| **GET** | `/api/biblioteca/todos` | Obtiene todos los recursos guardados. | Ninguno |
| **PUT** | `/api/biblioteca/{id}/actualizar` | Actualiza un recurso por su ID. | `{id}` en URL, JSON con campos a actualizar |
| **DELETE** | `/api/biblioteca/{id}` | Elimina un recurso por su ID. | `{id}` en URL |

### Acceso a la Consola H2

Durante la ejecución en modo desarrollo, la base de datos H2 es accesible en:

* **URL:** `http://localhost:8080/h2-console`
* **JDBC URL:** `jdbc:h2:mem:bibliotecaDB` (Usar esta URL para conectar).
* **User:** `sa`
* **Password:** `password`