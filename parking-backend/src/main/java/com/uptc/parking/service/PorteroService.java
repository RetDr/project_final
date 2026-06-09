package com.uptc.parking.service;

import com.uptc.parking.entity.Portero;
import com.uptc.parking.exception.DuplicateResourceException;
import com.uptc.parking.repository.PorteroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PorteroService {

    private final PorteroRepository porteroRepository;
    private final PasswordEncoder passwordEncoder;

    public Portero crearPortero(String nombre, String correo, String password, String rol) {
        if (porteroRepository.existsByCorreo(correo))
            throw new DuplicateResourceException("correo de portero", correo);

        Portero portero = Portero.builder()
                .nombre(nombre)
                .correo(correo)
                .password(passwordEncoder.encode(password))
                .activo(true)
                .rol(rol)
                .build();

        return porteroRepository.save(portero);
    }
}
