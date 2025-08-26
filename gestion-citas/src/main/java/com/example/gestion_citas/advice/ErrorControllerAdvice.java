package com.example.gestion_citas.advice;

import com.example.gestion_citas.dto.ErrorConsultaCita;
import com.example.gestion_citas.exception.CitaNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
@Slf4j
public class ErrorControllerAdvice {

    @ExceptionHandler(value = CitaNotFoundException.class)
    protected ResponseEntity<ErrorConsultaCita> handleConsultaCitaException(CitaNotFoundException ex){
        return new ResponseEntity<>(
                ErrorConsultaCita.builder()
                        .codigo(HttpStatus.NOT_FOUND.value())
                        .mensaje(ex.getMessage())
                        .timestamp(LocalDateTime.now())
                        .build(),
                HttpStatus.NOT_FOUND);
    }
}
