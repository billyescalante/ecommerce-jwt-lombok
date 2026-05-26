package com.infinityjack.ecommerce.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    @Column(length = 1000)
    private String descripcion;

    private BigDecimal precio;
    private Integer stock;
    private String imagenNombre;
    private String imagenUrl;

    @ManyToOne
    private Categoria categoria;

    @ManyToOne
    private Usuario vendedor;
}
