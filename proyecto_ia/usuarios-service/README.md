# Microservicio de Gestión de Usuarios

Este proyecto es una API RESTful desarrollada con Spring Boot para la gestión de usuarios, cumpliendo con los requerimientos técnicos de la prueba.

## Tecnologías Utilizadas
- Java 21
- Spring Boot 3.2.5
- Gradle 9.5.0
- Spring Data JPA
- H2 Database (En memoria)
- Lombok

## Requisitos Previos
- Java 21 instalado (`java -version`)
- No se requiere Gradle preinstalado, se usa el wrapper (`gradlew`).

## Ejecutar la Aplicación

Para ejecutar la aplicación localmente, abre una terminal en la raíz de este proyecto y ejecuta:

**En Linux/macOS:**
```bash
./gradlew bootRun
```

**En Windows:**
```bash
gradlew.bat bootRun
```

La aplicación se iniciará en `http://localhost:8080`.
La consola de la base de datos H2 está disponible en `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:usuariosdb`, User: `sa`, Password: `password`).

## Ejemplos de Peticiones (CURL)

### 1. Crear Usuario (POST)
```bash
curl -X POST http://localhost:8080/api/usuarios \
-H "Content-Type: application/json" \
-d '{
  "nombre": "Juan Perez",
  "email": "juan.perez@example.com",
  "password": "securepassword123"
}'
```

### 2. Listar Usuarios con Paginación (GET)
```bash
curl -X GET "http://localhost:8080/api/usuarios?page=0&size=5&sortBy=id&sortDir=asc"
```

### 3. Obtener Usuario por ID (GET)
```bash
curl -X GET http://localhost:8080/api/usuarios/1
```

### 4. Buscar Usuarios por Nombre o Email (GET)
```bash
curl -X GET "http://localhost:8080/api/usuarios/search?termino=juan&page=0&size=10"
```

### 5. Actualización Completa (PUT)
```bash
curl -X PUT http://localhost:8080/api/usuarios/1 \
-H "Content-Type: application/json" \
-d '{
  "nombre": "Juan Perez Actualizado",
  "email": "juan.actualizado@example.com",
  "password": "newpassword123"
}'
```

### 6. Actualización Parcial (PATCH)
```bash
curl -X PATCH http://localhost:8080/api/usuarios/1 \
-H "Content-Type: application/json" \
-d '{
  "nombre": "Juan Solo Nombre Modificado"
}'
```

### 7. Eliminar Usuario (DELETE)
```bash
curl -X DELETE http://localhost:8080/api/usuarios/1
```

### Prueba de Validaciones (Error 400 Bad Request)
```bash
curl -X POST http://localhost:8080/api/usuarios \
-H "Content-Type: application/json" \
-d '{
  "nombre": "J",
  "email": "email-invalido",
  "password": "123"
}'
```
