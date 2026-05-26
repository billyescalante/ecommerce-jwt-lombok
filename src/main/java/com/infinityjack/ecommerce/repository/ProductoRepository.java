package com.infinityjack.ecommerce.repository;

import com.infinityjack.ecommerce.entity.Categoria;
import com.infinityjack.ecommerce.entity.Producto;
import com.infinityjack.ecommerce.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    List<Producto> findByCategoria(Categoria categoria);
    List<Producto> findByVendedor(Usuario vendedor);
}
