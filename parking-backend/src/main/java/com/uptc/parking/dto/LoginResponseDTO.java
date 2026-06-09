package com.uptc.parking.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class LoginResponseDTO {
    private String token;
    private String nombre;
    private String correo;
    private String rol;
}
