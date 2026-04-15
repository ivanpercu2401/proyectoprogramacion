package com.carrito.compras.service.serviceImpl;

import com.carrito.compras.dto.UsuarioRequest;
import com.carrito.compras.dto.UsuarioResponse;
import com.carrito.compras.entity.Usuario;
import com.carrito.compras.exception.BadRequestException;
import com.carrito.compras.exception.ResourceNotFoundException;
import com.carrito.compras.repository.UsuarioRepository;
import com.carrito.compras.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Override
    public UsuarioResponse crearUsuario(UsuarioRequest request) {
        usuarioRepository.findByCorreo(request.getCorreo()).ifPresent(u -> {
            throw new BadRequestException("Ya existe un usuario con el correo: " + request.getCorreo());
        });

        Usuario usuario = Usuario.builder()
                .nombre(request.getNombre())
                .correo(request.getCorreo())
                .password(request.getPassword())
                .estado(request.getEstado())
                .build();

        return toResponse(usuarioRepository.save(usuario));
    }

    @Override
    public List<UsuarioResponse> listarUsuarios() {
        return usuarioRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public UsuarioResponse obtenerUsuarioPorId(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + idUsuario));
        return toResponse(usuario);
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        return UsuarioResponse.builder()
                .idUsuario(usuario.getIdUsuario())
                .nombre(usuario.getNombre())
                .correo(usuario.getCorreo())
                .estado(usuario.getEstado())
                .build();
    }
}
