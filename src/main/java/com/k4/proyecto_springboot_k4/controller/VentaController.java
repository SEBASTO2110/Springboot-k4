package com.k4.proyecto_springboot_k4.controller;

import com.k4.proyecto_springboot_k4.dto.request.VentaRequestDto;
import com.k4.proyecto_springboot_k4.dto.response.VentaResponseDto;
import com.k4.proyecto_springboot_k4.service.VentaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController //permite gestionar las solicitudes http.
//http://localhost:8080/api/venta
@RequestMapping("/api/venta")//url o el path que redirigirá a nuestra API.
@RequiredArgsConstructor
public class VentaController {
    private final VentaService ventaService;

    @PostMapping
    public ResponseEntity<VentaResponseDto> crear(@Valid @RequestBody VentaRequestDto dto){
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.guardar(dto));
    }

    @GetMapping
    public ResponseEntity<List<VentaResponseDto>> listar(){
        return ResponseEntity.ok(ventaService.listar());
    }

    //http://localhost:8080/api/venta/1
    @GetMapping("/{id}")
    public ResponseEntity<VentaResponseDto> buscarId(@PathVariable Long id){
        return ResponseEntity.ok(ventaService.buscarId(id));
    }

    //http://localhost:8080/api/venta/1
    @PutMapping("/{id}")
    public ResponseEntity<VentaResponseDto> update(@Valid @RequestBody VentaRequestDto dto, @PathVariable Long id){
        return ResponseEntity.ok().body(ventaService.actualizar(dto, id));
    }

    //http://localhost:8080/api/venta/1
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        ventaService.eliminar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    //http://localhost:8080/api/venta/filtro?cliente=98&total=50000
    @GetMapping("/filtro")
    public ResponseEntity<List<VentaResponseDto>> filtrarClienteTotalMayorQue(
            @RequestParam Long cliente,
            @RequestParam BigDecimal total
    ){
        return ResponseEntity.ok(ventaService.filtrarClienteTotalMayorQue(cliente, total));
    }
}