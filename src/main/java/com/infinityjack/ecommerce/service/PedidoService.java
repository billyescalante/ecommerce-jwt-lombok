package com.infinityjack.ecommerce.service;

import com.infinityjack.ecommerce.dto.PedidoResponse;
import com.infinityjack.ecommerce.entity.*;
import com.infinityjack.ecommerce.repository.CarritoItemRepository;
import com.infinityjack.ecommerce.repository.PedidoRepository;
import com.infinityjack.ecommerce.repository.ProductoRepository;
import com.infinityjack.ecommerce.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepository;
    private final CarritoItemRepository carritoItemRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public List<PedidoResponse> listarTodos() {
        return pedidoRepository.findAll().stream().map(PedidoResponse::new).toList();
    }

    public List<PedidoResponse> misPedidos(String username) {
        Usuario cliente = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        return pedidoRepository.findByCliente(cliente).stream().map(PedidoResponse::new).toList();
    }

    @Transactional
    public PedidoResponse generarPedido(String username) {
        Usuario cliente = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
        List<CarritoItem> items = carritoItemRepository.findByCliente(cliente);

        if (items.isEmpty()) {
            throw new RuntimeException("El carrito está vacío");
        }

        Pedido pedido = Pedido.builder()
                .cliente(cliente)
                .fecha(LocalDateTime.now())
                .estado(EstadoPedido.PENDIENTE)
                .total(BigDecimal.ZERO)
                .detalles(new ArrayList<>())
                .build();

        BigDecimal total = BigDecimal.ZERO;

        for (CarritoItem item : items) {
            Producto producto = item.getProducto();

            if (producto.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para " + producto.getNombre());
            }

            producto.setStock(producto.getStock() - item.getCantidad());
            productoRepository.save(producto);

            BigDecimal subtotal = producto.getPrecio().multiply(BigDecimal.valueOf(item.getCantidad()));

            PedidoDetalle detalle = PedidoDetalle.builder()
                    .pedido(pedido)
                    .producto(producto)
                    .cantidad(item.getCantidad())
                    .precioUnitario(producto.getPrecio())
                    .subtotal(subtotal)
                    .build();

            pedido.getDetalles().add(detalle);
            total = total.add(subtotal);
        }

        pedido.setTotal(total);
        Pedido guardado = pedidoRepository.save(pedido);
        carritoItemRepository.deleteByCliente(cliente);

        return new PedidoResponse(guardado);
    }

    public PedidoResponse cambiarEstado(Long id, String estado) {
        Pedido pedido = pedidoRepository.findById(id).orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
        pedido.setEstado(EstadoPedido.valueOf(estado));
        return new PedidoResponse(pedidoRepository.save(pedido));
    }
}
