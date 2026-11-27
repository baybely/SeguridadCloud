
package com.example.SeguridadCloud.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    @GetMapping("/inicio")
    public String inicio(Authentication authentication) {

        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority()
                        .equals("ROLE_ADMIN"))) {
            return "redirect:/usuarios";
        }

        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority()
                        .equals("ROLE_DOCENTE"))) {
            return "redirect:/docente";
        }

        if (authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority()
                        .equals("ROLE_ESTUDIANTE"))) {
            return "redirect:/estudiante";
        }

        return "redirect:/login";
    }
}
