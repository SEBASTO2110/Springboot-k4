package com.k4.proyecto_springboot_k4.repository;

import com.k4.proyecto_springboot_k4.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    //SELECT * FROM usuario WHERE username = ?
    Optional<Usuario> findByUsername(String username);

    boolean existsByUsername(String username);
}
