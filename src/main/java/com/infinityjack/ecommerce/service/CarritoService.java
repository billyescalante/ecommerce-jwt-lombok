package com.infinityjack.ecommerce.service;

import com.infinityjack.ecommerce.dto.CarritoItemResponse;
import com.infinityjack.ecommerce.entity.CarritoItem;
import com.infinityjack.ecommerce.entity.Producto;
import com.infinityjack.ecommerce.entity.Usuario;
import com.infinityjack.ecommerce.repository.CarritoItemRepository;
import com.infinityjack.ecommerce.repository.ProductoRepository;
import com.infinityjack.ecommerce.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class CarritoService {
    private final CarritoItemRepository carritoItemRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public List<CarritoItemResponse> listar(String username) {
        Usuario cliente = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        return carritoItemRepository.findByCliente(cliente).stream().map(CarritoItemResponse::new).toList();
    }

    public CarritoItemResponse agregar(String username, Long productoId, Integer cantidad) {
        Usuario cliente = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        Producto producto = productoRepository.findById(productoId).orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        if (producto.getStock() < cantidad) {
            throw new RuntimeException("Stock insuficiente");
        }

        CarritoItem item = carritoItemRepository.findByClienteAndProducto(cliente, producto).orElse(null);

        if (item == null) {
            item = CarritoItem.builder().cliente(cliente).producto(producto).cantidad(cantidad).build();
        } else {
            int nuevaCantidad = item.getCantidad() + cantidad;
            if (producto.getStock() < nuevaCantidad) {
                throw new RuntimeException("Stock insuficiente");
            }
            item.setCantidad(nuevaCantidad);
        }

        return new CarritoItemResponse(carritoItemRepository.save(item));
    }

    public CarritoItemResponse cambiarCantidad(Long id, Integer cantidad) {
        CarritoItem item = carritoItemRepository.findById(id).orElseThrow(() -> new RuntimeException("Item no encontrado"));

        if (cantidad <= 0) {
            carritoItemRepository.delete(item);
            return null;
        }

        if (item.getProducto().getStock() < cantidad) {
            throw new RuntimeException("Stock insuficiente");
        }

        item.setCantidad(cantidad);
        return new CarritoItemResponse(carritoItemRepository.save(item));
    }

    public void eliminar(Long id) {
        carritoItemRepository.deleteById(id);
    }

    public Map<String, Object> resumen(String username) {
        List<CarritoItemResponse> items = listar(username);
        BigDecimal total = items.stream().map(CarritoItemResponse::getSubtotal).reduce(BigDecimal.ZERO, BigDecimal::add);

        Map<String, Object> data = new HashMap<>();
        data.put("items", items);
        data.put("total", total);
        return data;
    }
}
