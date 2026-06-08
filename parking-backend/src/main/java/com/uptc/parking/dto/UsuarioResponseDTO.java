package com.uptc.parking.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UsuarioResponseDTO {
    private Long id;
    private String codigoInstitucional;
    private String nombreCompleto;
    private String documento;
    private String correoInstitucional;
    private String telefono;
}
