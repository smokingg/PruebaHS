package com.sales.api.controller;

import com.sales.api.dto.ClienteTopDTO;
import com.sales.api.dto.VentasPorRegionDTO;
import com.sales.api.model.Venta;
import com.sales.api.service.VentasService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/ventas")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5500", allowCredentials = "false")
public class VentasController {
    
    private final VentasService ventasService;
    
    @GetMapping("/por-region")
    public ResponseEntity<List<VentasPorRegionDTO>> obtenerVentasPorRegion() {
        log.info("GET /api/ventas/por-region - Consultando ventas por región");
        List<VentasPorRegionDTO> resultado = ventasService.obtenerVentasPorRegion();
        return ResponseEntity.ok(resultado);
    }
    
    @GetMapping("/filtrar")
    public ResponseEntity<List<Venta>> filtrarVentasPorFechas(
            @RequestParam(required = false) 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) 
            LocalDate fechaInicio,
            
            @RequestParam(required = false) 
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) 
            LocalDate fechaFin) {
        
        log.info("GET /api/ventas/filtrar - Filtrando desde {} hasta {}", fechaInicio, fechaFin);
        List<Venta> resultado = ventasService.filtrarVentasPorFechas(fechaInicio, fechaFin);
        return ResponseEntity.ok(resultado);
    }
    
    @GetMapping("/cliente-top")
    public ResponseEntity<ClienteTopDTO> obtenerClienteTop() {
        log.info("GET /api/ventas/cliente-top - Consultando cliente con mayor monto");
        ClienteTopDTO resultado = ventasService.obtenerClienteTop();
        return ResponseEntity.ok(resultado);
    }
    
    @GetMapping
    public ResponseEntity<List<Venta>> obtenerTodasLasVentas() {
        log.info("GET /api/ventas - Consultando todas las ventas");
        List<Venta> resultado = ventasService.obtenerTodasLasVentas();
        return ResponseEntity.ok(resultado);
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Sales API is running! ✓");
    }
}