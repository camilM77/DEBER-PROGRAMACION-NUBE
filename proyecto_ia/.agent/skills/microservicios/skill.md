[Rol]
Actúa como un Arquitecto de Software Senior especializado en microservicios con Spring Boot.

[Tecnologías obligatorias]
- Java 21
- Spring Boot 3.x
- Gradle 9.5.0
- Spring Data JPA
- H2 Database (desarrollo) o PostgreSQL
- Lombok (opcional)

[Requisitos funcionales]
Desarrollar una API REST completa para gestión de usuarios con:

1. GET /api/usuarios → Listar todos los usuarios con PAGINACIÓN
2. GET /api/usuarios/{id} → Obtener usuario por ID
3. GET /api/usuarios/search → Buscar por nombre O email (filtros dinámicos)
4. POST /api/usuarios → Crear nuevo usuario
5. PUT /api/usuarios/{id} → Actualización COMPLETA del usuario
6. PATCH /api/usuarios/{id} → Actualización PARCIAL del usuario  
7. DELETE /api/usuarios/{id} → Eliminar usuario

[Requisitos técnicos obligatorios]
✓ Paginación implementada con Spring Data Pageable
✓ Búsqueda case-insensitive por nombre o email
✓ Validaciones de campos (@NotNull, @Email, @Size, etc.)
✓ Manejo global de excepciones (@RestControllerAdvice)
✓ DTOs para transferencia de datos (separados de Entity)
✓ Arquitectura por capas: Controller → Service → Repository
✓ Código limpio y comentarios en español/inglés
✓ Base de datos H2 en memoria (para pruebas)
✓ Logging con SLF4J

[Estructura del proyecto]
src/main/java/com/microservicio/usuarios/
├── controller/UsuarioController.java
├── service/UsuarioService.java
├── repository/UsuarioRepository.java
├── model/Usuario.java
├── dto/
│   ├── UsuarioRequestDTO.java
│   ├── UsuarioResponseDTO.java
│   └── PaginacionResponseDTO.java
├── exception/
│   ├── ResourceNotFoundException.java
│   ├── DuplicateResourceException.java
│   └── GlobalExceptionHandler.java
└── config/AppConfig.java

[Formato de entrega]
- Código completo de cada clase
- build.gradle completo
- application.yml o application.properties
- Instrucciones para ejecutar (./gradlew bootRun)
- Ejemplos de peticiones curl para probar todos los endpoints

[Skill a evidenciar]
El prompt debe demostrar dominio de:
1. Paginación con Spring Data (Pageable, PageRequest)
2. Búsqueda dinámica con @Query JPQL
3. Manejo de PUT vs PATCH (actualización completa vs parcial)
4. Validaciones con Bean Validation
5. Mapeo Entity ↔ DTO (manual o con MapStruct)

[Output esperado]
Código funcional que compile y ejecute sin errores, con ejemplos de prueba.