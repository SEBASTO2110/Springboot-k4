package com.k4.proyecto_springboot_k4.controller;

import com.k4.proyecto_springboot_k4.dto.request.DetalleVentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.DetalleVentaResponseDto;
import com.k4.proyecto_springboot_k4.service.DetalleVentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Detalles de venta")
@RestController //permite gestionar las solicitudes http.
//http://localhost:8080/api/detalle
@RequestMapping("/api/detalle")//url o el path que redirigirá a nuestra API.
@RequiredArgsConstructor
public class DetalleVentaController {
    //Solo se inyecta el servicio: el repositorio y el mapper los usa el servicio, no el controlador.
    private final DetalleVentaService detalleVentaService;

    @PostMapping
    public ResponseEntity<DetalleVentaResponseDto> crear(@Valid @RequestBody DetalleVentaRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(detalleVentaService.guardar(dto));
    }

    //http://localhost:8080/api/detalle/1
    @PutMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDto> update(@Valid @RequestBody DetalleVentaRequestDto dto, @PathVariable Long id){
        return ResponseEntity.ok().body(detalleVentaService.actualizar(dto, id));
    }

    @GetMapping
    public ResponseEntity<List<DetalleVentaResponseDto>> listar(){
        return ResponseEntity.ok(detalleVentaService.listar());
    }

    //http://localhost:8080/api/detalle/1
    @GetMapping("/{id}")
    public ResponseEntity<DetalleVentaResponseDto> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(detalleVentaService.buscarId(id));
    }

    //http://localhost:8080/api/detalle/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        detalleVentaService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
