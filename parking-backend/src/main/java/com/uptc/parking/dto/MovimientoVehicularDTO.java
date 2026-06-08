package com.uptc.parking.dto;

import com.uptc.parking.entity.EstadoMovimiento;
import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class MovimientoVehicularDTO {
    private Long id;
    private LocalDateTime fechaHoraIngreso;
    private LocalDateTime fechaHoraSalida;
    private EstadoMovimiento estado;
    private String placaVehiculo;
    private String nombrePortero;
}
