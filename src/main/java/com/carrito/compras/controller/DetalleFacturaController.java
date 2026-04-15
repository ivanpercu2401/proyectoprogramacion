package com.carrito.compras.controller;

import com.carrito.compras.dto.DetalleFacturaRequest;
import com.carrito.compras.dto.DetalleFacturaResponse;
import com.carrito.compras.service.DetalleFacturaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/detalles")
@RequiredArgsConstructor
public class DetalleFacturaController {

    private final DetalleFacturaService detalleFacturaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DetalleFacturaResponse crearDetalleFactura(@Valid @RequestBody DetalleFacturaRequest request) {
        return detalleFacturaService.crearDetalleFactura(request);
    }

    @GetMapping
    public List<DetalleFacturaResponse> listarDetalles() {
        return detalleFacturaService.listarDetalles();
    }

    @GetMapping("/factura/{idFactura}")
    public List<DetalleFacturaResponse> listarDetallesPorFactura(@PathVariable Long idFactura) {
        return detalleFacturaService.listarDetallesPorFactura(idFactura);
    }
}
