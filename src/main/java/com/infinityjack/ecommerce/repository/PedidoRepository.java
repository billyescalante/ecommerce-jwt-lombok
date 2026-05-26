package com.infinityjack.ecommerce.repository;

import com.infinityjack.ecommerce.entity.Pedido;
import com.infinityjack.ecommerce.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByCliente(Usuario cliente);
}
