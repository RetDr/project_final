package com.uptc.parking.service;

import com.uptc.parking.dto.LoginRequestDTO;
import com.uptc.parking.dto.LoginResponseDTO;
import com.uptc.parking.entity.Portero;
import com.uptc.parking.exception.BusinessException;
import com.uptc.parking.repository.PorteroRepository;
import com.uptc.parking.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final PorteroRepository porteroRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public LoginResponseDTO login(LoginRequestDTO dto) {
        Portero portero = porteroRepository.findByCorreo(dto.getCorreo())
                .orElseThrow(() -> new BusinessException("Credenciales inválidas."));

        if (!portero.getActivo())
            throw new BusinessException("La cuenta está desactivada.");

        if (!passwordEncoder.matches(dto.getPassword(), portero.getPassword()))
            throw new BusinessException("Credenciales inválidas.");

        String token = jwtUtil.generateToken(portero.getCorreo(), portero.getNombre());

        return LoginResponseDTO.builder()
                .token(token)
                .nombre(portero.getNombre())
                .correo(portero.getCorreo())
                .build();
    }
}
