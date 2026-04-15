package com.carrito.compras.service;

import com.carrito.compras.dto.ProductoRequest;
import com.carrito.compras.dto.ProductoResponse;

import java.util.List;

public interface ProductoService {
    ProductoResponse crearProducto(ProductoRequest request);
    List<ProductoResponse> listarProductos();
    ProductoResponse obtenerProductoPorId(Long idProducto);
}
