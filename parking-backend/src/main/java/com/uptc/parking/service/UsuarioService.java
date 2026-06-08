package com.uptc.parking.service;

import com.uptc.parking.dto.UsuarioRequestDTO;
import com.uptc.parking.dto.UsuarioResponseDTO;
import com.uptc.parking.entity.Usuario;
import com.uptc.parking.exception.BusinessException;
import com.uptc.parking.exception.ResourceNotFoundException;
import com.uptc.parking.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioResponseDTO registrar(UsuarioRequestDTO dto) {
        if (usuarioRepository.existsByCodigoInstitucional(dto.getCodigoInstitucional()))
            throw new BusinessException("El código institucional ya está registrado.");
        if (usuarioRepository.existsByDocumento(dto.getDocumento()))
            throw new BusinessException("El documento ya está registrado.");
        if (usuarioRepository.existsByCorreoInstitucional(dto.getCorreoInstitucional()))
            throw new BusinessException("El correo institucional ya está registrado.");

        Usuario usuario = Usuario.builder()
                .codigoInstitucional(dto.getCodigoInstitucional())
                .nombreCompleto(dto.getNombreCompleto())
                .documento(dto.getDocumento())
                .correoInstitucional(dto.getCorreoInstitucional())
                .telefono(dto.getTelefono())
                .build();

        return toDTO(usuarioRepository.save(usuario));
    }

    public UsuarioResponseDTO buscarPorId(Long id) {
        return toDTO(findById(id));
    }

    public List<UsuarioResponseDTO> listarTodos() {
        return usuarioRepository.findAll().stream().map(this::toDTO).toList();
    }

    public Usuario findById(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + id));
    }

    private UsuarioResponseDTO toDTO(Usuario u) {
        return UsuarioResponseDTO.builder()
                .id(u.getId())
                .codigoInstitucional(u.getCodigoInstitucional())
                .nombreCompleto(u.getNombreCompleto())
                .documento(u.getDocumento())
                .correoInstitucional(u.getCorreoInstitucional())
                .telefono(u.getTelefono())
                .build();
    }
}
