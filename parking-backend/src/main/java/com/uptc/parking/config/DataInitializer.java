package com.uptc.parking.config;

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

    @Override
    public void run(ApplicationArguments args) {
        try {
            porteroService.crearPortero("Admin Portero", "admin@uptc.edu.co", "admin123");
            log.info("Portero inicial creado: admin@uptc.edu.co / admin123");
        } catch (Exception e) {
            log.info("El portero inicial ya existe, omitiendo.");
        }
    }
}
