package com.example.historial_clinico.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HistorialDto {

    private Long id;
    private String descTratamiento;
    private String fechaTratamiento;
    private List<MascotaDto> mascotas;
    private Long idCliente;
}
