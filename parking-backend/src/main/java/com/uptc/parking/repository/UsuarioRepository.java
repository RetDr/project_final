package com.uptc.parking.repository;

import com.uptc.parking.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByCodigoInstitucional(String codigo);
    Optional<Usuario> findByDocumento(String documento);
    boolean existsByCodigoInstitucional(String codigo);
    boolean existsByDocumento(String documento);
    boolean existsByCorreoInstitucional(String correo);
}
