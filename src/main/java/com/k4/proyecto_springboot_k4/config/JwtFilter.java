package com.k4.proyecto_springboot_k4.config;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {
    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest http, HttpServletResponse response, FilterChain chain)
            throws ServletException, IOException {

        String header = http.getHeader("Authorization");

        /*
         * Verificar que el encabezado exista y que empiece por Bearer
         */
        if (header != null && header.startsWith("Bearer ")) {
            //Quitamos el prefijo "Bearer "
            String token = header.substring(7);

            //Validamos el token (firma y expiración). Si algo falla devuelve null.
            String username = jwtService.validarToken(token);

            if (username != null) {
                /*
                 * Creamos el objeto de autenticación y lo registramos en el contexto de seguridad:
                 * "El usuario ... ya se encuentra autenticado".
                 * No lleva contraseña ni roles (lista vacía).
                 */
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                Collections.emptyList()
                        );
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        /*
         * NOTA:
         * Siempre se debe continuar la cadena de filtros (con o sin token).
         * Si NO se llama a chain.doFilter, la petición se bloquea (por ejemplo /auth/login).
         * Spring Security decide luego si la ruta exige autenticación.
         */
        chain.doFilter(http, response);
    }
}
