package com.codec.servidor.service;

import org.springframework.stereotype.Service;

import java.time.LocalTime;

@Service
public class SaludoService {
    public String generarSaludo() {
        int hora = LocalTime.now().getHour();

        if (hora < 12) {
            return "¡Buenos días!";
        } else if (hora < 18) {
            return "¡Buenas tardes!";
        } else {
            return "¡Buenas noches!";

        }

    }
}
