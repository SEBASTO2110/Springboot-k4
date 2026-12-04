package com.k4.proyecto_springboot_k4.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

/*
 * CORRECCIÓN:
 * - Se quitó el campo id con @Id y @GeneratedValue: esas anotaciones son de JPA (entidades),
 *   no de un DTO. El id lo genera la base de datos (POST) o llega por la URL (PUT).
 * - @NotEmpty solo sirve para textos y listas; en un BigDecimal lanza error al validar.
 *   Para números se usa @NotNull.
 */
public record VentaRequestDto(
        @NotNull(message = "El total no puede ser nulo")
        @Positive(message = "El total debe ser positivo")
        BigDecimal total,
        @NotNull(message = "Los vueltos no pueden ser nulos")
        @PositiveOrZero(message = "El valor de los vueltos debe ser positivo o cero")
        BigDecimal vueltos,
        @NotNull(message = "El cliente no puede ser nulo")
        @Positive(message = "El id del cliente debe ser positivo")
        Long cliente) {

}
