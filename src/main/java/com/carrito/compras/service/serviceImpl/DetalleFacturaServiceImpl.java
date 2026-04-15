package com.carrito.compras.service.serviceImpl;

import com.carrito.compras.dto.DetalleFacturaRequest;
import com.carrito.compras.dto.DetalleFacturaResponse;
import com.carrito.compras.entity.DetalleFactura;
import com.carrito.compras.entity.Factura;
import com.carrito.compras.entity.Producto;
import com.carrito.compras.exception.BadRequestException;
import com.carrito.compras.exception.ResourceNotFoundException;
import com.carrito.compras.repository.DetalleFacturaRepository;
import com.carrito.compras.repository.FacturaRepository;
import com.carrito.compras.repository.ProductoRepository;
import com.carrito.compras.service.DetalleFacturaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DetalleFacturaServiceImpl implements DetalleFacturaService {

    private final DetalleFacturaRepository detalleFacturaRepository;
    private final FacturaRepository facturaRepository;
    private final ProductoRepository productoRepository;

    @Override
    @Transactional
    public DetalleFacturaResponse crearDetalleFactura(DetalleFacturaRequest request) {
        Factura factura = facturaRepository.findById(request.getIdFactura())
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con id: " + request.getIdFactura()));

        Producto producto = productoRepository.findById(request.getIdProducto())
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + request.getIdProducto()));

        if (request.getCantidad() <= 0) {
            throw new BadRequestException("La cantidad debe ser mayor que 0");
        }

        if (producto.getStock() < request.getCantidad()) {
            throw new BadRequestException("Stock insuficiente para el producto: " + producto.getNombreProducto());
        }

        BigDecimal precioUnitario = producto.getPrecio();
        BigDecimal subtotal = precioUnitario.multiply(BigDecimal.valueOf(request.getCantidad()));

        DetalleFactura detalle = DetalleFactura.builder()
                .factura(factura)
                .producto(producto)
                .cantidad(request.getCantidad())
                .precioUnitario(precioUnitario)
                .subtotal(subtotal)
                .build();

        producto.setStock(producto.getStock() - request.getCantidad());
        productoRepository.save(producto);

        DetalleFactura detalleGuardado = detalleFacturaRepository.save(detalle);

        BigDecimal nuevoTotal = detalleFacturaRepository.findByFactura(factura).stream()
                .map(DetalleFactura::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        factura.setTotal(nuevoTotal);
        facturaRepository.save(factura);

        return toResponse(detalleGuardado);
    }

    @Override
    public List<DetalleFacturaResponse> listarDetalles() {
        return detalleFacturaRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public List<DetalleFacturaResponse> listarDetallesPorFactura(Long idFactura) {
        Factura factura = facturaRepository.findById(idFactura)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con id: " + idFactura));
        return detalleFacturaRepository.findByFactura(factura).stream().map(this::toResponse).toList();
    }

    private DetalleFacturaResponse toResponse(DetalleFactura detalle) {
        return DetalleFacturaResponse.builder()
                .idDetalle(detalle.getIdDetalle())
                .idFactura(detalle.getFactura().getIdFactura())
                .idProducto(detalle.getProducto().getIdProducto())
                .nombreProducto(detalle.getProducto().getNombreProducto())
                .cantidad(detalle.getCantidad())
                .precioUnitario(detalle.getPrecioUnitario())
                .subtotal(detalle.getSubtotal())
                .build();
    }
}
