# Código base del examen: tienda de abarrotes

Proyecto Spring Boot 4.1.2 (Java 17, Maven) con la capa de persistencia y
servicios ya implementada sobre H2 en memoria.

## Qué incluye

- Entidades `Categoria` y `Producto` (relación 1 a muchos).
- Repositorios Spring Data JPA.
- Servicios `CategoriaService` y `ProductoService` con el CRUD completo
  y las reglas del negocio.
- Datos de ejemplo al arrancar (`config/DataInitializer.java`).
- Dependencias de Web, Validation, springdoc-openapi y pruebas ya
  declaradas en el `pom.xml` (no necesitas añadir ninguna).

## Cómo ejecutarlo

1. Abre la carpeta `abarrotes-base` en IntelliJ IDEA Ultimate.
2. Espera a que Maven importe las dependencias y selecciona JDK 17.
3. Ejecuta la clase `AbarrotesBaseApplication`.
4. Consola de H2: http://localhost:8080/h2-console
   (JDBC URL: `jdbc:h2:mem:abarrotes`, usuario `sa`, contraseña vacía).

## Tu tarea

Completa el proyecto según el enunciado del examen:

1. Capa de API REST (controladores, DTOs y manejador global de errores).
2. Documentación con Swagger / OpenAPI.
3. Pruebas unitarias de la capa de servicios con JUnit 5 y Mockito.
