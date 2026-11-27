
package com.example.SeguridadCloud.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RolController {

    @GetMapping("/docente")
    public String panelDocente() {
        return "docente";
    }

    @GetMapping("/estudiante")
    public String panelEstudiante() {
        return "estudiante";
    }
}
