package com.carrito.compras.service.serviceImpl;

import com.carrito.compras.dto.FacturaRequest;
import com.carrito.compras.dto.FacturaResponse;
import com.carrito.compras.entity.Factura;
import com.carrito.compras.entity.Usuario;
import com.carrito.compras.exception.ResourceNotFoundException;
import com.carrito.compras.repository.FacturaRepository;
import com.carrito.compras.repository.UsuarioRepository;
import com.carrito.compras.service.FacturaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FacturaServiceImpl implements FacturaService {

    private final FacturaRepository facturaRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    public FacturaResponse crearFactura(FacturaRequest request) {
        Usuario usuario = usuarioRepository.findById(request.getIdUsuario())
                .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado con id: " + request.getIdUsuario()));

        Factura factura = Factura.builder()
                .usuario(usuario)
                .fecha(LocalDateTime.now())
                .total(BigDecimal.ZERO)
                .estado(request.getEstado())
                .build();

        return toResponse(facturaRepository.save(factura));
    }

    @Override
    public List<FacturaResponse> listarFacturas() {
        return facturaRepository.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public FacturaResponse obtenerFacturaPorId(Long idFactura) {
        Factura factura = facturaRepository.findById(idFactura)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con id: " + idFactura));
        return toResponse(factura);
    }

    private FacturaResponse toResponse(Factura factura) {
        return FacturaResponse.builder()
                .idFactura(factura.getIdFactura())
                .idUsuario(factura.getUsuario().getIdUsuario())
                .nombreUsuario(factura.getUsuario().getNombre())
                .fecha(factura.getFecha())
                .total(factura.getTotal())
                .estado(factura.getEstado())
                .build();
    }
}
