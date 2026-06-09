package com.uptc.parking.repository;

import com.uptc.parking.entity.Portero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface PorteroRepository extends JpaRepository<Portero, Long> {
    Optional<Portero> findByCorreo(String correo);
    boolean existsByCorreo(String correo);

    @Modifying
    @Transactional
    @Query("UPDATE Portero p SET p.rol = 'PORTERO' WHERE p.rol IS NULL")
    int fixNullRoles();
}
