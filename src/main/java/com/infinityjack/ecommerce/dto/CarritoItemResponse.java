package com.infinityjack.ecommerce.dto;

import com.infinityjack.ecommerce.entity.CarritoItem;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class CarritoItemResponse {
    private Long id;
    private Long productoId;
    private String productoNombre;
    private String imagenUrl;
    private BigDecimal precio;
    private Integer cantidad;
    private BigDecimal subtotal;

    public CarritoItemResponse(CarritoItem item) {
        this.id = item.getId();
        this.productoId = item.getProducto().getId();
        this.productoNombre = item.getProducto().getNombre();
        this.imagenUrl = item.getProducto().getImagenUrl();
        this.precio = item.getProducto().getPrecio();
        this.cantidad = item.getCantidad();
        this.subtotal = item.getProducto().getPrecio().multiply(BigDecimal.valueOf(item.getCantidad()));
    }
}
