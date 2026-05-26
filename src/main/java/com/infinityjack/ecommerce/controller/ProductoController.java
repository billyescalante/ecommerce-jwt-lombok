package com.infinityjack.ecommerce.controller;

import com.infinityjack.ecommerce.dto.ProductoResponse;
import com.infinityjack.ecommerce.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.math.BigDecimal;
import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
@CrossOrigin("*")
@RequiredArgsConstructor
public class ProductoController {
    private final ProductoService productoService;

    @GetMapping
    public List<ProductoResponse> listar() {
        return productoService.listar();
    }

    @GetMapping("/mis-productos")
    @PreAuthorize("hasRole('VENDEDOR')")
    public List<ProductoResponse> misProductos(Principal principal) {
        return productoService.misProductos(principal.getName());
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN') or hasRole('VENDEDOR')")
    public ResponseEntity<ProductoResponse> crear(Principal principal,
                                                  @RequestParam String nombre,
                                                  @RequestParam String descripcion,
                                                  @RequestParam BigDecimal precio,
                                                  @RequestParam Integer stock,
                                                  @RequestParam Long categoriaId,
                                                  @RequestParam(required = false) Long vendedorId,
                                                  @RequestParam(required = false) MultipartFile imagen) throws Exception {
        return ResponseEntity.ok(productoService.crear(principal.getName(), nombre, descripcion, precio, stock, categoriaId, vendedorId, imagen));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('VENDEDOR')")
    public ResponseEntity<ProductoResponse> editar(@PathVariable Long id,
                                                   @RequestParam String nombre,
                                                   @RequestParam String descripcion,
                                                   @RequestParam BigDecimal precio,
                                                   @RequestParam Integer stock,
                                                   @RequestParam Long categoriaId,
                                                   @RequestParam(required = false) MultipartFile imagen) throws Exception {
        return ResponseEntity.ok(productoService.editar(id, nombre, descripcion, precio, stock, categoriaId, imagen));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('VENDEDOR')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
