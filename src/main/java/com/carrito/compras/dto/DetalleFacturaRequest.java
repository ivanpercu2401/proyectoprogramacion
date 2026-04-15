package com.carrito.compras.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DetalleFacturaRequest {

    @NotNull(message = "El idFactura es obligatorio")
    private Long idFactura;

    @NotNull(message = "El idProducto es obligatorio")
    private Long idProducto;

    @NotNull(message = "La cantidad es obligatoria")
    @Min(value = 1, message = "La cantidad debe ser mayor que 0")
    private Integer cantidad;
}
