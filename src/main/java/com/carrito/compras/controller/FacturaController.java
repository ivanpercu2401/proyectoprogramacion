package com.carrito.compras.controller;

import com.carrito.compras.dto.FacturaRequest;
import com.carrito.compras.dto.FacturaResponse;
import com.carrito.compras.service.FacturaService;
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
@RequestMapping("/api/facturas")
@RequiredArgsConstructor
public class FacturaController {

    private final FacturaService facturaService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public FacturaResponse crearFactura(@Valid @RequestBody FacturaRequest request) {
        return facturaService.crearFactura(request);
    }

    @GetMapping
    public List<FacturaResponse> listarFacturas() {
        return facturaService.listarFacturas();
    }

    @GetMapping("/{id}")
    public FacturaResponse obtenerFacturaPorId(@PathVariable("id") Long id) {
        return facturaService.obtenerFacturaPorId(id);
    }
}
