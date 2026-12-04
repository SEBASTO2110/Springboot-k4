package com.k4.proyecto_springboot_k4.service.impl;

import com.k4.proyecto_springboot_k4.config.JwtService;
import com.k4.proyecto_springboot_k4.dto.response.UsuarioResponseDto;
import com.k4.proyecto_springboot_k4.model.Usuario;
import com.k4.proyecto_springboot_k4.repository.UsuarioRepository;
import com.k4.proyecto_springboot_k4.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UsuarioServiceImpl implements UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public UsuarioResponseDto registrar(String username, String password) {
        if (usuarioRepository.existsByUsername(username))
            throw new RuntimeException("El username ya esta registrado");

        Usuario usuario = new Usuario();
        usuario.setUsername(username);
        //Ciframos la contraseña antes de guardarla: "1234" -> "$2a$10$Xk3..."
        usuario.setPassword(passwordEncoder.encode(password));

        Usuario guardado = usuarioRepository.save(usuario);
        return new UsuarioResponseDto(guardado.getId(), guardado.getUsername());
    }

    @Override
    public String login(String username, String password) {
        /*
         * 1. Buscamos el usuario en la base de datos.
         * 2. Comparamos la contraseña escrita con la cifrada (matches hace el trabajo).
         * 3. Si todo está bien generamos el token.
         * El mensaje de error es el mismo en ambos casos para no darle pistas a un atacante.
         */
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Credenciales invalidas!"));

        if (!passwordEncoder.matches(password, usuario.getPassword()))
            throw new RuntimeException("Credenciales invalidas!");

        return jwtService.generateToken(usuario.getUsername());
    }
}
