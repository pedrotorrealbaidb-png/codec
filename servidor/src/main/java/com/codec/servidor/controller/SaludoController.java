package com.codec.servidor.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class SaludoController {
    @GetMapping("/api/saludo")
    public String saludar () {
        return "¡Hola desde el servidor de codec!";
    }

    @GetMapping("/api/estado")
    public String informarEstado () {
        return "Servidor Codec funcionando";
    }




}

