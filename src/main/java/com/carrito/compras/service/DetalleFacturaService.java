package com.carrito.compras.service;

import com.carrito.compras.dto.DetalleFacturaRequest;
import com.carrito.compras.dto.DetalleFacturaResponse;

import java.util.List;

public interface DetalleFacturaService {
    DetalleFacturaResponse crearDetalleFactura(DetalleFacturaRequest request);
    List<DetalleFacturaResponse> listarDetalles();
    List<DetalleFacturaResponse> listarDetallesPorFactura(Long idFactura);
}
