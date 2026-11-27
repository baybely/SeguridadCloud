package com.example.SeguridadCloud.config;

import com.example.SeguridadCloud.model.Usuario;
import com.example.SeguridadCloud.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner crearAdministrador(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            if (!usuarioRepository.existsByUsername("admin")) {

                Usuario admin = new Usuario();

                admin.setNombre("Administrador");
                admin.setApellido("Sistema");
                admin.setUsername("admin");
                admin.setPassword(passwordEncoder.encode("Admin123"));
                admin.setRol("ADMIN");
                admin.setActivo(true);

                usuarioRepository.save(admin);

                System.out.println("Administrador inicial creado.");

            } else {
                System.out.println("El administrador ya existe.");
            }
        };
    }
}
