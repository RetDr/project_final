package com.uptc.parking.security;

import com.uptc.parking.entity.Portero;
import com.uptc.parking.repository.PorteroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final PorteroRepository porteroRepository;

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {
        Portero portero = porteroRepository.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException("Portero no encontrado: " + correo));
        String rol = portero.getRol() != null ? portero.getRol() : "PORTERO";
        return User.builder()
                .username(portero.getCorreo())
                .password(portero.getPassword())
                .roles(rol)
                .build();
    }
}
