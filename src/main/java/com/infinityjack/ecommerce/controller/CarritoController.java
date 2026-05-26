package com.infinityjack.ecommerce.controller;

import com.infinityjack.ecommerce.dto.CarritoItemResponse;
import com.infinityjack.ecommerce.service.CarritoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/carrito")
@CrossOrigin("*")
@RequiredArgsConstructor
@PreAuthorize("hasRole('CLIENTE')")
public class CarritoController {
    private final CarritoService carritoService;

    @GetMapping
    public List<CarritoItemResponse> listar(Principal principal) {
        return carritoService.listar(principal.getName());
    }

    @GetMapping("/resumen")
    public Map<String, Object> resumen(Principal principal) {
        return carritoService.resumen(principal.getName());
    }

    @PostMapping
    public ResponseEntity<CarritoItemResponse> agregar(Principal principal, @RequestParam Long productoId, @RequestParam Integer cantidad) {
        return ResponseEntity.ok(carritoService.agregar(principal.getName(), productoId, cantidad));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarritoItemResponse> cambiarCantidad(@PathVariable Long id, @RequestParam Integer cantidad) {
        return ResponseEntity.ok(carritoService.cambiarCantidad(id, cantidad));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        carritoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
