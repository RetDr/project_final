package com.uptc.parking.dto;

import com.uptc.parking.entity.TipoVehiculo;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VehiculoResponseDTO {
    private Long id;
    private String placa;
    private String marca;
    private String modelo;
    private String color;
    private TipoVehiculo tipo;
    private Boolean esInvitado;
    private UsuarioResponseDTO propietario;
}
