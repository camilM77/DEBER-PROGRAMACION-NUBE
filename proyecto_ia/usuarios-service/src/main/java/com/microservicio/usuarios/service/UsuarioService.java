package com.microservicio.usuarios.service;

import com.microservicio.usuarios.dto.PaginacionResponseDTO;
import com.microservicio.usuarios.dto.UsuarioRequestDTO;
import com.microservicio.usuarios.dto.UsuarioResponseDTO;
import com.microservicio.usuarios.exception.DuplicateResourceException;
import com.microservicio.usuarios.exception.ResourceNotFoundException;
import com.microservicio.usuarios.model.Usuario;
import com.microservicio.usuarios.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Transactional(readOnly = true)
    public PaginacionResponseDTO<UsuarioResponseDTO> getAllUsuarios(Pageable pageable) {
        Page<Usuario> usuariosPage = usuarioRepository.findAll(pageable);
        return mapToPaginacionResponse(usuariosPage);
    }

    @Transactional(readOnly = true)
    public UsuarioResponseDTO getUsuarioById(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));
        return mapToDTO(usuario);
    }

    @Transactional(readOnly = true)
    public PaginacionResponseDTO<UsuarioResponseDTO> searchUsuarios(String termino, Pageable pageable) {
        Page<Usuario> usuariosPage = usuarioRepository.searchByNombreOrEmail(termino, pageable);
        return mapToPaginacionResponse(usuariosPage);
    }

    @Transactional
    public UsuarioResponseDTO createUsuario(UsuarioRequestDTO requestDTO) {
        if (usuarioRepository.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException("El email ya está registrado: " + requestDTO.getEmail());
        }

        Usuario usuario = Usuario.builder()
                .nombre(requestDTO.getNombre())
                .email(requestDTO.getEmail())
                .password(requestDTO.getPassword()) // En un caso real, la contraseña debería encriptarse (ej. BCrypt)
                .build();

        Usuario savedUsuario = usuarioRepository.save(usuario);
        return mapToDTO(savedUsuario);
    }

    @Transactional
    public UsuarioResponseDTO updateUsuario(Long id, UsuarioRequestDTO requestDTO) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));

        // Verificar si el nuevo email ya existe y pertenece a otro usuario
        if (!usuario.getEmail().equals(requestDTO.getEmail()) && usuarioRepository.existsByEmail(requestDTO.getEmail())) {
            throw new DuplicateResourceException("El email ya está registrado: " + requestDTO.getEmail());
        }

        usuario.setNombre(requestDTO.getNombre());
        usuario.setEmail(requestDTO.getEmail());
        usuario.setPassword(requestDTO.getPassword()); // Actualización completa

        Usuario updatedUsuario = usuarioRepository.save(usuario);
        return mapToDTO(updatedUsuario);
    }

    @Transactional
    public UsuarioResponseDTO patchUsuario(Long id, UsuarioRequestDTO requestDTO) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));

        if (requestDTO.getNombre() != null && !requestDTO.getNombre().isBlank()) {
            usuario.setNombre(requestDTO.getNombre());
        }

        if (requestDTO.getEmail() != null && !requestDTO.getEmail().isBlank()) {
            if (!usuario.getEmail().equals(requestDTO.getEmail()) && usuarioRepository.existsByEmail(requestDTO.getEmail())) {
                throw new DuplicateResourceException("El email ya está registrado: " + requestDTO.getEmail());
            }
            usuario.setEmail(requestDTO.getEmail());
        }

        if (requestDTO.getPassword() != null && !requestDTO.getPassword().isBlank()) {
            usuario.setPassword(requestDTO.getPassword());
        }

        Usuario updatedUsuario = usuarioRepository.save(usuario);
        return mapToDTO(updatedUsuario);
    }

    @Transactional
    public void deleteUsuario(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con ID: " + id));
        usuarioRepository.delete(usuario);
    }

    // Métodos de mapeo (Entity <-> DTO)
    private UsuarioResponseDTO mapToDTO(Usuario usuario) {
        return UsuarioResponseDTO.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .email(usuario.getEmail())
                .fechaCreacion(usuario.getFechaCreacion())
                .build();
    }

    private PaginacionResponseDTO<UsuarioResponseDTO> mapToPaginacionResponse(Page<Usuario> page) {
        List<UsuarioResponseDTO> content = page.getContent().stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());

        return PaginacionResponseDTO.<UsuarioResponseDTO>builder()
                .contenido(content)
                .numeroPagina(page.getNumber())
                .tamanoPagina(page.getSize())
                .totalElementos(page.getTotalElements())
                .totalPaginas(page.getTotalPages())
                .ultima(page.isLast())
                .build();
    }
}
