package com.example.gestion_clientes.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ContactoDto {

    private Long id;
    private String nombre;
    private String asunto;
    private String mensaje;
    private String telefono;
}
