package com.example.gestion_citas.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class CitaNotFoundException extends RuntimeException {
    public CitaNotFoundException(Long id) {
        super("No se encontró la mascota con id=" + id);
    }
}
