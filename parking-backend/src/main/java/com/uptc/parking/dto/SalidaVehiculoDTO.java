package com.uptc.parking.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SalidaVehiculoDTO {

    @NotBlank
    private String placa;
}
