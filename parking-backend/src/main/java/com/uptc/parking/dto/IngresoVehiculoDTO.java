package com.uptc.parking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class IngresoVehiculoDTO {

    @NotBlank(message = "La placa es obligatoria.")
    @Size(min = 4, max = 10, message = "La placa debe tener entre 4 y 10 caracteres.")
    @Pattern(regexp = "^[A-Za-z0-9-]+$", message = "La placa solo puede contener letras, números y guiones.")
    private String placa;
}
