package com.infinityjack.ecommerce.service;

import com.infinityjack.ecommerce.dto.CategoriaResponse;
import com.infinityjack.ecommerce.entity.Categoria;
import com.infinityjack.ecommerce.repository.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoriaService {
    private final CategoriaRepository categoriaRepository;

    public List<CategoriaResponse> listar() {
        return categoriaRepository.findAll().stream().map(CategoriaResponse::new).toList();
    }

    public CategoriaResponse crear(String nombre, String descripcion) {
        Categoria categoria = Categoria.builder().nombre(nombre).descripcion(descripcion).build();
        return new CategoriaResponse(categoriaRepository.save(categoria));
    }

    public CategoriaResponse editar(Long id, String nombre, String descripcion) {
        Categoria categoria = categoriaRepository.findById(id).orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
        categoria.setNombre(nombre);
        categoria.setDescripcion(descripcion);
        return new CategoriaResponse(categoriaRepository.save(categoria));
    }

    public void eliminar(Long id) {
        categoriaRepository.deleteById(id);
    }
}
