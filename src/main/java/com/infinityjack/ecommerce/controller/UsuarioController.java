package com.infinityjack.ecommerce.controller;

import com.infinityjack.ecommerce.entity.Usuario;
import com.infinityjack.ecommerce.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin("*")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class UsuarioController {
    private final UsuarioService usuarioService;

    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listar();
    }

    @GetMapping("/vendedores")
    public List<Usuario> vendedores() {
        return usuarioService.vendedores();
    }

    @PostMapping
    public ResponseEntity<Usuario> crear(@RequestParam String nombre, @RequestParam String username, @RequestParam String password, @RequestParam String rol) {
        return ResponseEntity.ok(usuarioService.crear(nombre, username, password, rol));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
