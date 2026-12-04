package com.k4.proyecto_springboot_k4.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record DetalleVentaRequestDto(
        @NotNull(message = "La cantidad no puede ser nula")
        @Positive(message = "La cantidad debe ser positiva")
        Integer cantidad,

        @NotNull(message = "El subtotal no puede ser nulo")
        @Positive(message = "El subtotal de compra debe ser positivo")
        BigDecimal subtotal,

        @NotNull(message = "El id del producto no puede ser nulo")
        @Positive(message = "El id del producto debe ser positivo")
        Long productoId,

        @NotNull(message = "El id de la venta no puede ser nulo")
        @Positive(message = "El id de la venta debe ser positivo")
        Long ventaId
) {
}