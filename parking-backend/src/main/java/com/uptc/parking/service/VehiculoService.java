package com.uptc.parking.service;

import com.uptc.parking.dto.UsuarioResponseDTO;
import com.uptc.parking.dto.VehiculoRequestDTO;
import com.uptc.parking.dto.VehiculoResponseDTO;
import com.uptc.parking.entity.Usuario;
import com.uptc.parking.entity.Vehiculo;
import com.uptc.parking.exception.DuplicateResourceException;
import com.uptc.parking.exception.ResourceNotFoundException;
import com.uptc.parking.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class VehiculoService {

    private final VehiculoRepository vehiculoRepository;
    private final UsuarioService usuarioService;

    @Transactional
    public VehiculoResponseDTO registrar(VehiculoRequestDTO dto) {
        String placa = dto.getPlaca().toUpperCase();
        if (vehiculoRepository.existsByPlacaIgnoreCase(placa))
            throw new DuplicateResourceException("placa", placa);

        Usuario propietario = null;
        if (dto.getUsuarioId() != null) {
            propietario = usuarioService.findById(dto.getUsuarioId());
        }

        Vehiculo vehiculo = Vehiculo.builder()
                .placa(placa)
                .marca(dto.getMarca())
                .modelo(dto.getModelo())
                .color(dto.getColor())
                .tipo(dto.getTipo())
                .esInvitado(propietario == null)
                .propietario(propietario)
                .build();

        return toDTO(vehiculoRepository.save(vehiculo));
    }

    public VehiculoResponseDTO buscarPorPlaca(String placa) {
        return toDTO(findByPlaca(placa));
    }

    public Vehiculo findByPlaca(String placa) {
        return vehiculoRepository.findByPlacaIgnoreCase(placa)
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado con placa: " + placa));
    }

    public VehiculoResponseDTO toDTO(Vehiculo v) {
        UsuarioResponseDTO propietarioDTO = null;
        if (v.getPropietario() != null) {
            Usuario u = v.getPropietario();
            propietarioDTO = UsuarioResponseDTO.builder()
                    .id(u.getId())
                    .codigoInstitucional(u.getCodigoInstitucional())
                    .nombreCompleto(u.getNombreCompleto())
                    .documento(u.getDocumento())
                    .correoInstitucional(u.getCorreoInstitucional())
                    .telefono(u.getTelefono())
                    .build();
        }
        return VehiculoResponseDTO.builder()
                .id(v.getId())
                .placa(v.getPlaca())
                .marca(v.getMarca())
                .modelo(v.getModelo())
                .color(v.getColor())
                .tipo(v.getTipo())
                .esInvitado(v.getEsInvitado())
                .propietario(propietarioDTO)
                .build();
    }
}
