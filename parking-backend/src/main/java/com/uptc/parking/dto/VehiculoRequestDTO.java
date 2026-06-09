package com.uptc.parking.dto;

import com.uptc.parking.entity.TipoVehiculo;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VehiculoRequestDTO {

    @NotBlank(message = "La placa es obligatoria.")
    @Size(min = 4, max = 10, message = "La placa debe tener entre 4 y 10 caracteres.")
    @Pattern(regexp = "^[A-Za-z0-9-]+$", message = "La placa solo puede contener letras, números y guiones.")
    private String placa;

    @Size(max = 50, message = "La marca no puede exceder 50 caracteres.")
    private String marca;

    @Size(max = 50, message = "El modelo no puede exceder 50 caracteres.")
    private String modelo;

    @Size(max = 30, message = "El color no puede exceder 30 caracteres.")
    @Pattern(regexp = "^[A-Za-zÁÉÍÓÚáéíóúÑñ ]*$", message = "El color solo puede contener letras y espacios.")
    private String color;

    @NotNull(message = "El tipo de vehículo es obligatorio.")
    private TipoVehiculo tipo;

    private Long usuarioId;
}
