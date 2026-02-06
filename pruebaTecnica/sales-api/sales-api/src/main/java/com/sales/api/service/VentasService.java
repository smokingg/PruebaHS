package com.sales.api.service;

import com.sales.api.dto.ClienteTopDTO;
import com.sales.api.dto.VentasPorRegionDTO;
import com.sales.api.exception.BusinessException;
import com.sales.api.model.Venta;
import javax.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;


@Slf4j
@Service
public class VentasService {
    
    private final List<Venta> ventasDataLake = new ArrayList<>();
    
    @PostConstruct
    public void init() {
        ventasDataLake.add(new Venta("Empresa A", 150000.0, LocalDate.of(2025, 1, 10), "Metropolitana"));
        ventasDataLake.add(new Venta("Empresa B", 230000.0, LocalDate.of(2025, 1, 12), "Valparaíso"));
        ventasDataLake.add(new Venta("Empresa C", 99000.0, LocalDate.of(2025, 1, 15), "Metropolitana"));
        ventasDataLake.add(new Venta("Empresa A", 180000.0, LocalDate.of(2025, 2, 2), "Biobío"));
        ventasDataLake.add(new Venta("Empresa D", 450000.0, LocalDate.of(2025, 2, 10), "Metropolitana"));
        
        log.info("Data Lake inicializado con {} ventas", ventasDataLake.size());
    }
    
    public List<VentasPorRegionDTO> obtenerVentasPorRegion() {
        log.debug("Obteniendo ventas por región");
        
        Map<String, List<Venta>> ventasPorRegion = ventasDataLake.stream()
                .collect(Collectors.groupingBy(Venta::getRegion));
        
        return ventasPorRegion.entrySet().stream()
                .map(entry -> {
                    String region = entry.getKey();
                    List<Venta> ventas = entry.getValue();
                    Double total = ventas.stream()
                            .mapToDouble(Venta::getMonto)
                            .sum();
                    
                    return new VentasPorRegionDTO(region, total, ventas.size());
                })
                .sorted(Comparator.comparing(VentasPorRegionDTO::getTotalVentas).reversed())
                .collect(Collectors.toList());
    }
    
    public List<Venta> filtrarVentasPorFechas(LocalDate fechaInicio, LocalDate fechaFin) {
        log.debug("Filtrando ventas desde {} hasta {}", fechaInicio, fechaFin);
        
        if (fechaInicio != null && fechaFin != null && fechaInicio.isAfter(fechaFin)) {
            throw new BusinessException("La fecha de inicio no puede ser posterior a la fecha de fin");
        }
        
        return ventasDataLake.stream()
                .filter(venta -> {
                    boolean cumpleFechaInicio = fechaInicio == null || 
                            !venta.getFecha().isBefore(fechaInicio);
                    boolean cumpleFechaFin = fechaFin == null || 
                            !venta.getFecha().isAfter(fechaFin);
                    return cumpleFechaInicio && cumpleFechaFin;
                })
                .sorted(Comparator.comparing(Venta::getFecha))
                .collect(Collectors.toList());
    }
    
    public ClienteTopDTO obtenerClienteTop() {
        log.debug("Obteniendo cliente con mayor monto acumulado");
        
        if (ventasDataLake.isEmpty()) {
            throw new BusinessException("No hay datos de ventas disponibles");
        }
        
        Map<String, List<Venta>> ventasPorCliente = ventasDataLake.stream()
                .collect(Collectors.groupingBy(Venta::getCliente));
        
        return ventasPorCliente.entrySet().stream()
                .map(entry -> {
                    String cliente = entry.getKey();
                    List<Venta> ventas = entry.getValue();
                    Double montoTotal = ventas.stream()
                            .mapToDouble(Venta::getMonto)
                            .sum();
                    
                    return new ClienteTopDTO(cliente, montoTotal, ventas.size());
                })
                .max(Comparator.comparing(ClienteTopDTO::getMontoTotal))
                .orElseThrow(() -> new BusinessException("No se pudo determinar el cliente top"));
    }
    
    public List<Venta> obtenerTodasLasVentas() {
        log.debug("Obteniendo todas las ventas");
        return new ArrayList<>(ventasDataLake);
    }
}