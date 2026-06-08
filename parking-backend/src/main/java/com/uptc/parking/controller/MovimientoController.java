package com.uptc.parking.controller;

import com.uptc.parking.dto.IngresoVehiculoDTO;
import com.uptc.parking.dto.MovimientoVehicularDTO;
import com.uptc.parking.dto.OcupacionDTO;
import com.uptc.parking.dto.SalidaVehiculoDTO;
import com.uptc.parking.service.MovimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/movimientos")
@RequiredArgsConstructor
public class MovimientoController {

    private final MovimientoService movimientoService;

    @PostMapping("/ingreso")
    public ResponseEntity<Map<String, Object>> registrarIngreso(@Valid @RequestBody IngresoVehiculoDTO dto) {
        return ResponseEntity.ok(movimientoService.registrarIngreso(dto.getPlaca()));
    }

    @PostMapping("/salida")
    public ResponseEntity<Map<String, Object>> registrarSalida(@Valid @RequestBody SalidaVehiculoDTO dto) {
        return ResponseEntity.ok(movimientoService.registrarSalida(dto.getPlaca()));
    }

    @GetMapping("/ocupacion")
    public ResponseEntity<OcupacionDTO> consultarOcupacion() {
        return ResponseEntity.ok(movimientoService.consultarOcupacion());
    }

    @GetMapping("/recientes")
    public ResponseEntity<List<MovimientoVehicularDTO>> obtenerRecientes() {
        return ResponseEntity.ok(movimientoService.obtenerRecientes());
    }

    @GetMapping("/historial/{placa}")
    public ResponseEntity<List<MovimientoVehicularDTO>> historialPorPlaca(@PathVariable String placa) {
        return ResponseEntity.ok(movimientoService.historialPorPlaca(placa));
    }
}
