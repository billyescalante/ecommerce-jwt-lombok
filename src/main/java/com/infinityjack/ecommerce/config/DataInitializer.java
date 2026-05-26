package com.infinityjack.ecommerce.config;

import com.infinityjack.ecommerce.entity.*;
import com.infinityjack.ecommerce.repository.CategoriaRepository;
import com.infinityjack.ecommerce.repository.ProductoRepository;
import com.infinityjack.ecommerce.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.math.BigDecimal;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    @Bean
    CommandLineRunner initData(UsuarioRepository usuarioRepository, CategoriaRepository categoriaRepository, ProductoRepository productoRepository, PasswordEncoder passwordEncoder) {
        return args -> {
            Usuario admin = usuarioRepository.findByUsername("admin").orElseGet(() -> usuarioRepository.save(Usuario.builder()
                    .nombre("Administrador")
                    .username("admin")
                    .password(passwordEncoder.encode("123456"))
                    .rol(Rol.ROLE_ADMIN)
                    .build()));

            Usuario vendedor = usuarioRepository.findByUsername("vendedor").orElseGet(() -> usuarioRepository.save(Usuario.builder()
                    .nombre("Vendedor Demo")
                    .username("vendedor")
                    .password(passwordEncoder.encode("123456"))
                    .rol(Rol.ROLE_VENDEDOR)
                    .build()));

            Usuario cliente = usuarioRepository.findByUsername("cliente").orElseGet(() -> usuarioRepository.save(Usuario.builder()
                    .nombre("Cliente Demo")
                    .username("cliente")
                    .password(passwordEncoder.encode("123456"))
                    .rol(Rol.ROLE_CLIENTE)
                    .build()));

            if (categoriaRepository.count() == 0) {
                Categoria tecnologia = categoriaRepository.save(Categoria.builder().nombre("Tecnología").descripcion("Productos tecnológicos").build());
                Categoria ropa = categoriaRepository.save(Categoria.builder().nombre("Ropa").descripcion("Prendas y accesorios").build());

                productoRepository.save(Producto.builder()
                        .nombre("Audífonos Gamer")
                        .descripcion("Audífonos con micrófono para juegos y trabajo")
                        .precio(new BigDecimal("120.00"))
                        .stock(15)
                        .imagenUrl(null)
                        .categoria(tecnologia)
                        .vendedor(vendedor)
                        .build());

                productoRepository.save(Producto.builder()
                        .nombre("Teclado Mecánico")
                        .descripcion("Teclado mecánico RGB para programación y gaming")
                        .precio(new BigDecimal("180.00"))
                        .stock(10)
                        .imagenUrl(null)
                        .categoria(tecnologia)
                        .vendedor(vendedor)
                        .build());

                productoRepository.save(Producto.builder()
                        .nombre("Casaca Urbana")
                        .descripcion("Casaca moderna para uso casual")
                        .precio(new BigDecimal("95.00"))
                        .stock(8)
                        .imagenUrl(null)
                        .categoria(ropa)
                        .vendedor(vendedor)
                        .build());
            }
        };
    }
}
