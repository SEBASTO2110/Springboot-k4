package com.k4.proyecto_springboot_k4.service;

import com.k4.proyecto_springboot_k4.dto.response.UsuarioResponseDto;

public interface UsuarioService {

    UsuarioResponseDto registrar(String username, String password);

    //Valida usuario y contraseña contra la base de datos y retorna el token
    String login(String username, String password);
}
