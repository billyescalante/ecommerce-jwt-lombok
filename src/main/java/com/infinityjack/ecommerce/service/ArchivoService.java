package com.infinityjack.ecommerce.service;

import com.infinityjack.ecommerce.entity.Producto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class ArchivoService {
    @Value("${app.upload.dir}")
    private String uploadDir;

    public void guardarImagenProducto(Producto producto, MultipartFile imagen) throws Exception {
        if (imagen == null || imagen.isEmpty()) {
            return;
        }

        Files.createDirectories(Paths.get(uploadDir));
        String nombreArchivo = UUID.randomUUID() + "_" + imagen.getOriginalFilename();
        Path ruta = Paths.get(uploadDir).resolve(nombreArchivo);
        Files.write(ruta, imagen.getBytes());

        producto.setImagenNombre(nombreArchivo);
        producto.setImagenUrl("/uploads/" + nombreArchivo);
    }

    public void eliminarImagenProducto(Producto producto) {
        try {
            if (producto.getImagenNombre() != null) {
                Files.deleteIfExists(Paths.get(uploadDir).resolve(producto.getImagenNombre()));
            }
        } catch (Exception e) {
        }
    }
}
