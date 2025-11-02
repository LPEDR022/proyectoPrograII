# carrito-migracion

Migración del carrito PHP a **Spring Boot 3** con **Thymeleaf** y **MariaDB (XAMPP)**.

## Requisitos
- Java 17+
- Maven 3.9+
- XAMPP con MySQL/MariaDB activo (puerto 3306)

## Base de datos
Crea la base de datos `bd_estudiantes` en phpMyAdmin.
Al iniciar, Spring ejecutará `schema.sql` y `data.sql` para crear tablas e insertar productos de ejemplo.

## Configuración
Archivo: `src/main/resources/application.properties`
```
spring.datasource.url=jdbc:mariadb://localhost:3306/bd_estudiantes
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
```
> Cambia a `jdbc:mysql://` si usas el driver de MySQL.

## Ejecutar
1. Inicia **MySQL** en XAMPP.
2. En IntelliJ, ejecuta `CarritoMigracionApplication`.
3. Abre:
   - Catálogo: `http://localhost:8080/`
   - Carrito: `http://localhost:8080/carrito`

## Notas
- Se genera una cookie `codUsr` automáticamente para identificar el carrito.
- Reemplaza las imágenes en `src/main/resources/static/img/` por tus originales si lo deseas. Los nombres usados:
  `camera.jpg`, `external-hard-drive.jpg`, `laptop.jpg`, `watch.jpg`.
