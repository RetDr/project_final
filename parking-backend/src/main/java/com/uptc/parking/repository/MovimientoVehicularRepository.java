package com.uptc.parking.repository;

import com.uptc.parking.entity.EstadoMovimiento;
import com.uptc.parking.entity.MovimientoVehicular;
import com.uptc.parking.entity.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MovimientoVehicularRepository extends JpaRepository<MovimientoVehicular, Long> {
    Optional<MovimientoVehicular> findTopByVehiculoAndEstadoOrderByFechaHoraIngresoDesc(
            Vehiculo vehiculo, EstadoMovimiento estado);
    long countByEstado(EstadoMovimiento estado);
    List<MovimientoVehicular> findTop20ByOrderByFechaHoraIngresoDesc();
    List<MovimientoVehicular> findByVehiculoOrderByFechaHoraIngresoDesc(Vehiculo vehiculo);
}
