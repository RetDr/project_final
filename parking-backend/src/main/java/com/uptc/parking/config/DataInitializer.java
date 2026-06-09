package com.uptc.parking.config;

import com.uptc.parking.entity.Portero;
import com.uptc.parking.repository.PorteroRepository;
import com.uptc.parking.service.PorteroService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements ApplicationRunner {

    private final PorteroService porteroService;
    private final PorteroRepository porteroRepository;

    @Override
    public void run(ApplicationArguments args) {
        int actualizados = porteroRepository.fixNullRoles();
        if (actualizados > 0) {
            log.info("Se actualizaron {} portero(s) con rol PORTERO.", actualizados);
        }

        try {
            porteroService.crearPortero("Administrador", "admin@uptc.edu.co", "admin123", "ADMIN");
            log.info("Admin creado: admin@uptc.edu.co / admin123");
        } catch (Exception e) {
            log.info("El admin ya existe, omitiendo.");
        }
        try {
            porteroService.crearPortero("Portero", "portero@uptc.edu.co", "portero123", "PORTERO");
            log.info("Portero creado: portero@uptc.edu.co / portero123");
        } catch (Exception e) {
            log.info("El portero ya existe, omitiendo.");
        }
    }
}
