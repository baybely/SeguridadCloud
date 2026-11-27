
package com.example.SeguridadCloud.service;

import com.example.SeguridadCloud.model.Usuario;
import com.example.SeguridadCloud.repository.UsuarioRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public void guardarUsuario(Usuario usuario) {

        if (usuarioRepository.existsByUsername(
                usuario.getUsername())) {

            throw new IllegalArgumentException(
                    "El nombre de usuario ya existe");
        }

        usuario.setPassword(
                passwordEncoder.encode(usuario.getPassword()));

        usuarioRepository.save(usuario);
    }
}
