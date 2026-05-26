package com.infinityjack.ecommerce.service;

import com.infinityjack.ecommerce.dto.ProductoResponse;
import com.infinityjack.ecommerce.entity.Categoria;
import com.infinityjack.ecommerce.entity.Producto;
import com.infinityjack.ecommerce.entity.Usuario;
import com.infinityjack.ecommerce.repository.CategoriaRepository;
import com.infinityjack.ecommerce.repository.ProductoRepository;
import com.infinityjack.ecommerce.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ArchivoService archivoService;

    public List<ProductoResponse> listar() {
        return productoRepository.findAll().stream().map(ProductoResponse::new).toList();
    }

    public List<ProductoResponse> misProductos(String username) {
        Usuario vendedor = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Vendedor no encontrado"));
        return productoRepository.findByVendedor(vendedor).stream().map(ProductoResponse::new).toList();
    }

    public ProductoResponse crear(String username, String nombre, String descripcion, BigDecimal precio, Integer stock, Long categoriaId, Long vendedorId, MultipartFile imagen) throws Exception {
        Categoria categoria = categoriaRepository.findById(categoriaId).orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        Usuario vendedor = vendedorId != null ? usuarioRepository.findById(vendedorId).orElseThrow(() -> new RuntimeException("Vendedor no encontrado")) : usuarioRepository.findByUsername(username).orElseThrow();

        Producto producto = Producto.builder()
                .nombre(nombre)
                .descripcion(descripcion)
                .precio(precio)
                .stock(stock)
                .categoria(categoria)
                .vendedor(vendedor)
                .build();

        archivoService.guardarImagenProducto(producto, imagen);
        return new ProductoResponse(productoRepository.save(producto));
    }

    public ProductoResponse editar(Long id, String nombre, String descripcion, BigDecimal precio, Integer stock, Long categoriaId, MultipartFile imagen) throws Exception {
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        Categoria categoria = categoriaRepository.findById(categoriaId).orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setCategoria(categoria);

        if (imagen != null && !imagen.isEmpty()) {
            archivoService.eliminarImagenProducto(producto);
            archivoService.guardarImagenProducto(producto, imagen);
        }

        return new ProductoResponse(productoRepository.save(producto));
    }

    public void eliminar(Long id) {
        Producto producto = productoRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        archivoService.eliminarImagenProducto(producto);
        productoRepository.delete(producto);
    }
}
