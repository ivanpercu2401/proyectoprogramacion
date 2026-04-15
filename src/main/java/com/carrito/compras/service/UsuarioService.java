package com.carrito.compras.service;

import com.carrito.compras.dto.UsuarioRequest;
import com.carrito.compras.dto.UsuarioResponse;

import java.util.List;

public interface UsuarioService {
    UsuarioResponse crearUsuario(UsuarioRequest request);
    List<UsuarioResponse> listarUsuarios();
    UsuarioResponse obtenerUsuarioPorId(Long idUsuario);
}
