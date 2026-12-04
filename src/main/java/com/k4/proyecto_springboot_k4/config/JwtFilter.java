package com.k4.proyecto_springboot_k4.config;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Collections;

@Component
@RequiredArgsConstructor
public class JwtFilter extends GenericFilter {
    private final JwtService jwtService;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        //haremos la conversión del request generico en un HttpServletRequest
        HttpServletRequest http=(HttpServletRequest) request;

        String header= http.getHeader("Authorization");

        /*
        * Verificar q encabezado exista y que empiece por Bearer
        * **/

        if(header !=null && header.startsWith("Bearer ")){
            //Quitamos el espacio de bearer
            String token = header.substring(7);

            //Validamos que el token sea el correcto haciendo uso del servicio
            String username=jwtService.validarToken(token);

            /**
             * Si en caso dado el username tiene datos o sea, no es nulo, solo puede significar lo sig:
             * Que la firma es valida
             * Que el token no esta vencido
             *
             */

            if(username!=null){
                /**
                 * Creamos un objeto para autenticacion
                 * Luego decimos lo sig:
                 * "El usuario ... ya se encuentra autenticado"
                 *
                 * NO es necesario pasar la contraseña ni nada de eso pq en el JWT ya figura
                 * toda la informacion de login.
                 * (Tampoco pasaremos roles, pasaremos una simple lista vacia)
                 */
                UsernamePasswordAuthenticationToken auth=
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                Collections.emptyList() //No lleva roles
                        );
                // CORRECCIÓN 1: le decimos a Spring Security que este usuario ya está autenticado.
                // Sin esta línea el token se valida pero Spring nunca se entera, y responde 403.
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }

        /**
         * NOTA:
         * Siempre se debe continuar la cadena de filtros.
         * Si NO hacen LLAMADO a chain.doFilter, la petición se bloquea.
         *
         * CORRECCIÓN 2: el chain.doFilter estaba DENTRO del if, entonces las peticiones
         * sin token (incluido /auth/login) quedaban bloqueadas y respondían vacías.
         * Debe ir AFUERA para que TODAS las peticiones continúen; Spring Security decide
         * después si las deja pasar (login libre) o las rechaza (sin token -> 403).
         */
        chain.doFilter(request, response);
    }
}
