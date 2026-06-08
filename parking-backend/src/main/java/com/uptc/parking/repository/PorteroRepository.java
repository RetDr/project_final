package com.uptc.parking.repository;

import com.uptc.parking.entity.Portero;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PorteroRepository extends JpaRepository<Portero, Long> {
    Optional<Portero> findByCorreo(String correo);
    boolean existsByCorreo(String correo);
}
