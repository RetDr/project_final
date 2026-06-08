package com.uptc.parking.repository;

import com.uptc.parking.entity.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {
    Optional<Vehiculo> findByPlacaIgnoreCase(String placa);
    boolean existsByPlacaIgnoreCase(String placa);
}
