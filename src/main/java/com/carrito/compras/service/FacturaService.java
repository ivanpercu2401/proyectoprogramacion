package com.carrito.compras.service;

import com.carrito.compras.dto.FacturaRequest;
import com.carrito.compras.dto.FacturaResponse;

import java.util.List;

public interface FacturaService {
    FacturaResponse crearFactura(FacturaRequest request);
    List<FacturaResponse> listarFacturas();
    FacturaResponse obtenerFacturaPorId(Long idFactura);
}
