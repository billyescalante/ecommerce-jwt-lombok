package com.infinityjack.ecommerce.dto;

import com.infinityjack.ecommerce.entity.PedidoDetalle;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class DetalleResponse {
    private String productoNombre;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;

    public DetalleResponse(PedidoDetalle detalle) {
        this.productoNombre = detalle.getProducto().getNombre();
        this.cantidad = detalle.getCantidad();
        this.precioUnitario = detalle.getPrecioUnitario();
        this.subtotal = detalle.getSubtotal();
    }
}
