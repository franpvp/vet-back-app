package com.example.gestion_citas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ErrorConsultaCita {
    private Integer codigo;
    private String mensaje;
    private LocalDateTime timestamp;
}
