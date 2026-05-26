package com.infinityjack.ecommerce.repository;

import com.infinityjack.ecommerce.entity.CarritoItem;
import com.infinityjack.ecommerce.entity.Producto;
import com.infinityjack.ecommerce.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CarritoItemRepository extends JpaRepository<CarritoItem, Long> {
    List<CarritoItem> findByCliente(Usuario cliente);
    Optional<CarritoItem> findByClienteAndProducto(Usuario cliente, Producto producto);
    void deleteByCliente(Usuario cliente);
}
