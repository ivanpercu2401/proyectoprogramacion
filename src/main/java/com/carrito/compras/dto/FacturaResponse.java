package com.carrito.compras.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class FacturaResponse {
    private Long idFactura;
    private Long idUsuario;
    private String nombreUsuario;
    private LocalDateTime fecha;
    private BigDecimal total;
    private String estado;
}
