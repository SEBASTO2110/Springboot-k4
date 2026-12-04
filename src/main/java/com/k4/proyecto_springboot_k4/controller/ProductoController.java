package com.k4.proyecto_springboot_k4.controller;

import com.k4.proyecto_springboot_k4.dto.request.ActualizarNombreProductoDto;
import com.k4.proyecto_springboot_k4.dto.request.ProductoRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.ProductoResponseDto;
import com.k4.proyecto_springboot_k4.service.ProductoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
@Tag(name="Productos")
@RestController //permite gestionar las solicitudes http.
//http://localhost:8080/api/producto
@RequestMapping("/api/producto")//url o el path que redirigirá a nuestra API.
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService productoService;

    @Operation(
            summary = "Crear un nuevo producto",
            description = "Crea un producto con nombre, marca, precio de compra, precio de venta y stock"
    )

    @ApiResponses(
            value = {
                    @ApiResponse(responseCode = "201", description = "Producto creado correctamente"),
                    @ApiResponse(responseCode = "400", description = "Datos invalidos"),
                    @ApiResponse(responseCode = "500", description = "Error interno del servidor, contacta al admin")

            }
    )
    @PostMapping
    public ResponseEntity<ProductoResponseDto> crear(@Valid  @RequestBody ProductoRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(productoService.guardar(dto));
    }

    //http://localhost:8080/api/producto/1
    @PutMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> update(@Valid @RequestBody ProductoRequestDto dto, @PathVariable Long id){
        return ResponseEntity.ok().body(productoService.actualizar(dto, id));
    }

    @GetMapping
    public ResponseEntity<List<ProductoResponseDto>> listar(){
        return ResponseEntity.ok(productoService.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductoResponseDto> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(productoService.buscarId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        productoService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping("/{id}/nombre")
    public ResponseEntity<ProductoResponseDto> actualizarSoloNombre(
            @PathVariable Long id,
            @Valid @RequestBody ActualizarNombreProductoDto dto
    ){
        return ResponseEntity.ok(productoService.actualizarNombre(id, dto.nombre()));
    }

    //Filtros con @RequestParam (clase 30/11): el valor va después del signo ?
    //http://localhost:8080/api/producto/precio-compra?precio=90000
    @GetMapping("/precio-compra")
    public ResponseEntity<List<ProductoResponseDto>> filtrarPrecioCompraMayorQue(@RequestParam BigDecimal precio){
        return ResponseEntity.ok(productoService.filtrarPrecioCompraMayorQue(precio));
    }

    //http://localhost:8080/api/producto/filtro?nombre=portatil&precioVenta=50000&marca=lenovo
    @GetMapping("/filtro")
    public ResponseEntity<List<ProductoResponseDto>> filtrarNombrePrecioVentaMarca(
            @RequestParam String nombre,
            @RequestParam BigDecimal precioVenta,
            @RequestParam String marca
    ){
        return ResponseEntity.ok(productoService.filtrarNombrePrecioVentaMarca(nombre, precioVenta, marca));
    }
}