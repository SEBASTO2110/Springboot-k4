package com.k4.proyecto_springboot_k4.dto.response;

//La contraseña nunca se devuelve al cliente, ni siquiera cifrada.
public record UsuarioResponseDto(Long id, String username) {
}
