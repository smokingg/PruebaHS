package com.sales.api.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClienteTopDTO {
    
    private String cliente;
    private Double montoTotal;
    private Integer cantidadCompras;
}