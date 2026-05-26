package com.infinityjack.ecommerce.dto;

import com.infinityjack.ecommerce.entity.Producto;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProductoResponse {
    private Long id;
    private String nombre;
    private String descripcion;
    private BigDecimal precio;
    private Integer stock;
    private String imagenUrl;
    private Long categoriaId;
    private String categoriaNombre;
    private Long vendedorId;
    private String vendedorNombre;

    public ProductoResponse(Producto producto) {
        this.id = producto.getId();
        this.nombre = producto.getNombre();
        this.descripcion = producto.getDescripcion();
        this.precio = producto.getPrecio();
        this.stock = producto.getStock();
        this.imagenUrl = producto.getImagenUrl();
        this.categoriaId = producto.getCategoria() != null ? producto.getCategoria().getId() : null;
        this.categoriaNombre = producto.getCategoria() != null ? producto.getCategoria().getNombre() : "";
        this.vendedorId = producto.getVendedor() != null ? producto.getVendedor().getId() : null;
        this.vendedorNombre = producto.getVendedor() != null ? producto.getVendedor().getNombre() : "";
    }
}
