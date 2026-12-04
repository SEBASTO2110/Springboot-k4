-- Esquema de la base de datos para proyecto-springboot-k4
-- Generado a partir de las entidades en model/ (Producto, Venta, DetalleVenta).
-- Ejecutar una vez antes de arrancar la app (ddl-auto=none no crea tablas).

CREATE DATABASE IF NOT EXISTS springboot_k4;
USE springboot_k4;

CREATE TABLE IF NOT EXISTS producto (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre        VARCHAR(50)    NOT NULL,
    marca         VARCHAR(50)    NOT NULL,
    precio_compra DECIMAL(12, 2) NOT NULL,
    precio_venta  DECIMAL(12, 2) NOT NULL,
    stock         INT            NOT NULL
);

CREATE TABLE IF NOT EXISTS venta (
    id      BIGINT AUTO_INCREMENT PRIMARY KEY,
    total   DECIMAL(12, 2) NOT NULL,
    cliente BIGINT         NOT NULL,
    vueltos DECIMAL(12, 2) NOT NULL
);

CREATE TABLE IF NOT EXISTS detalle_venta (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    cantidad    INT            NOT NULL,
    subtotal    DECIMAL(12, 2) NOT NULL,
    producto_id BIGINT         NOT NULL,
    venta_id    BIGINT         NOT NULL,
    CONSTRAINT fk_detalle_producto FOREIGN KEY (producto_id) REFERENCES producto (id),
    CONSTRAINT fk_detalle_venta    FOREIGN KEY (venta_id)    REFERENCES venta (id)
);

-- Usuarios que pueden iniciar sesión (clase 01/12: JWT).
-- La contraseña NUNCA se guarda tal cual: se guarda cifrada con BCrypt (60 caracteres).
CREATE TABLE IF NOT EXISTS usuario (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50)  NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);
