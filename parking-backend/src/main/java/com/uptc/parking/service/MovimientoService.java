package com.uptc.parking.service;

import com.uptc.parking.dto.MovimientoVehicularDTO;
import com.uptc.parking.dto.OcupacionDTO;
import com.uptc.parking.dto.VehiculoResponseDTO;
import com.uptc.parking.entity.*;
import com.uptc.parking.exception.BusinessException;
import com.uptc.parking.exception.ResourceNotFoundException;
import com.uptc.parking.repository.MovimientoVehicularRepository;
import com.uptc.parking.repository.PorteroRepository;
import com.uptc.parking.repository.VehiculoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MovimientoService {

    private final MovimientoVehicularRepository movimientoRepository;
    private final VehiculoRepository vehiculoRepository;
    private final PorteroRepository porteroRepository;
    private final VehiculoService vehiculoService;

    @Value("${parking.capacidad.total}")
    private int capacidadTotal;

    public Map<String, Object> registrarIngreso(String placa) {
        String placaNorm = placa.toUpperCase();
        Portero portero = getPorteroAutenticado();

        Vehiculo vehiculo = vehiculoRepository.findByPlacaIgnoreCase(placaNorm)
                .orElse(null);

        boolean esNuevoInvitado = false;
        if (vehiculo == null) {
            vehiculo = Vehiculo.builder()
                    .placa(placaNorm)
                    .esInvitado(true)
                    .build();
            vehiculo = vehiculoRepository.save(vehiculo);
            esNuevoInvitado = true;
        }

        boolean yaAdentro = movimientoRepository
                .findTopByVehiculoAndEstadoOrderByFechaHoraIngresoDesc(vehiculo, EstadoMovimiento.ACTIVO)
                .isPresent();
        if (yaAdentro)
            throw new BusinessException("El vehículo con placa " + placaNorm + " ya se encuentra dentro del parqueadero.");

        MovimientoVehicular movimiento = MovimientoVehicular.builder()
                .vehiculo(vehiculo)
                .portero(portero)
                .fechaHoraIngreso(LocalDateTime.now())
                .estado(EstadoMovimiento.ACTIVO)
                .build();

        movimientoRepository.save(movimiento);

        return Map.of(
                "mensaje", "Ingreso registrado correctamente.",
                "placa", placaNorm,
                "esInvitado", esNuevoInvitado,
                "vehiculo", vehiculoService.toDTO(vehiculo)
        );
    }

    public Map<String, Object> registrarSalida(String placa) {
        String placaNorm = placa.toUpperCase();
        Portero portero = getPorteroAutenticado();

        Vehiculo vehiculo = vehiculoRepository.findByPlacaIgnoreCase(placaNorm)
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado con placa: " + placaNorm));

        MovimientoVehicular movimiento = movimientoRepository
                .findTopByVehiculoAndEstadoOrderByFechaHoraIngresoDesc(vehiculo, EstadoMovimiento.ACTIVO)
                .orElseThrow(() -> new BusinessException("El vehículo con placa " + placaNorm + " no tiene un ingreso activo."));

        movimiento.setFechaHoraSalida(LocalDateTime.now());
        movimiento.setEstado(EstadoMovimiento.FINALIZADO);
        movimientoRepository.save(movimiento);

        return Map.of(
                "mensaje", "Salida registrada correctamente.",
                "placa", placaNorm,
                "vehiculo", vehiculoService.toDTO(vehiculo)
        );
    }

    public OcupacionDTO consultarOcupacion() {
        int ocupados = (int) movimientoRepository.countByEstado(EstadoMovimiento.ACTIVO);
        return OcupacionDTO.builder()
                .capacidadTotal(capacidadTotal)
                .espaciosOcupados(ocupados)
                .espaciosDisponibles(Math.max(0, capacidadTotal - ocupados))
                .build();
    }

    public List<MovimientoVehicularDTO> obtenerRecientes() {
        return movimientoRepository.findTop20ByOrderByFechaHoraIngresoDesc()
                .stream().map(this::toDTO).toList();
    }

    public List<MovimientoVehicularDTO> historialPorPlaca(String placa) {
        Vehiculo vehiculo = vehiculoRepository.findByPlacaIgnoreCase(placa.toUpperCase())
                .orElseThrow(() -> new ResourceNotFoundException("Vehículo no encontrado: " + placa));
        return movimientoRepository.findByVehiculoOrderByFechaHoraIngresoDesc(vehiculo)
                .stream().map(this::toDTO).toList();
    }

    private Portero getPorteroAutenticado() {
        String correo = SecurityContextHolder.getContext().getAuthentication().getName();
        return porteroRepository.findByCorreo(correo)
                .orElseThrow(() -> new ResourceNotFoundException("Portero no encontrado."));
    }

    private MovimientoVehicularDTO toDTO(MovimientoVehicular m) {
        return MovimientoVehicularDTO.builder()
                .id(m.getId())
                .fechaHoraIngreso(m.getFechaHoraIngreso())
                .fechaHoraSalida(m.getFechaHoraSalida())
                .estado(m.getEstado())
                .placaVehiculo(m.getVehiculo().getPlaca())
                .nombrePortero(m.getPortero().getNombre())
                .build();
    }
}
