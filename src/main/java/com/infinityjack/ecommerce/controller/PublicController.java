package com.infinityjack.ecommerce.controller;

import com.infinityjack.ecommerce.dto.CategoriaResponse;
import com.infinityjack.ecommerce.dto.ProductoResponse;
import com.infinityjack.ecommerce.service.CategoriaService;
import com.infinityjack.ecommerce.service.ProductoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/public")
@CrossOrigin("*")
@RequiredArgsConstructor
public class PublicController {
    private final ProductoService productoService;
    private final CategoriaService categoriaService;

    @GetMapping("/productos")
    public List<ProductoResponse> productos() {
        return productoService.listar();
    }

    @GetMapping("/categorias")
    public List<CategoriaResponse> categorias() {
        return categoriaService.listar();
    }
}
