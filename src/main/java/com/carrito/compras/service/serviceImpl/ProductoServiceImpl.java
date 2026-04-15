package com.carrito.compras.service.serviceImpl;

import com.carrito.compras.dto.ProductoRequest;
import com.carrito.compras.dto.ProductoResponse;
import com.carrito.compras.entity.Producto;
import com.carrito.compras.exception.BadRequestException;
import com.carrito.compras.exception.ResourceNotFoundException;
import com.carrito.compras.repository.ProductoRepository;
import com.carrito.compras.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository productoRepository;

    @Override
    public ProductoResponse crearProducto(ProductoRequest request) {
        if (request.getPrecio().compareTo(BigDecimal.ZERO) < 0) {
            throw new BadRequestException("El precio no puede ser negativo");
        }
        if (request.getStock() < 0) {
            throw new BadRequestException("El stock no puede ser negativo");
        }

        Producto producto = Producto.builder()
                .nombreProducto(request.getNombreProducto())
                .precio(request.getPrecio())
                .stock(request.getStock())
                .estado(request.getEstado())
                .build();

        return toResponse(productoRepository.save(producto));
    }

    @Override
    public List<ProductoResponse> listarProductos() {
        return productoRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public ProductoResponse obtenerProductoPorId(Long idProducto) {
        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + idProducto));
        return toResponse(producto);
    }

    private ProductoResponse toResponse(Producto producto) {
        return ProductoResponse.builder()
                .idProducto(producto.getIdProducto())
                .nombreProducto(producto.getNombreProducto())
                .precio(producto.getPrecio())
                .stock(producto.getStock())
                .estado(producto.getEstado())
                .build();
    }
}
