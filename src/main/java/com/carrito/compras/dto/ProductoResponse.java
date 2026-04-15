package com.carrito.compras.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@Builder
public class ProductoResponse {
    private Long idProducto;
    private String nombreProducto;
    private BigDecimal precio;
    private Integer stock;
    private Boolean estado;
}
