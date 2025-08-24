package com.example.mascotas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class EliminarMascotaDto {

    private String mensajeEliminarMascota;
}
