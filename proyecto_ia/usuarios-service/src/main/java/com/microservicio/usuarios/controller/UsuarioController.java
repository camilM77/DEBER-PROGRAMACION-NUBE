package com.microservicio.usuarios.controller;

import com.microservicio.usuarios.dto.PaginacionResponseDTO;
import com.microservicio.usuarios.dto.UsuarioRequestDTO;
import com.microservicio.usuarios.dto.UsuarioResponseDTO;
import com.microservicio.usuarios.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    // 1. GET /api/usuarios → Listar todos los usuarios con PAGINACIÓN
    @GetMapping
    public ResponseEntity<PaginacionResponseDTO<UsuarioResponseDTO>> getAllUsuarios(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase(Sort.Direction.ASC.name()) ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        return ResponseEntity.ok(usuarioService.getAllUsuarios(pageable));
    }

    // 2. GET /api/usuarios/{id} → Obtener usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> getUsuarioById(@PathVariable Long id) {
        return ResponseEntity.ok(usuarioService.getUsuarioById(id));
    }

    // 3. GET /api/usuarios/search → Buscar por nombre O email (filtros dinámicos)
    @GetMapping("/search")
    public ResponseEntity<PaginacionResponseDTO<UsuarioResponseDTO>> searchUsuarios(
            @RequestParam String termino,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(usuarioService.searchUsuarios(termino, pageable));
    }

    // 4. POST /api/usuarios → Crear nuevo usuario
    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> createUsuario(@Valid @RequestBody UsuarioRequestDTO requestDTO) {
        UsuarioResponseDTO newUsuario = usuarioService.createUsuario(requestDTO);
        return new ResponseEntity<>(newUsuario, HttpStatus.CREATED);
    }

    // 5. PUT /api/usuarios/{id} → Actualización COMPLETA del usuario
    @PutMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> updateUsuario(
            @PathVariable Long id,
            @Valid @RequestBody UsuarioRequestDTO requestDTO) {
        return ResponseEntity.ok(usuarioService.updateUsuario(id, requestDTO));
    }

    // 6. PATCH /api/usuarios/{id} → Actualización PARCIAL del usuario
    @PatchMapping("/{id}")
    public ResponseEntity<UsuarioResponseDTO> patchUsuario(
            @PathVariable Long id,
            @RequestBody UsuarioRequestDTO requestDTO) {
        return ResponseEntity.ok(usuarioService.patchUsuario(id, requestDTO));
    }

    // 7. DELETE /api/usuarios/{id} → Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUsuario(@PathVariable Long id) {
        usuarioService.deleteUsuario(id);
        return ResponseEntity.noContent().build();
    }
}
