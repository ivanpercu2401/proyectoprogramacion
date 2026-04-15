package com.carrito.compras.repository;

import com.carrito.compras.entity.DetalleFactura;
import com.carrito.compras.entity.Factura;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DetalleFacturaRepository extends JpaRepository<DetalleFactura, Long> {
    List<DetalleFactura> findByFactura(Factura factura);
}
