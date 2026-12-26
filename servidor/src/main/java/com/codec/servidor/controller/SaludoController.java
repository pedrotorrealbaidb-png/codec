package com.codec.servidor.controller;
import com.codec.servidor.service.SaludoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
public class SaludoController {
    private final SaludoService saludoService;

    public SaludoController(SaludoService saludoService) {
        this.saludoService = saludoService;
    }


    @GetMapping("/api/saludo")
    public String saludar () {
        return saludoService.generarSaludo();
    }

    @GetMapping("/api/estado")
    public String informarEstado () {
        return "Servidor Codec funcionando";
    }




}

