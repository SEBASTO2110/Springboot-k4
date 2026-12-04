package com.k4.proyecto_springboot_k4.auth;

import com.k4.proyecto_springboot_k4.dto.response.UsuarioResponseDto;
import com.k4.proyecto_springboot_k4.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    //TAREA: ya no validamos admin/1234 fijo, ahora el servicio consulta la tabla usuario.
    private final UsuarioService usuarioService;

    //http://localhost:8080/auth/registro
    //Body: { "username": "admin", "password": "1234" }
    @PostMapping("/registro")
    public ResponseEntity<UsuarioResponseDto> registrar(@RequestBody LoginRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(usuarioService.registrar(request.username(), request.password()));
    }

    //http://localhost:8080/auth/login
    //Body: { "username": "admin", "password": "1234" }
    //Respuesta: { "token": "eyJhbGciOi..." }
    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request){
        String token = usuarioService.login(request.username(), request.password());
        return Map.of("token", token);
    }
}
