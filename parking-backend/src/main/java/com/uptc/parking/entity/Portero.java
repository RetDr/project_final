package com.uptc.parking.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "porteros")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Portero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(unique = true, nullable = false)
    private String correo;

    @Column(nullable = false)
    private String password;

    @Builder.Default
    private Boolean activo = true;

    @Builder.Default
    private String rol = "PORTERO";

    @OneToMany(mappedBy = "portero", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<MovimientoVehicular> movimientos = new ArrayList<>();
}
