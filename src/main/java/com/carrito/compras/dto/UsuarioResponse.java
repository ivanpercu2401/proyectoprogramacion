package com.carrito.compras.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UsuarioResponse {
    private Long idUsuario;
    private String nombre;
    private String correo;
    private Boolean estado;
}
