package com.uptc.parking.service;

import com.uptc.parking.dto.UsuarioRequestDTO;
import com.uptc.parking.dto.UsuarioResponseDTO;
import com.uptc.parking.entity.Usuario;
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
        Usuario usuario = Usuario.builder()
                .codigoInstitucional(dto.getCodigoInstitucional())
                .nombreCompleto(dto.getNombreCompleto())
                .documento(dto.getDocumento())
                .correoInstitucional(dto.getCorreoInstitucional())
                .telefono(dto.getTelefono())
                .build();

        return toDTO(usuarioRepository.save(usuario));
    }

    public UsuarioResponseDTO buscarPorCorreo(String correo) {
        return usuarioRepository.findFirstByCorreoInstitucional(correo)
                .map(this::toDTO)
                .orElse(null);
    }

    public UsuarioResponseDTO actualizar(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = findById(id);
        usuario.setCodigoInstitucional(dto.getCodigoInstitucional());
        usuario.setNombreCompleto(dto.getNombreCompleto());
        usuario.setDocumento(dto.getDocumento());
        usuario.setCorreoInstitucional(dto.getCorreoInstitucional());
        usuario.setTelefono(dto.getTelefono());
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
