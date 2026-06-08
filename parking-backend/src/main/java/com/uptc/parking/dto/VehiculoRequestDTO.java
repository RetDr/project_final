package com.uptc.parking.dto;

import com.uptc.parking.entity.TipoVehiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VehiculoRequestDTO {

    @NotBlank
    private String placa;

    private String marca;
    private String modelo;
    private String color;

    @NotNull
    private TipoVehiculo tipo;

    private Long usuarioId;
}
