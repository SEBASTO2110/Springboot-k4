package com.k4.proyecto_springboot_k4.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

//TAREA: usuarios guardados en base de datos para el login con JWT
@Entity
@Table
@Setter @Getter
@NoArgsConstructor @AllArgsConstructor
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String username;
    //Se guarda la contraseña CIFRADA con BCrypt, nunca la original.
    @Column(nullable = false, length = 100)
    private String password;

}
