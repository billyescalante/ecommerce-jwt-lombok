package com.infinityjack.ecommerce.service;

import com.infinityjack.ecommerce.dto.AuthResponse;
import com.infinityjack.ecommerce.dto.LoginRequest;
import com.infinityjack.ecommerce.dto.RegisterRequest;
import com.infinityjack.ecommerce.entity.Rol;
import com.infinityjack.ecommerce.entity.Usuario;
import com.infinityjack.ecommerce.repository.UsuarioRepository;
import com.infinityjack.ecommerce.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByUsername(request.getUsername()).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        return crearRespuesta(usuario, jwtService.generarToken(usuario.getUsername(), usuario.getRol().name()));
    }

    public AuthResponse registrarCliente(RegisterRequest request) {
        if (usuarioRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("El usuario ya existe");
        }

        Usuario usuario = Usuario.builder()
                .nombre(request.getNombre())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .rol(Rol.ROLE_CLIENTE)
                .build();

        usuarioRepository.save(usuario);
        return crearRespuesta(usuario, jwtService.generarToken(usuario.getUsername(), usuario.getRol().name()));
    }

    public AuthResponse me(String username) {
        Usuario usuario = usuarioRepository.findByUsername(username).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return crearRespuesta(usuario, null);
    }

    private AuthResponse crearRespuesta(Usuario usuario, String token) {
        return AuthResponse.builder()
                .token(token)
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .username(usuario.getUsername())
                .rol(usuario.getRol().name())
                .build();
    }
}
