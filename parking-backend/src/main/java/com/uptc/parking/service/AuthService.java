package com.uptc.parking.service;

import com.uptc.parking.dto.LoginRequestDTO;
import com.uptc.parking.dto.LoginResponseDTO;
import com.uptc.parking.entity.Portero;
import com.uptc.parking.exception.AccountDisabledException;
import com.uptc.parking.exception.InvalidCredentialsException;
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
                .orElseThrow(InvalidCredentialsException::new);

        if (!portero.getActivo())
            throw new AccountDisabledException();

        if (!passwordEncoder.matches(dto.getPassword(), portero.getPassword()))
            throw new InvalidCredentialsException();

        String token = jwtUtil.generateToken(portero.getCorreo(), portero.getNombre(), portero.getRol());

        return LoginResponseDTO.builder()
                .token(token)
                .nombre(portero.getNombre())
                .correo(portero.getCorreo())
                .rol(portero.getRol())
                .build();
    }
}
