package com.infinityjack.ecommerce.service;

import com.infinityjack.ecommerce.entity.Rol;
import com.infinityjack.ecommerce.entity.Usuario;
import com.infinityjack.ecommerce.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    public List<Usuario> vendedores() {
        return usuarioRepository.findByRol(Rol.ROLE_VENDEDOR);
    }

    public Usuario crear(String nombre, String username, String password, String rol) {
        if (usuarioRepository.existsByUsername(username)) {
            throw new RuntimeException("Usuario existente");
        }

        Usuario usuario = Usuario.builder()
                .nombre(nombre)
                .username(username)
                .password(passwordEncoder.encode(password))
                .rol(Rol.valueOf(rol))
                .build();

        return usuarioRepository.save(usuario);
    }

    public void eliminar(Long id) {
        usuarioRepository.deleteById(id);
    }
}
