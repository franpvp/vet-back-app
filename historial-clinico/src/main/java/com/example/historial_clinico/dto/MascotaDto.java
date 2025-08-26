package com.example.historial_clinico.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class MascotaDto {

    @NotNull(message = "El nombre de la mascota no puede ser nulo")
    private String nombre;
    @NotNull(message = "La especie de la mascota no puede ser nulo")
    private Integer especie;
    @NotNull(message = "La raza de la mascota no puede ser nulo")
    private String raza;
    @NotNull(message = "La edad de la mascota no puede ser nulo")
    private Integer edad;
    @NotNull(message = "El peso de la mascota no puede ser nulo")
    private Double peso;
    @NotNull(message = "El id del cliente no puede ser nulo")
    private Long idCliente;

}
