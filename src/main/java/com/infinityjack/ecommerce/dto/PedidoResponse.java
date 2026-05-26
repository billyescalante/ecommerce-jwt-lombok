package com.infinityjack.ecommerce.dto;

import com.infinityjack.ecommerce.entity.Pedido;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PedidoResponse {
    private Long id;
    private String clienteNombre;
    private LocalDateTime fecha;
    private String estado;
    private BigDecimal total;
    private List<DetalleResponse> detalles;

    public PedidoResponse(Pedido pedido) {
        this.id = pedido.getId();
        this.clienteNombre = pedido.getCliente().getNombre();
        this.fecha = pedido.getFecha();
        this.estado = pedido.getEstado().name();
        this.total = pedido.getTotal();
        this.detalles = pedido.getDetalles().stream().map(DetalleResponse::new).toList();
    }
}
