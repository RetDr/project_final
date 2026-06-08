package com.uptc.parking.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OcupacionDTO {
    private int capacidadTotal;
    private int espaciosOcupados;
    private int espaciosDisponibles;
}
