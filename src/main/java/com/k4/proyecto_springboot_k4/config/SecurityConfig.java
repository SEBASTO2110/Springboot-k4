package com.k4.proyecto_springboot_k4.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
@RequiredArgsConstructor
@EnableMethodSecurity
public class SecurityConfig {
    private final JwtFilter jwtFilter;

    //Origenes permitidos (application.properties -> app.cors.allowed-origins). "*" = cualquier navegador/origen
    @Value("${app.cors.allowed-origins}")
    private List<String> allowedOrigins;

    @Bean
    public CorsConfigurationSource corsConfigurationSource(){
        CorsConfiguration config=new CorsConfiguration();
        //setAllowedOriginPatterns acepta "*" aun con allowCredentials(true)
        config.setAllowedOriginPatterns(allowedOrigins);
        //PATCH agregado: sin él, cambiar solo el nombre del producto desde el frontend era bloqueado por CORS
        config.setAllowedMethods(List.of("GET", "PUT", "DELETE", "POST", "PATCH", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source=new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    //TAREA: cifra las contraseñas con BCrypt antes de guardarlas y las compara en el login.
    //BCrypt es de un solo sentido: no se puede "descifrar", solo comparar.
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
        return http
                .cors(cors->cors.configurationSource(corsConfigurationSource()))
                //Desactivamos el CSRF porque la API rest va a trabajar no con sesiones ni formularios sino con JWT
                .csrf(csrf-> csrf.disable())
                //Le decimos aa spring que no quiero sesiones.
                //cada request debe venir de forma autencitcada usando el propio Json web token o JWT
                .sessionManagement(
                        session->
                                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                //Si todas los endpoints se enccuentran protegidos entonces con cual me logeo?
                //aqui vamos a desproteger o configurar para que me permita entrar a ciertas api sin necesidad de auth
                .authorizeHttpRequests(auth->
                        //TAREA: /auth/registro también es libre para poder crear usuarios
                        auth.requestMatchers("/auth/login", "/auth/registro").permitAll()
                                //Permitir a swagger
                                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                                //Cors...
                                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                                .anyRequest().authenticated())
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }
}
