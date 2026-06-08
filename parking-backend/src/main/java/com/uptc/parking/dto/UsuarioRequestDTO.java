package com.uptc.parking.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UsuarioRequestDTO {

    @NotBlank
    private String codigoInstitucional;

    @NotBlank
    private String nombreCompleto;

    @NotBlank
    private String documento;

    @NotBlank @Email
    private String correoInstitucional;

    private String telefono;
}
