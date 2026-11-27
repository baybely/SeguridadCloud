package com.example.SeguridadCloud.controller;

import com.example.SeguridadCloud.model.Usuario;
import com.example.SeguridadCloud.service.UsuarioService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/usuarios")
    public String usuarios(Model model) {
        model.addAttribute("usuarios",
                usuarioService.listarUsuarios());

        return "usuarios";
    }

    @GetMapping("/usuarios/nuevo")
    public String nuevoUsuario(Model model) {
        model.addAttribute("usuario", new Usuario());

        return "formulario";
    }

    @PostMapping("/usuarios/guardar")
    public String guardarUsuario(
            @ModelAttribute Usuario usuario,
            Model model) {

        try {
            usuarioService.guardarUsuario(usuario);
            return "redirect:/usuarios";

        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("usuario", usuario);

            return "formulario";
        }
    }
}
